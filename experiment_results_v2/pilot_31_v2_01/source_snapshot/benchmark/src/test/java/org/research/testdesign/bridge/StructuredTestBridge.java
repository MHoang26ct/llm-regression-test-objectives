package org.research.testdesign.bridge;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.StringReader;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Base64;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** Private line protocol for execute_tests_v2.py; no user-generated Java is compiled. */
public final class StructuredTestBridge {
    private static final Map<String, String> SUBJECTS = Map.ofEntries(
        Map.entry("R01_Pagination", "epbva.PaginationService"),
        Map.entry("R02_PetAgeValidation", "epbva.PetAgeValidator"),
        Map.entry("R03_PhoneValidation", "epbva.PhoneValidator"),
        Map.entry("R04_CreditApproval", "dtt.CreditApprovalService"),
        Map.entry("R05_DiscountShipping", "dtt.DiscountShippingService"),
        Map.entry("R06_InsurancePremium", "dtt.InsuranceRiskService"),
        Map.entry("R07_OrderLifecycle", "stt.OrderStateMachine"),
        Map.entry("R08_AccountLockout", "stt.AccountSecurityStateMachine"),
        Map.entry("R09_SubscriptionLifecycle", "stt.SubscriptionStateMachine"),
        Map.entry("R10_ATMWithdrawal", "hybrid.AtmWithdrawalService"),
        Map.entry("R11_EcommerceCheckout", "hybrid.EcommerceCheckoutService"),
        Map.entry("R12_FlightReservation", "hybrid.FlightReservationService"));

    @SuppressWarnings({"unchecked", "rawtypes"})
    private static Object decode(String token, Class<?> type) {
        if (token.equals("~")) {
            if (type.isPrimitive()) throw new IllegalArgumentException("null primitive");
            return null;
        }
        String value = new String(Base64.getDecoder().decode(token), StandardCharsets.UTF_8);
        if (type == String.class) return value;
        if (type == int.class || type == Integer.class) return Integer.valueOf(value);
        if (type == double.class) {
            double number = Double.parseDouble(value);
            if (!Double.isFinite(number)) throw new IllegalArgumentException("nonfinite number");
            return number;
        }
        if (type == boolean.class) {
            if (!value.equals("true") && !value.equals("false")) throw new IllegalArgumentException("invalid boolean");
            return Boolean.valueOf(value);
        }
        if (type == LocalDate.class) return LocalDate.parse(value);
        if (type.isEnum()) return Enum.valueOf((Class) type, value);
        throw new IllegalArgumentException("unsupported parameter type");
    }

    private static Object[] arguments(String[] tokens, Class<?>[] types) {
        if (tokens.length - 1 != types.length) throw new IllegalArgumentException("argument count");
        Object[] values = new Object[types.length];
        for (int i = 0; i < types.length; i++) values[i] = decode(tokens[i + 1], types[i]);
        return values;
    }

    private static String quote(String text) {
        StringBuilder out = new StringBuilder("\"");
        for (char c : text.toCharArray()) {
            if (c == '"' || c == '\\') out.append('\\').append(c);
            else if (c < 32) out.append(String.format("\\u%04x", (int) c));
            else out.append(c);
        }
        return out.append('"').toString();
    }

    private static String json(Object value) throws ReflectiveOperationException {
        if (value == null) return "null";
        if (value instanceof String || value instanceof Enum<?>) return quote(value.toString());
        if (value instanceof Number || value instanceof Boolean) return value.toString();
        if (value.getClass().isRecord()) {
            Map<String, Object> fields = new LinkedHashMap<>();
            for (var field : value.getClass().getRecordComponents())
                fields.put(field.getName(), field.getAccessor().invoke(value));
            return json(fields);
        }
        List<String> entries = new ArrayList<>();
        if (value instanceof Map<?, ?> map) {
            for (var entry : map.entrySet()) entries.add(quote(entry.getKey().toString()) + ":" + json(entry.getValue()));
            return "{" + String.join(",", entries) + "}";
        }
        if (value instanceof List<?> list) {
            for (Object item : list) entries.add(json(item));
            return "[" + String.join(",", entries) + "]";
        }
        throw new IllegalArgumentException("unsupported result type");
    }

    public static void main(String[] args) throws Exception {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in, StandardCharsets.UTF_8));
        System.out.println(json(run(reader)));
    }

    public static Map<String, Object> runProtocol(String protocol) throws Exception {
        return run(new BufferedReader(new StringReader(protocol)));
    }

    private static Map<String, Object> run(BufferedReader reader) throws Exception {
        String subject = SUBJECTS.get(reader.readLine());
        if (subject == null) throw new IllegalArgumentException("unknown unit");
        Class<?> type = Class.forName("org.research.testdesign." + subject);
        String[] constructor = reader.readLine().split("\t", -1);
        if (!constructor[0].equals("new")) throw new IllegalArgumentException("missing constructor");
        Object instance = null;
        for (var candidate : type.getConstructors()) {
            if (candidate.getParameterCount() == constructor.length - 1) {
                instance = candidate.newInstance(arguments(constructor, candidate.getParameterTypes()));
                break;
            }
        }
        if (instance == null) throw new IllegalArgumentException("unknown constructor");
        List<Object> trace = new ArrayList<>();
        String line;
        while ((line = reader.readLine()) != null) {
            String[] tokens = line.split("\t", -1);
            Method method = null;
            for (Method candidate : type.getDeclaredMethods()) {
                if (Modifier.isPublic(candidate.getModifiers()) && candidate.getName().equals(tokens[0])
                        && candidate.getParameterCount() == tokens.length - 1) method = candidate;
            }
            if (method == null) throw new IllegalArgumentException("unknown method");
            Object[] values = arguments(tokens, method.getParameterTypes());
            Map<String, Object> step = new LinkedHashMap<>();
            step.put("method", method.getName());
            try {
                step.put("result", method.invoke(instance, values));
            } catch (InvocationTargetException failure) {
                step.put("exception", failure.getCause().getClass().getSimpleName());
            }
            step.put("snapshot", snapshot(type, instance));
            trace.add(step);
        }
        return Map.of("trace", trace);
    }

    private static Map<String, Object> snapshot(Class<?> type, Object instance) throws Exception {
        Map<String, Object> snapshot = new LinkedHashMap<>();
        for (Method getter : type.getDeclaredMethods()) {
            if (Modifier.isPublic(getter.getModifiers()) && getter.getName().startsWith("get")
                    && getter.getParameterCount() == 0) {
                String name = getter.getName().substring(3);
                snapshot.put(Character.toLowerCase(name.charAt(0)) + name.substring(1), getter.invoke(instance));
            }
        }
        // No public getter exists. Read actual balance limit; never reconstruct it from an oracle.
        if (type.getSimpleName().equals("AtmWithdrawalService")) {
            var limit = type.getDeclaredField("dailyLimitRemaining");
            limit.setAccessible(true);
            snapshot.put("dailyLimitRemaining", limit.get(instance));
        }
        return snapshot;
    }
}
