package org.research.testdesign.generated;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import org.research.testdesign.bridge.StructuredTestBridge;
import java.util.*;
public class GeneratedITest {
 static Object at(Object value, String... path) throws Exception {
   for (String key : path) {
     if (value == null) return null;
     if (value instanceof Map<?,?>) value = ((Map<?,?>)value).get(key);
     else if (value instanceof List<?>) value = ((List<?>)value).get(Integer.parseInt(key));
     else if (value.getClass().isRecord()) value = value.getClass().getMethod(key).invoke(value);
     else return null;
   }
   return value;
 }
 static void eq(Object expected, Object actual) {
   if (expected instanceof Number && actual instanceof Number)
     assertEquals(((Number)expected).doubleValue(), ((Number)actual).doubleValue(),
       Math.max(1e-8,1e-12*Math.max(Math.abs(((Number)expected).doubleValue()),Math.abs(((Number)actual).doubleValue()))));
   else assertEquals(expected, actual instanceof Enum<?> ? actual.toString() : actual);
 }
 @Test void job_000011_0() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R10_ATMWithdrawal\nnew\tMTAwMA==\tNTAw\nenterPin\tMTIzNA==\tMTIzNA==\n");
 eq(null, at(actual,"trace","0","exception"));
 eq("PIN_VERIFIED", at(actual,"trace","0","snapshot","cardState"));
 eq(0, at(actual,"trace","0","snapshot","pinAttempts"));
 eq(1000, at(actual,"trace","0","snapshot","balance"));
 eq(500, at(actual,"trace","0","snapshot","dailyLimitRemaining"));
 eq(null, at(actual,"trace","0","result","status"));
 eq(0, at(actual,"trace","0","result","dispensedAmount") == null ? 0 : at(actual,"trace","0","result","dispensedAmount"));
 }
 @Test void job_000011_1() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R10_ATMWithdrawal\nnew\tMTAwMA==\tNTAw\nenterPin\tMDAwMA==\tMTIzNA==\nenterPin\tMDAwMA==\tMTIzNA==\nenterPin\tMDAwMA==\tMTIzNA==\n");
 eq(null, at(actual,"trace","0","exception"));
 eq("INSERTED", at(actual,"trace","0","snapshot","cardState"));
 eq(1, at(actual,"trace","0","snapshot","pinAttempts"));
 eq(1000, at(actual,"trace","0","snapshot","balance"));
 eq(500, at(actual,"trace","0","snapshot","dailyLimitRemaining"));
 eq(null, at(actual,"trace","0","result","status"));
 eq(0, at(actual,"trace","0","result","dispensedAmount") == null ? 0 : at(actual,"trace","0","result","dispensedAmount"));
 eq(null, at(actual,"trace","1","exception"));
 eq("INSERTED", at(actual,"trace","1","snapshot","cardState"));
 eq(2, at(actual,"trace","1","snapshot","pinAttempts"));
 eq(1000, at(actual,"trace","1","snapshot","balance"));
 eq(500, at(actual,"trace","1","snapshot","dailyLimitRemaining"));
 eq(null, at(actual,"trace","1","result","status"));
 eq(0, at(actual,"trace","1","result","dispensedAmount") == null ? 0 : at(actual,"trace","1","result","dispensedAmount"));
 eq(null, at(actual,"trace","2","exception"));
 eq("PIN_BLOCKED", at(actual,"trace","2","snapshot","cardState"));
 eq(3, at(actual,"trace","2","snapshot","pinAttempts"));
 eq(1000, at(actual,"trace","2","snapshot","balance"));
 eq(500, at(actual,"trace","2","snapshot","dailyLimitRemaining"));
 eq(null, at(actual,"trace","2","result","status"));
 eq(0, at(actual,"trace","2","result","dispensedAmount") == null ? 0 : at(actual,"trace","2","result","dispensedAmount"));
 }
 @Test void job_000011_2() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R10_ATMWithdrawal\nnew\tMTAwMA==\tNTAw\nenterPin\tMTIzNA==\tMTIzNA==\nrequestWithdrawal\tMTA=\n");
 eq(null, at(actual,"trace","0","exception"));
 eq("PIN_VERIFIED", at(actual,"trace","0","snapshot","cardState"));
 eq(0, at(actual,"trace","0","snapshot","pinAttempts"));
 eq(1000, at(actual,"trace","0","snapshot","balance"));
 eq(500, at(actual,"trace","0","snapshot","dailyLimitRemaining"));
 eq(null, at(actual,"trace","0","result","status"));
 eq(0, at(actual,"trace","0","result","dispensedAmount") == null ? 0 : at(actual,"trace","0","result","dispensedAmount"));
 eq(null, at(actual,"trace","1","exception"));
 eq("PIN_VERIFIED", at(actual,"trace","1","snapshot","cardState"));
 eq(0, at(actual,"trace","1","snapshot","pinAttempts"));
 eq(1000, at(actual,"trace","1","snapshot","balance"));
 eq(500, at(actual,"trace","1","snapshot","dailyLimitRemaining"));
 eq("INVALID_AMOUNT", at(actual,"trace","1","result","status"));
 eq(0, at(actual,"trace","1","result","dispensedAmount") == null ? 0 : at(actual,"trace","1","result","dispensedAmount"));
 }
 @Test void job_000011_3() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R10_ATMWithdrawal\nnew\tMTAwMA==\tNTAw\nenterPin\tMTIzNA==\tMTIzNA==\nrequestWithdrawal\tMjA=\n");
 eq(null, at(actual,"trace","0","exception"));
 eq("PIN_VERIFIED", at(actual,"trace","0","snapshot","cardState"));
 eq(0, at(actual,"trace","0","snapshot","pinAttempts"));
 eq(1000, at(actual,"trace","0","snapshot","balance"));
 eq(500, at(actual,"trace","0","snapshot","dailyLimitRemaining"));
 eq(null, at(actual,"trace","0","result","status"));
 eq(0, at(actual,"trace","0","result","dispensedAmount") == null ? 0 : at(actual,"trace","0","result","dispensedAmount"));
 eq(null, at(actual,"trace","1","exception"));
 eq("PIN_VERIFIED", at(actual,"trace","1","snapshot","cardState"));
 eq(0, at(actual,"trace","1","snapshot","pinAttempts"));
 eq(980, at(actual,"trace","1","snapshot","balance"));
 eq(480, at(actual,"trace","1","snapshot","dailyLimitRemaining"));
 eq("SUCCESS", at(actual,"trace","1","result","status"));
 eq(20, at(actual,"trace","1","result","dispensedAmount") == null ? 0 : at(actual,"trace","1","result","dispensedAmount"));
 }
 @Test void job_000011_4() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R10_ATMWithdrawal\nnew\tMTAwMA==\tNTAw\nrequestWithdrawal\tMjA=\n");
 eq(null, at(actual,"trace","0","exception"));
 eq("INSERTED", at(actual,"trace","0","snapshot","cardState"));
 eq(0, at(actual,"trace","0","snapshot","pinAttempts"));
 eq(1000, at(actual,"trace","0","snapshot","balance"));
 eq(500, at(actual,"trace","0","snapshot","dailyLimitRemaining"));
 eq("CARD_NOT_VERIFIED", at(actual,"trace","0","result","status"));
 eq(0, at(actual,"trace","0","result","dispensedAmount") == null ? 0 : at(actual,"trace","0","result","dispensedAmount"));
 }
 @Test void job_000022_0() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R09_SubscriptionLifecycle\nnew\tVFJJQUw=\nhandleEvent\tVVBHUkFERQ==\nhandleEvent\tUEFZTUVOVF9GQUlMUw==\nhandleEvent\tUEFZTUVOVF9SRUNPVkVSUw==\n");
 eq("ACTIVE", at(actual,"trace","0","snapshot","currentState"));
 eq(null, at(actual,"trace","0","exception"));
 eq("PAST_DUE", at(actual,"trace","1","snapshot","currentState"));
 eq(null, at(actual,"trace","1","exception"));
 eq("ACTIVE", at(actual,"trace","2","snapshot","currentState"));
 eq(null, at(actual,"trace","2","exception"));
 }
 @Test void job_000022_1() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R09_SubscriptionLifecycle\nnew\tVFJJQUw=\nhandleEvent\tVVBHUkFERQ==\nhandleEvent\tVVNFUl9DQU5DRUw=\nhandleEvent\tUkVBQ1RJVkFURQ==\n");
 eq("ACTIVE", at(actual,"trace","0","snapshot","currentState"));
 eq(null, at(actual,"trace","0","exception"));
 eq("CANCELED", at(actual,"trace","1","snapshot","currentState"));
 eq(null, at(actual,"trace","1","exception"));
 eq("ACTIVE", at(actual,"trace","2","snapshot","currentState"));
 eq(null, at(actual,"trace","2","exception"));
 }
 @Test void job_000023_0() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R09_SubscriptionLifecycle\nnew\tVFJJQUw=\nhandleEvent\tVVBHUkFERQ==\n");
 eq("ACTIVE", at(actual,"trace","0","snapshot","currentState"));
 eq(null, at(actual,"trace","0","exception"));
 }
 @Test void job_000023_1() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R09_SubscriptionLifecycle\nnew\tVFJJQUw=\nhandleEvent\tQ1lDTEVfRU5E\n");
 eq("EXPIRED", at(actual,"trace","0","snapshot","currentState"));
 eq(null, at(actual,"trace","0","exception"));
 }
 @Test void job_000023_2() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R09_SubscriptionLifecycle\nnew\tVFJJQUw=\nhandleEvent\tVVBHUkFERQ==\nhandleEvent\tUEFZTUVOVF9GQUlMUw==\n");
 eq("ACTIVE", at(actual,"trace","0","snapshot","currentState"));
 eq(null, at(actual,"trace","0","exception"));
 eq("PAST_DUE", at(actual,"trace","1","snapshot","currentState"));
 eq(null, at(actual,"trace","1","exception"));
 }
 @Test void job_000023_3() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R09_SubscriptionLifecycle\nnew\tVFJJQUw=\nhandleEvent\tVVBHUkFERQ==\nhandleEvent\tVVNFUl9DQU5DRUw=\n");
 eq("ACTIVE", at(actual,"trace","0","snapshot","currentState"));
 eq(null, at(actual,"trace","0","exception"));
 eq("CANCELED", at(actual,"trace","1","snapshot","currentState"));
 eq(null, at(actual,"trace","1","exception"));
 }
 @Test void job_000023_4() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R09_SubscriptionLifecycle\nnew\tVFJJQUw=\nhandleEvent\tVVBHUkFERQ==\nhandleEvent\tUEFZTUVOVF9GQUlMUw==\nhandleEvent\tUEFZTUVOVF9SRUNPVkVSUw==\n");
 eq("ACTIVE", at(actual,"trace","0","snapshot","currentState"));
 eq(null, at(actual,"trace","0","exception"));
 eq("PAST_DUE", at(actual,"trace","1","snapshot","currentState"));
 eq(null, at(actual,"trace","1","exception"));
 eq("ACTIVE", at(actual,"trace","2","snapshot","currentState"));
 eq(null, at(actual,"trace","2","exception"));
 }
 @Test void job_000023_5() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R09_SubscriptionLifecycle\nnew\tVFJJQUw=\nhandleEvent\tVVBHUkFERQ==\nhandleEvent\tUEFZTUVOVF9GQUlMUw==\nhandleEvent\tR1JBQ0VfRVhDRUVERUQ=\n");
 eq("ACTIVE", at(actual,"trace","0","snapshot","currentState"));
 eq(null, at(actual,"trace","0","exception"));
 eq("PAST_DUE", at(actual,"trace","1","snapshot","currentState"));
 eq(null, at(actual,"trace","1","exception"));
 eq("EXPIRED", at(actual,"trace","2","snapshot","currentState"));
 eq(null, at(actual,"trace","2","exception"));
 }
 @Test void job_000023_6() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R09_SubscriptionLifecycle\nnew\tVFJJQUw=\nhandleEvent\tVVBHUkFERQ==\nhandleEvent\tVVNFUl9DQU5DRUw=\nhandleEvent\tUkVBQ1RJVkFURQ==\n");
 eq("ACTIVE", at(actual,"trace","0","snapshot","currentState"));
 eq(null, at(actual,"trace","0","exception"));
 eq("CANCELED", at(actual,"trace","1","snapshot","currentState"));
 eq(null, at(actual,"trace","1","exception"));
 eq("ACTIVE", at(actual,"trace","2","snapshot","currentState"));
 eq(null, at(actual,"trace","2","exception"));
 }
 @Test void job_000023_7() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R09_SubscriptionLifecycle\nnew\tVFJJQUw=\nhandleEvent\tVVBHUkFERQ==\nhandleEvent\tVVNFUl9DQU5DRUw=\nhandleEvent\tQ1lDTEVfRU5E\n");
 eq("ACTIVE", at(actual,"trace","0","snapshot","currentState"));
 eq(null, at(actual,"trace","0","exception"));
 eq("CANCELED", at(actual,"trace","1","snapshot","currentState"));
 eq(null, at(actual,"trace","1","exception"));
 eq("EXPIRED", at(actual,"trace","2","snapshot","currentState"));
 eq(null, at(actual,"trace","2","exception"));
 }
 @Test void job_000038_0() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R03_PhoneValidation\nnew\nvalidatePhoneNumber\tMTIzNDU2Nzg5YQ==\n");
 eq("IllegalArgumentException", at(actual,"trace","0","exception"));
 }
 @Test void job_000038_1() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R03_PhoneValidation\nnew\nvalidatePhoneNumber\t~\n");
 eq("IllegalArgumentException", at(actual,"trace","0","exception"));
 }
 @Test void job_000038_2() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R03_PhoneValidation\nnew\nvalidatePhoneNumber\t\n");
 eq("IllegalArgumentException", at(actual,"trace","0","exception"));
 }
 @Test void job_000038_3() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R03_PhoneValidation\nnew\nvalidatePhoneNumber\tMTIzNDU2Nzg5\n");
 eq("IllegalArgumentException", at(actual,"trace","0","exception"));
 }
 @Test void job_000038_4() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R03_PhoneValidation\nnew\nvalidatePhoneNumber\tMTIzNDU2Nzg5MA==\n");
 eq(null, at(actual,"trace","0","exception"));
 }
 @Test void job_000038_5() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R03_PhoneValidation\nnew\nvalidatePhoneNumber\tMTIzNDU2Nzg5MDE=\n");
 eq(null, at(actual,"trace","0","exception"));
 }
 @Test void job_000038_6() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R03_PhoneValidation\nnew\nvalidatePhoneNumber\tMTIzNDU2Nzg5MDEy\n");
 eq("IllegalArgumentException", at(actual,"trace","0","exception"));
 }
 @Test void job_000040_0() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R01_Pagination\nnew\nresolvePagination\tLTE=\tMjA=\n");
 eq("IllegalArgumentException", at(actual,"trace","0","exception"));
 }
 @Test void job_000040_1() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R01_Pagination\nnew\nresolvePagination\tMA==\tMjA=\n");
 eq(null, at(actual,"trace","0","exception"));
 }
 @Test void job_000040_2() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R01_Pagination\nnew\nresolvePagination\tMA==\tMA==\n");
 eq("IllegalArgumentException", at(actual,"trace","0","exception"));
 }
 @Test void job_000040_3() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R01_Pagination\nnew\nresolvePagination\tMA==\tMQ==\n");
 eq(null, at(actual,"trace","0","exception"));
 }
 @Test void job_000040_4() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R01_Pagination\nnew\nresolvePagination\tMA==\tMTAw\n");
 eq(null, at(actual,"trace","0","exception"));
 }
 @Test void job_000040_5() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R01_Pagination\nnew\nresolvePagination\tMA==\tMTAx\n");
 eq("IllegalArgumentException", at(actual,"trace","0","exception"));
 }
 @Test void job_000042_0() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R02_PetAgeValidation\nnew\nvalidateBirthDate\tMjAyMC0wMS0wMQ==\tMjAyMy0wMS0wMQ==\n");
 eq(null, at(actual,"trace","0","exception"));
 }
 @Test void job_000042_1() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R02_PetAgeValidation\nnew\nvalidateBirthDate\t~\tMjAyMy0wMS0wMQ==\n");
 eq("IllegalArgumentException", at(actual,"trace","0","exception"));
 }
 @Test void job_000042_2() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R02_PetAgeValidation\nnew\nvalidateBirthDate\tMjAyNS0wMS0wMQ==\tMjAyMy0wMS0wMQ==\n");
 eq("IllegalArgumentException", at(actual,"trace","0","exception"));
 }
 @Test void job_000042_3() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R02_PetAgeValidation\nnew\nvalidateBirthDate\tMTk5MC0wMS0wMQ==\tMjAyMy0wMS0wMQ==\n");
 eq("IllegalArgumentException", at(actual,"trace","0","exception"));
 }
 @Test void job_000042_4() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R02_PetAgeValidation\nnew\nvalidateBirthDate\tMTk5My0wMS0wMQ==\tMjAyMy0wMS0wMQ==\n");
 eq(null, at(actual,"trace","0","exception"));
 }
 @Test void job_000042_5() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R02_PetAgeValidation\nnew\nvalidateBirthDate\tMjAyMy0wMS0wMQ==\tMjAyMy0wMS0wMQ==\n");
 eq(null, at(actual,"trace","0","exception"));
 }
 @Test void job_000043_0() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R05_DiscountShipping\nnew\ncalculatePricing\tR09MRA==\tNTAuMA==\t~\n");
 eq(20, at(actual,"trace","0","result","discountPercentage"));
 eq("FREE", at(actual,"trace","0","result","shippingType"));
 }
 @Test void job_000043_1() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R05_DiscountShipping\nnew\ncalculatePricing\tR09MRA==\tNDkuOTk=\t~\n");
 eq(15, at(actual,"trace","0","result","discountPercentage"));
 eq("STANDARD", at(actual,"trace","0","result","shippingType"));
 }
 @Test void job_000043_2() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R05_DiscountShipping\nnew\ncalculatePricing\tU0lMVkVS\tNzUuMA==\t~\n");
 eq(10, at(actual,"trace","0","result","discountPercentage"));
 eq("FREE", at(actual,"trace","0","result","shippingType"));
 }
 @Test void job_000043_3() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R05_DiscountShipping\nnew\ncalculatePricing\tU0lMVkVS\tNTAuMA==\tU0FWRTU=\n");
 eq(5, at(actual,"trace","0","result","discountPercentage"));
 eq("STANDARD", at(actual,"trace","0","result","shippingType"));
 }
 @Test void job_000043_4() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R05_DiscountShipping\nnew\ncalculatePricing\tQlJPTlpF\tMTAwLjA=\t~\n");
 eq(0, at(actual,"trace","0","result","discountPercentage"));
 eq("FREE", at(actual,"trace","0","result","shippingType"));
 }
 @Test void job_000043_5() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R05_DiscountShipping\nnew\ncalculatePricing\tQlJPTlpF\tMTAuMA==\t~\n");
 eq(0, at(actual,"trace","0","result","discountPercentage"));
 eq("STANDARD", at(actual,"trace","0","result","shippingType"));
 }
 @Test void job_000044_0() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R07_OrderLifecycle\nnew\tQ1JFQVRFRA==\nhandleEvent\tUEFZ\n");
 eq("PAID", at(actual,"trace","0","snapshot","currentState"));
 eq(null, at(actual,"trace","0","exception"));
 }
 @Test void job_000044_1() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R07_OrderLifecycle\nnew\tQ1JFQVRFRA==\nhandleEvent\tQ0FOQ0VM\n");
 eq("CANCELLED", at(actual,"trace","0","snapshot","currentState"));
 eq(null, at(actual,"trace","0","exception"));
 }
 @Test void job_000044_2() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R07_OrderLifecycle\nnew\tQ1JFQVRFRA==\nhandleEvent\tUEFZ\nhandleEvent\tRlVMRklMTA==\n");
 eq("PAID", at(actual,"trace","0","snapshot","currentState"));
 eq(null, at(actual,"trace","0","exception"));
 eq("FULFILLED", at(actual,"trace","1","snapshot","currentState"));
 eq(null, at(actual,"trace","1","exception"));
 }
 @Test void job_000044_3() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R07_OrderLifecycle\nnew\tQ1JFQVRFRA==\nhandleEvent\tUEFZ\nhandleEvent\tQ0FOQ0VM\n");
 eq("PAID", at(actual,"trace","0","snapshot","currentState"));
 eq(null, at(actual,"trace","0","exception"));
 eq("REFUNDED", at(actual,"trace","1","snapshot","currentState"));
 eq(null, at(actual,"trace","1","exception"));
 }
 @Test void job_000044_4() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R07_OrderLifecycle\nnew\tQ1JFQVRFRA==\nhandleEvent\tRlVMRklMTA==\n");
 eq("CREATED", at(actual,"trace","0","snapshot","currentState"));
 eq("IllegalStateException", at(actual,"trace","0","exception"));
 }
 @Test void job_000063_0() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R09_SubscriptionLifecycle\nnew\tVFJJQUw=\nhandleEvent\tVVBHUkFERQ==\n");
 eq("ACTIVE", at(actual,"trace","0","snapshot","currentState"));
 eq(null, at(actual,"trace","0","exception"));
 }
 @Test void job_000063_1() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R09_SubscriptionLifecycle\nnew\tVFJJQUw=\nhandleEvent\tQ1lDTEVfRU5E\n");
 eq("EXPIRED", at(actual,"trace","0","snapshot","currentState"));
 eq(null, at(actual,"trace","0","exception"));
 }
 @Test void job_000063_2() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R09_SubscriptionLifecycle\nnew\tVFJJQUw=\nhandleEvent\tVVBHUkFERQ==\nhandleEvent\tUEFZTUVOVF9GQUlMUw==\n");
 eq("ACTIVE", at(actual,"trace","0","snapshot","currentState"));
 eq(null, at(actual,"trace","0","exception"));
 eq("PAST_DUE", at(actual,"trace","1","snapshot","currentState"));
 eq(null, at(actual,"trace","1","exception"));
 }
 @Test void job_000063_3() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R09_SubscriptionLifecycle\nnew\tVFJJQUw=\nhandleEvent\tVVBHUkFERQ==\nhandleEvent\tVVNFUl9DQU5DRUw=\n");
 eq("ACTIVE", at(actual,"trace","0","snapshot","currentState"));
 eq(null, at(actual,"trace","0","exception"));
 eq("CANCELED", at(actual,"trace","1","snapshot","currentState"));
 eq(null, at(actual,"trace","1","exception"));
 }
 @Test void job_000063_4() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R09_SubscriptionLifecycle\nnew\tVFJJQUw=\nhandleEvent\tVVBHUkFERQ==\nhandleEvent\tUEFZTUVOVF9GQUlMUw==\nhandleEvent\tUEFZTUVOVF9SRUNPVkVSUw==\n");
 eq("ACTIVE", at(actual,"trace","0","snapshot","currentState"));
 eq(null, at(actual,"trace","0","exception"));
 eq("PAST_DUE", at(actual,"trace","1","snapshot","currentState"));
 eq(null, at(actual,"trace","1","exception"));
 eq("ACTIVE", at(actual,"trace","2","snapshot","currentState"));
 eq(null, at(actual,"trace","2","exception"));
 }
 @Test void job_000063_5() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R09_SubscriptionLifecycle\nnew\tVFJJQUw=\nhandleEvent\tVVBHUkFERQ==\nhandleEvent\tUEFZTUVOVF9GQUlMUw==\nhandleEvent\tR1JBQ0VfRVhDRUVERUQ=\n");
 eq("ACTIVE", at(actual,"trace","0","snapshot","currentState"));
 eq(null, at(actual,"trace","0","exception"));
 eq("PAST_DUE", at(actual,"trace","1","snapshot","currentState"));
 eq(null, at(actual,"trace","1","exception"));
 eq("EXPIRED", at(actual,"trace","2","snapshot","currentState"));
 eq(null, at(actual,"trace","2","exception"));
 }
 @Test void job_000063_6() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R09_SubscriptionLifecycle\nnew\tVFJJQUw=\nhandleEvent\tVVBHUkFERQ==\nhandleEvent\tVVNFUl9DQU5DRUw=\nhandleEvent\tUkVBQ1RJVkFURQ==\n");
 eq("ACTIVE", at(actual,"trace","0","snapshot","currentState"));
 eq(null, at(actual,"trace","0","exception"));
 eq("CANCELED", at(actual,"trace","1","snapshot","currentState"));
 eq(null, at(actual,"trace","1","exception"));
 eq("ACTIVE", at(actual,"trace","2","snapshot","currentState"));
 eq(null, at(actual,"trace","2","exception"));
 }
 @Test void job_000063_7() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R09_SubscriptionLifecycle\nnew\tVFJJQUw=\nhandleEvent\tVVBHUkFERQ==\nhandleEvent\tVVNFUl9DQU5DRUw=\nhandleEvent\tQ1lDTEVfRU5E\n");
 eq("ACTIVE", at(actual,"trace","0","snapshot","currentState"));
 eq(null, at(actual,"trace","0","exception"));
 eq("CANCELED", at(actual,"trace","1","snapshot","currentState"));
 eq(null, at(actual,"trace","1","exception"));
 eq("EXPIRED", at(actual,"trace","2","snapshot","currentState"));
 eq(null, at(actual,"trace","2","exception"));
 }
 @Test void job_000066_0() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R05_DiscountShipping\nnew\ncalculatePricing\tR09MRA==\tNTAuMA==\t~\n");
 eq(20, at(actual,"trace","0","result","discountPercentage"));
 eq("FREE", at(actual,"trace","0","result","shippingType"));
 }
 @Test void job_000066_1() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R05_DiscountShipping\nnew\ncalculatePricing\tR09MRA==\tNDkuOTk=\t~\n");
 eq(15, at(actual,"trace","0","result","discountPercentage"));
 eq("STANDARD", at(actual,"trace","0","result","shippingType"));
 }
 @Test void job_000066_2() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R05_DiscountShipping\nnew\ncalculatePricing\tU0lMVkVS\tNzUuMA==\t~\n");
 eq(10, at(actual,"trace","0","result","discountPercentage"));
 eq("FREE", at(actual,"trace","0","result","shippingType"));
 }
 @Test void job_000066_3() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R05_DiscountShipping\nnew\ncalculatePricing\tU0lMVkVS\tNTAuMA==\tU0FWRTU=\n");
 eq(5, at(actual,"trace","0","result","discountPercentage"));
 eq("STANDARD", at(actual,"trace","0","result","shippingType"));
 }
 @Test void job_000066_4() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R05_DiscountShipping\nnew\ncalculatePricing\tQlJPTlpF\tMTAwLjA=\t~\n");
 eq(0, at(actual,"trace","0","result","discountPercentage"));
 eq("FREE", at(actual,"trace","0","result","shippingType"));
 }
 @Test void job_000066_5() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R05_DiscountShipping\nnew\ncalculatePricing\tQlJPTlpF\tMTAuMA==\t~\n");
 eq(0, at(actual,"trace","0","result","discountPercentage"));
 eq("STANDARD", at(actual,"trace","0","result","shippingType"));
 }
 @Test void job_000069_0() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R11_EcommerceCheckout\nnew\tMTA=\npreparePayment\tMQ==\tMTAuMA==\tZmFsc2U=\t~\n");
 eq(null, at(actual,"trace","0","exception"));
 eq("AWAITING_PAYMENT", at(actual,"trace","0","snapshot","state"));
 eq(10, at(actual,"trace","0","snapshot","stock"));
 eq("SUCCESS", at(actual,"trace","0","result","status"));
 eq(10.0, at(actual,"trace","0","result","finalPrice"));
 }
 @Test void job_000069_1() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R11_EcommerceCheckout\nnew\tMTA=\npreparePayment\tMjA=\tMTAuMA==\tZmFsc2U=\t~\n");
 eq(null, at(actual,"trace","0","exception"));
 eq("CART", at(actual,"trace","0","snapshot","state"));
 eq(10, at(actual,"trace","0","snapshot","stock"));
 eq("OUT_OF_STOCK", at(actual,"trace","0","result","status"));
 eq(0.0, at(actual,"trace","0","result","finalPrice"));
 }
 @Test void job_000069_2() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R11_EcommerceCheckout\nnew\tNTA=\npreparePayment\tMTA=\tMjAuMA==\tdHJ1ZQ==\tRElTQ09VTlQxMA==\n");
 eq(null, at(actual,"trace","0","exception"));
 eq("AWAITING_PAYMENT", at(actual,"trace","0","snapshot","state"));
 eq(50, at(actual,"trace","0","snapshot","stock"));
 eq("SUCCESS", at(actual,"trace","0","result","status"));
 eq(140.0, at(actual,"trace","0","result","finalPrice"));
 }
 @Test void job_000069_3() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R11_EcommerceCheckout\nnew\tMTA=\npreparePayment\tNQ==\tMTAuMA==\tZmFsc2U=\t~\nconfirmPayment\tdHJ1ZQ==\tNQ==\n");
 eq(null, at(actual,"trace","0","exception"));
 eq("AWAITING_PAYMENT", at(actual,"trace","0","snapshot","state"));
 eq(10, at(actual,"trace","0","snapshot","stock"));
 eq("SUCCESS", at(actual,"trace","0","result","status"));
 eq(50.0, at(actual,"trace","0","result","finalPrice"));
 eq(null, at(actual,"trace","1","exception"));
 eq("COMPLETED", at(actual,"trace","1","snapshot","state"));
 eq(5, at(actual,"trace","1","snapshot","stock"));
 eq("SUCCESS", at(actual,"trace","1","result","status"));
 eq(0.0, at(actual,"trace","1","result","finalPrice"));
 }
 @Test void job_000069_4() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R11_EcommerceCheckout\nnew\tMTA=\npreparePayment\tNQ==\tMTAuMA==\tZmFsc2U=\t~\nconfirmPayment\tZmFsc2U=\tNQ==\n");
 eq(null, at(actual,"trace","0","exception"));
 eq("AWAITING_PAYMENT", at(actual,"trace","0","snapshot","state"));
 eq(10, at(actual,"trace","0","snapshot","stock"));
 eq("SUCCESS", at(actual,"trace","0","result","status"));
 eq(50.0, at(actual,"trace","0","result","finalPrice"));
 eq(null, at(actual,"trace","1","exception"));
 eq("ABANDONED", at(actual,"trace","1","snapshot","state"));
 eq(10, at(actual,"trace","1","snapshot","stock"));
 eq("PAYMENT_REJECTED", at(actual,"trace","1","result","status"));
 eq(0.0, at(actual,"trace","1","result","finalPrice"));
 }
 @Test void job_000071_0() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R02_PetAgeValidation\nnew\nvalidateBirthDate\tMjAyMC0wMS0wMQ==\tMjAyMy0wMS0wMQ==\n");
 eq(null, at(actual,"trace","0","exception"));
 }
 @Test void job_000071_1() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R02_PetAgeValidation\nnew\nvalidateBirthDate\t~\tMjAyMy0wMS0wMQ==\n");
 eq("IllegalArgumentException", at(actual,"trace","0","exception"));
 }
 @Test void job_000071_2() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R02_PetAgeValidation\nnew\nvalidateBirthDate\tMjAyNS0wMS0wMQ==\tMjAyMy0wMS0wMQ==\n");
 eq("IllegalArgumentException", at(actual,"trace","0","exception"));
 }
 @Test void job_000071_3() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R02_PetAgeValidation\nnew\nvalidateBirthDate\tMTk5MC0wMS0wMQ==\tMjAyMy0wMS0wMQ==\n");
 eq("IllegalArgumentException", at(actual,"trace","0","exception"));
 }
 @Test void job_000071_4() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R02_PetAgeValidation\nnew\nvalidateBirthDate\tMTk5My0wMS0wMQ==\tMjAyMy0wMS0wMQ==\n");
 eq(null, at(actual,"trace","0","exception"));
 }
 @Test void job_000071_5() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R02_PetAgeValidation\nnew\nvalidateBirthDate\tMjAyMy0wMS0wMQ==\tMjAyMy0wMS0wMQ==\n");
 eq(null, at(actual,"trace","0","exception"));
 }
 @Test void job_000077_0() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R12_FlightReservation\nnew\tMTA=\nbook\tMQ==\tRUNPTk9NWQ==\tZmFsc2U=\tMA==\n");
 eq(null, at(actual,"trace","0","exception"));
 eq("CONFIRMED", at(actual,"trace","0","snapshot","status"));
 eq(9, at(actual,"trace","0","snapshot","availableSeats"));
 eq("SUCCESS", at(actual,"trace","0","result","outcome"));
 eq(200, at(actual,"trace","0","result","chargedPrice"));
 }
 @Test void job_000077_1() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R12_FlightReservation\nnew\tMTA=\nbook\tOQ==\tRUNPTk9NWQ==\tZmFsc2U=\tMA==\n");
 eq(null, at(actual,"trace","0","exception"));
 eq("CONFIRMED", at(actual,"trace","0","snapshot","status"));
 eq(1, at(actual,"trace","0","snapshot","availableSeats"));
 eq("SUCCESS", at(actual,"trace","0","result","outcome"));
 eq(1800, at(actual,"trace","0","result","chargedPrice"));
 }
 @Test void job_000077_3() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R12_FlightReservation\nnew\tNQ==\nbook\tMQ==\tRUNPTk9NWQ==\tZmFsc2U=\tMA==\ncheckIn\n");
 eq(null, at(actual,"trace","0","exception"));
 eq("CONFIRMED", at(actual,"trace","0","snapshot","status"));
 eq(4, at(actual,"trace","0","snapshot","availableSeats"));
 eq("SUCCESS", at(actual,"trace","0","result","outcome"));
 eq(200, at(actual,"trace","0","result","chargedPrice"));
 eq(null, at(actual,"trace","1","exception"));
 eq("CHECKED_IN", at(actual,"trace","1","snapshot","status"));
 eq(4, at(actual,"trace","1","snapshot","availableSeats"));
 eq("SUCCESS", at(actual,"trace","1","result","outcome"));
 eq(0, at(actual,"trace","1","result","chargedPrice"));
 }
 @Test void job_000077_4() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R12_FlightReservation\nnew\tNQ==\nbook\tMQ==\tRUNPTk9NWQ==\tZmFsc2U=\tMA==\ncancel\tNw==\tMQ==\n");
 eq(null, at(actual,"trace","0","exception"));
 eq("CONFIRMED", at(actual,"trace","0","snapshot","status"));
 eq(4, at(actual,"trace","0","snapshot","availableSeats"));
 eq("SUCCESS", at(actual,"trace","0","result","outcome"));
 eq(200, at(actual,"trace","0","result","chargedPrice"));
 eq(null, at(actual,"trace","1","exception"));
 eq("CANCELLED", at(actual,"trace","1","snapshot","status"));
 eq(5, at(actual,"trace","1","snapshot","availableSeats"));
 eq("CANCELLED_WITH_REFUND", at(actual,"trace","1","result","outcome"));
 eq(0, at(actual,"trace","1","result","chargedPrice"));
 }
 @Test void job_000077_5() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R12_FlightReservation\nnew\tNQ==\nbook\tMQ==\tRUNPTk9NWQ==\tZmFsc2U=\tMA==\ncancel\tNg==\tMQ==\n");
 eq(null, at(actual,"trace","0","exception"));
 eq("CONFIRMED", at(actual,"trace","0","snapshot","status"));
 eq(4, at(actual,"trace","0","snapshot","availableSeats"));
 eq("SUCCESS", at(actual,"trace","0","result","outcome"));
 eq(200, at(actual,"trace","0","result","chargedPrice"));
 eq(null, at(actual,"trace","1","exception"));
 eq("CANCELLED", at(actual,"trace","1","snapshot","status"));
 eq(5, at(actual,"trace","1","snapshot","availableSeats"));
 eq("CANCELLED_NO_REFUND", at(actual,"trace","1","result","outcome"));
 eq(0, at(actual,"trace","1","result","chargedPrice"));
 }
 @Test void job_000079_0() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R08_AccountLockout\nnew\nhandleEvent\tTE9HSU5fU1VDQ0VTUw==\n");
 eq("ACTIVE", at(actual,"trace","0","snapshot","currentState"));
 eq(0, at(actual,"trace","0","snapshot","consecutiveFailedAttempts"));
 eq(null, at(actual,"trace","0","exception"));
 }
 @Test void job_000079_1() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R08_AccountLockout\nnew\nhandleEvent\tTE9HSU5fRkFJTFVSRQ==\nhandleEvent\tTE9HSU5fRkFJTFVSRQ==\nhandleEvent\tTE9HSU5fRkFJTFVSRQ==\n");
 eq("ACTIVE", at(actual,"trace","0","snapshot","currentState"));
 eq(1, at(actual,"trace","0","snapshot","consecutiveFailedAttempts"));
 eq(null, at(actual,"trace","0","exception"));
 eq("ACTIVE", at(actual,"trace","1","snapshot","currentState"));
 eq(2, at(actual,"trace","1","snapshot","consecutiveFailedAttempts"));
 eq(null, at(actual,"trace","1","exception"));
 eq("LOCKED_FAILED_LOGINS", at(actual,"trace","2","snapshot","currentState"));
 eq(3, at(actual,"trace","2","snapshot","consecutiveFailedAttempts"));
 eq(null, at(actual,"trace","2","exception"));
 }
 @Test void job_000079_2() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R08_AccountLockout\nnew\nhandleEvent\tUkVRVUlSRV9SRVNFVA==\nhandleEvent\tUkVTRVRfU1VDQ0VTUw==\nhandleEvent\tQURNSU5fU1VTUEVORA==\nhandleEvent\tQURNSU5fVU5MT0NL\n");
 eq("PASSWORD_RESET_REQUIRED", at(actual,"trace","0","snapshot","currentState"));
 eq(0, at(actual,"trace","0","snapshot","consecutiveFailedAttempts"));
 eq(null, at(actual,"trace","0","exception"));
 eq("ACTIVE", at(actual,"trace","1","snapshot","currentState"));
 eq(0, at(actual,"trace","1","snapshot","consecutiveFailedAttempts"));
 eq(null, at(actual,"trace","1","exception"));
 eq("SUSPENDED", at(actual,"trace","2","snapshot","currentState"));
 eq(0, at(actual,"trace","2","snapshot","consecutiveFailedAttempts"));
 eq(null, at(actual,"trace","2","exception"));
 eq("SUSPENDED", at(actual,"trace","3","snapshot","currentState"));
 eq(0, at(actual,"trace","3","snapshot","consecutiveFailedAttempts"));
 eq("IllegalStateException", at(actual,"trace","3","exception"));
 }
 @Test void job_000079_3() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R08_AccountLockout\nnew\nhandleEvent\tTE9HSU5fRkFJTFVSRQ==\nhandleEvent\tTE9HSU5fRkFJTFVSRQ==\nhandleEvent\tTE9HSU5fRkFJTFVSRQ==\nhandleEvent\tTE9HSU5fU1VDQ0VTUw==\nhandleEvent\tQURNSU5fVU5MT0NL\n");
 eq("ACTIVE", at(actual,"trace","0","snapshot","currentState"));
 eq(1, at(actual,"trace","0","snapshot","consecutiveFailedAttempts"));
 eq(null, at(actual,"trace","0","exception"));
 eq("ACTIVE", at(actual,"trace","1","snapshot","currentState"));
 eq(2, at(actual,"trace","1","snapshot","consecutiveFailedAttempts"));
 eq(null, at(actual,"trace","1","exception"));
 eq("LOCKED_FAILED_LOGINS", at(actual,"trace","2","snapshot","currentState"));
 eq(3, at(actual,"trace","2","snapshot","consecutiveFailedAttempts"));
 eq(null, at(actual,"trace","2","exception"));
 eq("LOCKED_FAILED_LOGINS", at(actual,"trace","3","snapshot","currentState"));
 eq(3, at(actual,"trace","3","snapshot","consecutiveFailedAttempts"));
 eq("IllegalStateException", at(actual,"trace","3","exception"));
 eq("ACTIVE", at(actual,"trace","4","snapshot","currentState"));
 eq(0, at(actual,"trace","4","snapshot","consecutiveFailedAttempts"));
 eq(null, at(actual,"trace","4","exception"));
 }
 @Test void job_000088_0() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R03_PhoneValidation\nnew\nvalidatePhoneNumber\tMTIzNDU2Nzg5MA==\n");
 eq(null, at(actual,"trace","0","exception"));
 }
 @Test void job_000088_1() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R03_PhoneValidation\nnew\nvalidatePhoneNumber\tMTIzNDU2Nzg5MDE=\n");
 eq(null, at(actual,"trace","0","exception"));
 }
 @Test void job_000088_2() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R03_PhoneValidation\nnew\nvalidatePhoneNumber\tMTIzNDVhYmNkZQ==\n");
 eq("IllegalArgumentException", at(actual,"trace","0","exception"));
 }
 @Test void job_000088_3() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R03_PhoneValidation\nnew\nvalidatePhoneNumber\t\n");
 eq("IllegalArgumentException", at(actual,"trace","0","exception"));
 }
 @Test void job_000088_4() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R03_PhoneValidation\nnew\nvalidatePhoneNumber\t~\n");
 eq("IllegalArgumentException", at(actual,"trace","0","exception"));
 }
 @Test void job_000088_5() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R03_PhoneValidation\nnew\nvalidatePhoneNumber\tMTIzNDU2Nzg5\n");
 eq("IllegalArgumentException", at(actual,"trace","0","exception"));
 }
 @Test void job_000088_6() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R03_PhoneValidation\nnew\nvalidatePhoneNumber\tMTIzNDU2Nzg5MDEy\n");
 eq("IllegalArgumentException", at(actual,"trace","0","exception"));
 }
 @Test void job_000098_0() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R04_CreditApproval\nnew\nevaluate\tNzIw\tMC4zNQ==\tNQ==\n");
 eq("APPROVED_TIER_1", at(actual,"trace","0","result","decision"));
 eq(4.5, at(actual,"trace","0","result","interestRate"));
 }
 @Test void job_000098_1() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R04_CreditApproval\nnew\nevaluate\tNzE5\tMC4zNQ==\tMg==\n");
 eq("APPROVED_TIER_2", at(actual,"trace","0","result","decision"));
 eq(6.5, at(actual,"trace","0","result","interestRate"));
 }
 @Test void job_000098_2() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R04_CreditApproval\nnew\nevaluate\tNzE5\tMC40NQ==\tMw==\n");
 eq("MANUAL_REVIEW", at(actual,"trace","0","result","decision"));
 eq(0, at(actual,"trace","0","result","interestRate"));
 }
 @Test void job_000098_3() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R04_CreditApproval\nnew\nevaluate\tNjQ5\tMC4y\tMTA=\n");
 eq("REJECTED", at(actual,"trace","0","result","decision"));
 eq(0, at(actual,"trace","0","result","interestRate"));
 }
 @Test void job_000098_4() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R04_CreditApproval\nnew\nevaluate\tNzAw\tMC40Ng==\tNQ==\n");
 eq("REJECTED", at(actual,"trace","0","result","decision"));
 eq(0, at(actual,"trace","0","result","interestRate"));
 }
 @Test void job_000099_0() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R02_PetAgeValidation\nnew\nvalidateBirthDate\tMjAyMC0wMS0wMQ==\tMjAyMy0wMS0wMQ==\n");
 eq(null, at(actual,"trace","0","exception"));
 }
 @Test void job_000099_1() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R02_PetAgeValidation\nnew\nvalidateBirthDate\t~\tMjAyMy0wMS0wMQ==\n");
 eq("IllegalArgumentException", at(actual,"trace","0","exception"));
 }
 @Test void job_000099_2() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R02_PetAgeValidation\nnew\nvalidateBirthDate\tMjAyNS0wMS0wMQ==\tMjAyMy0wMS0wMQ==\n");
 eq("IllegalArgumentException", at(actual,"trace","0","exception"));
 }
 @Test void job_000099_3() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R02_PetAgeValidation\nnew\nvalidateBirthDate\tMTk5MC0wMS0wMQ==\tMjAyMy0wMS0wMQ==\n");
 eq("IllegalArgumentException", at(actual,"trace","0","exception"));
 }
 @Test void job_000099_4() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R02_PetAgeValidation\nnew\nvalidateBirthDate\tMTk5My0wMS0wMQ==\tMjAyMy0wMS0wMQ==\n");
 eq(null, at(actual,"trace","0","exception"));
 }
 @Test void job_000099_5() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R02_PetAgeValidation\nnew\nvalidateBirthDate\tMjAyMy0wMS0wMQ==\tMjAyMy0wMS0wMQ==\n");
 eq(null, at(actual,"trace","0","exception"));
 }
 @Test void job_000106_0() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R07_OrderLifecycle\nnew\tQ1JFQVRFRA==\nhandleEvent\tUEFZ\n");
 eq("PAID", at(actual,"trace","0","snapshot","currentState"));
 eq(null, at(actual,"trace","0","exception"));
 }
 @Test void job_000106_1() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R07_OrderLifecycle\nnew\tQ1JFQVRFRA==\nhandleEvent\tQ0FOQ0VM\n");
 eq("CANCELLED", at(actual,"trace","0","snapshot","currentState"));
 eq(null, at(actual,"trace","0","exception"));
 }
 @Test void job_000106_2() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R07_OrderLifecycle\nnew\tQ1JFQVRFRA==\nhandleEvent\tUEFZ\nhandleEvent\tRlVMRklMTA==\n");
 eq("PAID", at(actual,"trace","0","snapshot","currentState"));
 eq(null, at(actual,"trace","0","exception"));
 eq("FULFILLED", at(actual,"trace","1","snapshot","currentState"));
 eq(null, at(actual,"trace","1","exception"));
 }
 @Test void job_000106_3() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R07_OrderLifecycle\nnew\tQ1JFQVRFRA==\nhandleEvent\tUEFZ\nhandleEvent\tQ0FOQ0VM\n");
 eq("PAID", at(actual,"trace","0","snapshot","currentState"));
 eq(null, at(actual,"trace","0","exception"));
 eq("REFUNDED", at(actual,"trace","1","snapshot","currentState"));
 eq(null, at(actual,"trace","1","exception"));
 }
 @Test void job_000106_4() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R07_OrderLifecycle\nnew\tQ1JFQVRFRA==\nhandleEvent\tRlVMRklMTA==\n");
 eq("CREATED", at(actual,"trace","0","snapshot","currentState"));
 eq("IllegalStateException", at(actual,"trace","0","exception"));
 }
 @Test void job_000107_0() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R06_InsurancePremium\nnew\nassessRisk\tMzA=\tMTUw\tZmFsc2U=\tdHJ1ZQ==\n");
 eq("DECLINED", at(actual,"trace","0","result","category"));
 eq(0, at(actual,"trace","0","result","surchargePercent"));
 }
 @Test void job_000107_1() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R06_InsurancePremium\nnew\nassessRisk\tMjA=\tMjUw\tZmFsc2U=\tZmFsc2U=\n");
 eq("HIGH", at(actual,"trace","0","result","category"));
 eq(50, at(actual,"trace","0","result","surchargePercent"));
 }
 @Test void job_000107_2() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R06_InsurancePremium\nnew\nassessRisk\tMjQ=\tMTAw\tZmFsc2U=\tZmFsc2U=\n");
 eq("MODERATE", at(actual,"trace","0","result","category"));
 eq(20, at(actual,"trace","0","result","surchargePercent"));
 }
 @Test void job_000107_3() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R06_InsurancePremium\nnew\nassessRisk\tMjU=\tMTAw\tdHJ1ZQ==\tZmFsc2U=\n");
 eq("MODERATE", at(actual,"trace","0","result","category"));
 eq(25, at(actual,"trace","0","result","surchargePercent"));
 }
 @Test void job_000107_4() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R06_InsurancePremium\nnew\nassessRisk\tNDA=\tMTIw\tZmFsc2U=\tZmFsc2U=\n");
 eq("STANDARD", at(actual,"trace","0","result","category"));
 eq(0, at(actual,"trace","0","result","surchargePercent"));
 }
 @Test void job_000110_0() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R04_CreditApproval\nnew\nevaluate\tNzIw\tMC4zNQ==\tMA==\n");
 eq("APPROVED_TIER_1", at(actual,"trace","0","result","decision"));
 eq(4.5, at(actual,"trace","0","result","interestRate"));
 }
 @Test void job_000110_1() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R04_CreditApproval\nnew\nevaluate\tNjUw\tMC4zNQ==\tMg==\n");
 eq("APPROVED_TIER_2", at(actual,"trace","0","result","decision"));
 eq(6.5, at(actual,"trace","0","result","interestRate"));
 }
 @Test void job_000110_2() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R04_CreditApproval\nnew\nevaluate\tNjUw\tMC4zNg==\tMw==\n");
 eq("MANUAL_REVIEW", at(actual,"trace","0","result","decision"));
 eq(0, at(actual,"trace","0","result","interestRate"));
 }
 @Test void job_000110_3() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R04_CreditApproval\nnew\nevaluate\tNjQ5\tMC4y\tNQ==\n");
 eq("REJECTED", at(actual,"trace","0","result","decision"));
 eq(0, at(actual,"trace","0","result","interestRate"));
 }
 @Test void job_000110_4() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R04_CreditApproval\nnew\nevaluate\tNzAw\tMC40Ng==\tNQ==\n");
 eq("REJECTED", at(actual,"trace","0","result","decision"));
 eq(0, at(actual,"trace","0","result","interestRate"));
 }
 @Test void job_000116_0() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R09_SubscriptionLifecycle\nnew\tVFJJQUw=\nhandleEvent\tVVBHUkFERQ==\n");
 eq("ACTIVE", at(actual,"trace","0","snapshot","currentState"));
 eq(null, at(actual,"trace","0","exception"));
 }
 @Test void job_000116_1() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R09_SubscriptionLifecycle\nnew\tVFJJQUw=\nhandleEvent\tQ1lDTEVfRU5E\n");
 eq("EXPIRED", at(actual,"trace","0","snapshot","currentState"));
 eq(null, at(actual,"trace","0","exception"));
 }
 @Test void job_000116_2() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R09_SubscriptionLifecycle\nnew\tVFJJQUw=\nhandleEvent\tVVBHUkFERQ==\nhandleEvent\tUEFZTUVOVF9GQUlMUw==\n");
 eq("ACTIVE", at(actual,"trace","0","snapshot","currentState"));
 eq(null, at(actual,"trace","0","exception"));
 eq("PAST_DUE", at(actual,"trace","1","snapshot","currentState"));
 eq(null, at(actual,"trace","1","exception"));
 }
 @Test void job_000116_3() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R09_SubscriptionLifecycle\nnew\tVFJJQUw=\nhandleEvent\tVVBHUkFERQ==\nhandleEvent\tVVNFUl9DQU5DRUw=\n");
 eq("ACTIVE", at(actual,"trace","0","snapshot","currentState"));
 eq(null, at(actual,"trace","0","exception"));
 eq("CANCELED", at(actual,"trace","1","snapshot","currentState"));
 eq(null, at(actual,"trace","1","exception"));
 }
 @Test void job_000116_4() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R09_SubscriptionLifecycle\nnew\tVFJJQUw=\nhandleEvent\tVVBHUkFERQ==\nhandleEvent\tUEFZTUVOVF9GQUlMUw==\nhandleEvent\tUEFZTUVOVF9SRUNPVkVSUw==\n");
 eq("ACTIVE", at(actual,"trace","0","snapshot","currentState"));
 eq(null, at(actual,"trace","0","exception"));
 eq("PAST_DUE", at(actual,"trace","1","snapshot","currentState"));
 eq(null, at(actual,"trace","1","exception"));
 eq("ACTIVE", at(actual,"trace","2","snapshot","currentState"));
 eq(null, at(actual,"trace","2","exception"));
 }
 @Test void job_000116_5() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R09_SubscriptionLifecycle\nnew\tVFJJQUw=\nhandleEvent\tVVBHUkFERQ==\nhandleEvent\tUEFZTUVOVF9GQUlMUw==\nhandleEvent\tR1JBQ0VfRVhDRUVERUQ=\n");
 eq("ACTIVE", at(actual,"trace","0","snapshot","currentState"));
 eq(null, at(actual,"trace","0","exception"));
 eq("PAST_DUE", at(actual,"trace","1","snapshot","currentState"));
 eq(null, at(actual,"trace","1","exception"));
 eq("EXPIRED", at(actual,"trace","2","snapshot","currentState"));
 eq(null, at(actual,"trace","2","exception"));
 }
 @Test void job_000116_6() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R09_SubscriptionLifecycle\nnew\tVFJJQUw=\nhandleEvent\tVVBHUkFERQ==\nhandleEvent\tVVNFUl9DQU5DRUw=\nhandleEvent\tUkVBQ1RJVkFURQ==\n");
 eq("ACTIVE", at(actual,"trace","0","snapshot","currentState"));
 eq(null, at(actual,"trace","0","exception"));
 eq("CANCELED", at(actual,"trace","1","snapshot","currentState"));
 eq(null, at(actual,"trace","1","exception"));
 eq("ACTIVE", at(actual,"trace","2","snapshot","currentState"));
 eq(null, at(actual,"trace","2","exception"));
 }
 @Test void job_000116_7() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R09_SubscriptionLifecycle\nnew\tVFJJQUw=\nhandleEvent\tVVBHUkFERQ==\nhandleEvent\tVVNFUl9DQU5DRUw=\nhandleEvent\tQ1lDTEVfRU5E\n");
 eq("ACTIVE", at(actual,"trace","0","snapshot","currentState"));
 eq(null, at(actual,"trace","0","exception"));
 eq("CANCELED", at(actual,"trace","1","snapshot","currentState"));
 eq(null, at(actual,"trace","1","exception"));
 eq("EXPIRED", at(actual,"trace","2","snapshot","currentState"));
 eq(null, at(actual,"trace","2","exception"));
 }
 @Test void job_000121_0() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R07_OrderLifecycle\nnew\tQ1JFQVRFRA==\nhandleEvent\tUEFZ\n");
 eq("PAID", at(actual,"trace","0","snapshot","currentState"));
 eq(null, at(actual,"trace","0","exception"));
 }
 @Test void job_000121_1() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R07_OrderLifecycle\nnew\tQ1JFQVRFRA==\nhandleEvent\tQ0FOQ0VM\n");
 eq("CANCELLED", at(actual,"trace","0","snapshot","currentState"));
 eq(null, at(actual,"trace","0","exception"));
 }
 @Test void job_000121_2() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R07_OrderLifecycle\nnew\tQ1JFQVRFRA==\nhandleEvent\tUEFZ\nhandleEvent\tRlVMRklMTA==\n");
 eq("PAID", at(actual,"trace","0","snapshot","currentState"));
 eq(null, at(actual,"trace","0","exception"));
 eq("FULFILLED", at(actual,"trace","1","snapshot","currentState"));
 eq(null, at(actual,"trace","1","exception"));
 }
 @Test void job_000121_3() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R07_OrderLifecycle\nnew\tQ1JFQVRFRA==\nhandleEvent\tUEFZ\nhandleEvent\tQ0FOQ0VM\n");
 eq("PAID", at(actual,"trace","0","snapshot","currentState"));
 eq(null, at(actual,"trace","0","exception"));
 eq("REFUNDED", at(actual,"trace","1","snapshot","currentState"));
 eq(null, at(actual,"trace","1","exception"));
 }
 @Test void job_000121_4() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R07_OrderLifecycle\nnew\tQ1JFQVRFRA==\nhandleEvent\tRlVMRklMTA==\n");
 eq("CREATED", at(actual,"trace","0","snapshot","currentState"));
 eq("IllegalStateException", at(actual,"trace","0","exception"));
 }
 @Test void job_000126_0() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R11_EcommerceCheckout\nnew\tMTA=\npreparePayment\tMQ==\tMTAuMA==\tZmFsc2U=\t~\n");
 eq(null, at(actual,"trace","0","exception"));
 eq("AWAITING_PAYMENT", at(actual,"trace","0","snapshot","state"));
 eq(10, at(actual,"trace","0","snapshot","stock"));
 eq("SUCCESS", at(actual,"trace","0","result","status"));
 eq(10.0, at(actual,"trace","0","result","finalPrice"));
 }
 @Test void job_000126_2() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R11_EcommerceCheckout\nnew\tNQ==\npreparePayment\tMjA=\tMTAuMA==\tZmFsc2U=\t~\n");
 eq(null, at(actual,"trace","0","exception"));
 eq("CART", at(actual,"trace","0","snapshot","state"));
 eq(5, at(actual,"trace","0","snapshot","stock"));
 eq("OUT_OF_STOCK", at(actual,"trace","0","result","status"));
 eq(0.0, at(actual,"trace","0","result","finalPrice"));
 }
 @Test void job_000126_3() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R11_EcommerceCheckout\nnew\tMTAw\npreparePayment\tMTA=\tMTAuMA==\tdHJ1ZQ==\t~\n");
 eq(null, at(actual,"trace","0","exception"));
 eq("AWAITING_PAYMENT", at(actual,"trace","0","snapshot","state"));
 eq(100, at(actual,"trace","0","snapshot","stock"));
 eq("SUCCESS", at(actual,"trace","0","result","status"));
 eq(80.0, at(actual,"trace","0","result","finalPrice"));
 }
 @Test void job_000126_4() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R11_EcommerceCheckout\nnew\tMTAw\npreparePayment\tMTA=\tMTAuMA==\tZmFsc2U=\tRElTQ09VTlQxMA==\n");
 eq(null, at(actual,"trace","0","exception"));
 eq("AWAITING_PAYMENT", at(actual,"trace","0","snapshot","state"));
 eq(100, at(actual,"trace","0","snapshot","stock"));
 eq("SUCCESS", at(actual,"trace","0","result","status"));
 eq(85.0, at(actual,"trace","0","result","finalPrice"));
 }
 @Test void job_000126_5() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R11_EcommerceCheckout\nnew\tMTAw\npreparePayment\tMTA=\tMTAuMA==\tZmFsc2U=\t~\n");
 eq(null, at(actual,"trace","0","exception"));
 eq("AWAITING_PAYMENT", at(actual,"trace","0","snapshot","state"));
 eq(100, at(actual,"trace","0","snapshot","stock"));
 eq("SUCCESS", at(actual,"trace","0","result","status"));
 eq(95.0, at(actual,"trace","0","result","finalPrice"));
 }
 @Test void job_000126_6() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R11_EcommerceCheckout\nnew\tMTAw\npreparePayment\tMTA=\tMTAuMA==\tZmFsc2U=\t~\nconfirmPayment\tdHJ1ZQ==\tMTA=\n");
 eq(null, at(actual,"trace","0","exception"));
 eq("AWAITING_PAYMENT", at(actual,"trace","0","snapshot","state"));
 eq(100, at(actual,"trace","0","snapshot","stock"));
 eq("SUCCESS", at(actual,"trace","0","result","status"));
 eq(95.0, at(actual,"trace","0","result","finalPrice"));
 eq(null, at(actual,"trace","1","exception"));
 eq("COMPLETED", at(actual,"trace","1","snapshot","state"));
 eq(90, at(actual,"trace","1","snapshot","stock"));
 eq("SUCCESS", at(actual,"trace","1","result","status"));
 eq(0.0, at(actual,"trace","1","result","finalPrice"));
 }
 @Test void job_000126_7() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R11_EcommerceCheckout\nnew\tMTAw\npreparePayment\tMTA=\tMTAuMA==\tZmFsc2U=\t~\nconfirmPayment\tZmFsc2U=\tMTA=\n");
 eq(null, at(actual,"trace","0","exception"));
 eq("AWAITING_PAYMENT", at(actual,"trace","0","snapshot","state"));
 eq(100, at(actual,"trace","0","snapshot","stock"));
 eq("SUCCESS", at(actual,"trace","0","result","status"));
 eq(95.0, at(actual,"trace","0","result","finalPrice"));
 eq(null, at(actual,"trace","1","exception"));
 eq("ABANDONED", at(actual,"trace","1","snapshot","state"));
 eq(100, at(actual,"trace","1","snapshot","stock"));
 eq("PAYMENT_REJECTED", at(actual,"trace","1","result","status"));
 eq(0.0, at(actual,"trace","1","result","finalPrice"));
 }
 @Test void job_000130_0() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R04_CreditApproval\nnew\nevaluate\tNzIw\tMC4zNQ==\tNQ==\n");
 eq("APPROVED_TIER_1", at(actual,"trace","0","result","decision"));
 eq(4.5, at(actual,"trace","0","result","interestRate"));
 }
 @Test void job_000130_1() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R04_CreditApproval\nnew\nevaluate\tNjUw\tMC4zNQ==\tMg==\n");
 eq("APPROVED_TIER_2", at(actual,"trace","0","result","decision"));
 eq(6.5, at(actual,"trace","0","result","interestRate"));
 }
 @Test void job_000130_2() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R04_CreditApproval\nnew\nevaluate\tNjUw\tMC4zNg==\tMw==\n");
 eq("MANUAL_REVIEW", at(actual,"trace","0","result","decision"));
 eq(0, at(actual,"trace","0","result","interestRate"));
 }
 @Test void job_000130_3() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R04_CreditApproval\nnew\nevaluate\tNjQ5\tMC4y\tNQ==\n");
 eq("REJECTED", at(actual,"trace","0","result","decision"));
 eq(0, at(actual,"trace","0","result","interestRate"));
 }
 @Test void job_000130_4() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R04_CreditApproval\nnew\nevaluate\tNzAw\tMC40Ng==\tNQ==\n");
 eq("REJECTED", at(actual,"trace","0","result","decision"));
 eq(0, at(actual,"trace","0","result","interestRate"));
 }
 @Test void job_000141_0() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R04_CreditApproval\nnew\nevaluate\tNzIw\tMC4zNQ==\tNQ==\n");
 eq("APPROVED_TIER_1", at(actual,"trace","0","result","decision"));
 eq(4.5, at(actual,"trace","0","result","interestRate"));
 }
 @Test void job_000141_1() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R04_CreditApproval\nnew\nevaluate\tNjUw\tMC4zNQ==\tMg==\n");
 eq("APPROVED_TIER_2", at(actual,"trace","0","result","decision"));
 eq(6.5, at(actual,"trace","0","result","interestRate"));
 }
 @Test void job_000141_2() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R04_CreditApproval\nnew\nevaluate\tNjUw\tMC4zNg==\tMw==\n");
 eq("MANUAL_REVIEW", at(actual,"trace","0","result","decision"));
 eq(0, at(actual,"trace","0","result","interestRate"));
 }
 @Test void job_000141_3() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R04_CreditApproval\nnew\nevaluate\tNjQ5\tMC4y\tNQ==\n");
 eq("REJECTED", at(actual,"trace","0","result","decision"));
 eq(0, at(actual,"trace","0","result","interestRate"));
 }
 @Test void job_000141_4() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R04_CreditApproval\nnew\nevaluate\tNzAw\tMC40Ng==\tNQ==\n");
 eq("REJECTED", at(actual,"trace","0","result","decision"));
 eq(0, at(actual,"trace","0","result","interestRate"));
 }
 @Test void job_000142_0() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R02_PetAgeValidation\nnew\nvalidateBirthDate\tMjAyMC0wMS0wMQ==\tMjAyNC0wMS0wMQ==\n");
 eq(null, at(actual,"trace","0","exception"));
 }
 @Test void job_000142_1() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R02_PetAgeValidation\nnew\nvalidateBirthDate\t~\tMjAyNC0wMS0wMQ==\n");
 eq("IllegalArgumentException", at(actual,"trace","0","exception"));
 }
 @Test void job_000142_2() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R02_PetAgeValidation\nnew\nvalidateBirthDate\tMjAyNS0wMS0wMQ==\tMjAyNC0wMS0wMQ==\n");
 eq("IllegalArgumentException", at(actual,"trace","0","exception"));
 }
 @Test void job_000142_3() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R02_PetAgeValidation\nnew\nvalidateBirthDate\tMTk5MC0wMS0wMQ==\tMjAyNC0wMS0wMQ==\n");
 eq("IllegalArgumentException", at(actual,"trace","0","exception"));
 }
 @Test void job_000142_4() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R02_PetAgeValidation\nnew\nvalidateBirthDate\tMTk5NC0wMS0wMQ==\tMjAyNC0wMS0wMQ==\n");
 eq(null, at(actual,"trace","0","exception"));
 }
 @Test void job_000143_0() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R06_InsurancePremium\nnew\nassessRisk\tMzA=\tMTUw\tZmFsc2U=\tdHJ1ZQ==\n");
 eq("DECLINED", at(actual,"trace","0","result","category"));
 eq(0, at(actual,"trace","0","result","surchargePercent"));
 }
 @Test void job_000143_1() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R06_InsurancePremium\nnew\nassessRisk\tMjA=\tMjUw\tZmFsc2U=\tZmFsc2U=\n");
 eq("HIGH", at(actual,"trace","0","result","category"));
 eq(50, at(actual,"trace","0","result","surchargePercent"));
 }
 @Test void job_000143_2() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R06_InsurancePremium\nnew\nassessRisk\tMjA=\tMTAw\tZmFsc2U=\tZmFsc2U=\n");
 eq("MODERATE", at(actual,"trace","0","result","category"));
 eq(20, at(actual,"trace","0","result","surchargePercent"));
 }
 @Test void job_000143_3() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R06_InsurancePremium\nnew\nassessRisk\tMzA=\tMTAw\tdHJ1ZQ==\tZmFsc2U=\n");
 eq("MODERATE", at(actual,"trace","0","result","category"));
 eq(25, at(actual,"trace","0","result","surchargePercent"));
 }
 @Test void job_000143_4() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R06_InsurancePremium\nnew\nassessRisk\tMzA=\tMTAw\tZmFsc2U=\tZmFsc2U=\n");
 eq("STANDARD", at(actual,"trace","0","result","category"));
 eq(0, at(actual,"trace","0","result","surchargePercent"));
 }
 @Test void job_000148_0() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R05_DiscountShipping\nnew\ncalculatePricing\tR09MRA==\tNTAuMA==\t~\n");
 eq(20, at(actual,"trace","0","result","discountPercentage"));
 eq("FREE", at(actual,"trace","0","result","shippingType"));
 }
 @Test void job_000148_1() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R05_DiscountShipping\nnew\ncalculatePricing\tR09MRA==\tNDkuOTk=\t~\n");
 eq(15, at(actual,"trace","0","result","discountPercentage"));
 eq("STANDARD", at(actual,"trace","0","result","shippingType"));
 }
 @Test void job_000148_2() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R05_DiscountShipping\nnew\ncalculatePricing\tU0lMVkVS\tNzUuMA==\t~\n");
 eq(10, at(actual,"trace","0","result","discountPercentage"));
 eq("FREE", at(actual,"trace","0","result","shippingType"));
 }
 @Test void job_000148_3() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R05_DiscountShipping\nnew\ncalculatePricing\tU0lMVkVS\tNzQuOTk=\tU0FWRTU=\n");
 eq(5, at(actual,"trace","0","result","discountPercentage"));
 eq("STANDARD", at(actual,"trace","0","result","shippingType"));
 }
 @Test void job_000148_4() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R05_DiscountShipping\nnew\ncalculatePricing\tQlJPTlpF\tMTAwLjA=\t~\n");
 eq(0, at(actual,"trace","0","result","discountPercentage"));
 eq("FREE", at(actual,"trace","0","result","shippingType"));
 }
 @Test void job_000148_5() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R05_DiscountShipping\nnew\ncalculatePricing\tQlJPTlpF\tMTAuMA==\t~\n");
 eq(0, at(actual,"trace","0","result","discountPercentage"));
 eq("STANDARD", at(actual,"trace","0","result","shippingType"));
 }
 @Test void job_000149_0() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R01_Pagination\nnew\nresolvePagination\tLTE=\tMjA=\n");
 eq("IllegalArgumentException", at(actual,"trace","0","exception"));
 }
 @Test void job_000149_1() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R01_Pagination\nnew\nresolvePagination\tMA==\tMA==\n");
 eq("IllegalArgumentException", at(actual,"trace","0","exception"));
 }
 @Test void job_000149_2() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R01_Pagination\nnew\nresolvePagination\tMA==\tMTAx\n");
 eq("IllegalArgumentException", at(actual,"trace","0","exception"));
 }
 @Test void job_000149_3() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R01_Pagination\nnew\nresolvePagination\tMA==\tMjA=\n");
 eq(null, at(actual,"trace","0","exception"));
 }
 @Test void job_000152_0() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R07_OrderLifecycle\nnew\tQ1JFQVRFRA==\nhandleEvent\tUEFZ\n");
 eq("PAID", at(actual,"trace","0","snapshot","currentState"));
 eq(null, at(actual,"trace","0","exception"));
 }
 @Test void job_000152_1() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R07_OrderLifecycle\nnew\tQ1JFQVRFRA==\nhandleEvent\tQ0FOQ0VM\n");
 eq("CANCELLED", at(actual,"trace","0","snapshot","currentState"));
 eq(null, at(actual,"trace","0","exception"));
 }
 @Test void job_000152_2() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R07_OrderLifecycle\nnew\tQ1JFQVRFRA==\nhandleEvent\tUEFZ\nhandleEvent\tRlVMRklMTA==\n");
 eq("PAID", at(actual,"trace","0","snapshot","currentState"));
 eq(null, at(actual,"trace","0","exception"));
 eq("FULFILLED", at(actual,"trace","1","snapshot","currentState"));
 eq(null, at(actual,"trace","1","exception"));
 }
 @Test void job_000152_3() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R07_OrderLifecycle\nnew\tQ1JFQVRFRA==\nhandleEvent\tUEFZ\nhandleEvent\tQ0FOQ0VM\n");
 eq("PAID", at(actual,"trace","0","snapshot","currentState"));
 eq(null, at(actual,"trace","0","exception"));
 eq("REFUNDED", at(actual,"trace","1","snapshot","currentState"));
 eq(null, at(actual,"trace","1","exception"));
 }
 @Test void job_000152_4() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R07_OrderLifecycle\nnew\tQ1JFQVRFRA==\nhandleEvent\tQ0FOQ0VM\nhandleEvent\tUEFZ\n");
 eq("CANCELLED", at(actual,"trace","0","snapshot","currentState"));
 eq(null, at(actual,"trace","0","exception"));
 eq("CANCELLED", at(actual,"trace","1","snapshot","currentState"));
 eq("IllegalStateException", at(actual,"trace","1","exception"));
 }
 @Test void job_000152_5() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R07_OrderLifecycle\nnew\tQ1JFQVRFRA==\nhandleEvent\tRlVMRklMTA==\n");
 eq("CREATED", at(actual,"trace","0","snapshot","currentState"));
 eq("IllegalStateException", at(actual,"trace","0","exception"));
 }
 @Test void job_000167_0() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R06_InsurancePremium\nnew\nassessRisk\tMzA=\tMTUw\tZmFsc2U=\tdHJ1ZQ==\n");
 eq("DECLINED", at(actual,"trace","0","result","category"));
 eq(0, at(actual,"trace","0","result","surchargePercent"));
 }
 @Test void job_000167_1() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R06_InsurancePremium\nnew\nassessRisk\tMjA=\tMjAw\tZmFsc2U=\tZmFsc2U=\n");
 eq("HIGH", at(actual,"trace","0","result","category"));
 eq(50, at(actual,"trace","0","result","surchargePercent"));
 }
 @Test void job_000167_2() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R06_InsurancePremium\nnew\nassessRisk\tMjQ=\tMTk5\tZmFsc2U=\tZmFsc2U=\n");
 eq("MODERATE", at(actual,"trace","0","result","category"));
 eq(20, at(actual,"trace","0","result","surchargePercent"));
 }
 @Test void job_000167_3() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R06_InsurancePremium\nnew\nassessRisk\tMjU=\tMTUw\tdHJ1ZQ==\tZmFsc2U=\n");
 eq("MODERATE", at(actual,"trace","0","result","category"));
 eq(25, at(actual,"trace","0","result","surchargePercent"));
 }
 @Test void job_000167_4() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R06_InsurancePremium\nnew\nassessRisk\tMjU=\tMTUw\tZmFsc2U=\tZmFsc2U=\n");
 eq("STANDARD", at(actual,"trace","0","result","category"));
 eq(0, at(actual,"trace","0","result","surchargePercent"));
 }
 @Test void job_000171_0() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R06_InsurancePremium\nnew\nassessRisk\tMzA=\tMTUw\tZmFsc2U=\tdHJ1ZQ==\n");
 eq("DECLINED", at(actual,"trace","0","result","category"));
 eq(0, at(actual,"trace","0","result","surchargePercent"));
 }
 @Test void job_000171_1() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R06_InsurancePremium\nnew\nassessRisk\tMjA=\tMjUw\tZmFsc2U=\tZmFsc2U=\n");
 eq("HIGH", at(actual,"trace","0","result","category"));
 eq(50, at(actual,"trace","0","result","surchargePercent"));
 }
 @Test void job_000171_2() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R06_InsurancePremium\nnew\nassessRisk\tMjA=\tMTAw\tZmFsc2U=\tZmFsc2U=\n");
 eq("MODERATE", at(actual,"trace","0","result","category"));
 eq(20, at(actual,"trace","0","result","surchargePercent"));
 }
 @Test void job_000171_3() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R06_InsurancePremium\nnew\nassessRisk\tMzA=\tMTUw\tdHJ1ZQ==\tZmFsc2U=\n");
 eq("MODERATE", at(actual,"trace","0","result","category"));
 eq(25, at(actual,"trace","0","result","surchargePercent"));
 }
 @Test void job_000171_4() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R06_InsurancePremium\nnew\nassessRisk\tMzA=\tMTUw\tZmFsc2U=\tZmFsc2U=\n");
 eq("STANDARD", at(actual,"trace","0","result","category"));
 eq(0, at(actual,"trace","0","result","surchargePercent"));
 }
 @Test void job_000179_0() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R01_Pagination\nnew\nresolvePagination\tLTE=\tMjA=\n");
 eq("IllegalArgumentException", at(actual,"trace","0","exception"));
 }
 @Test void job_000179_1() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R01_Pagination\nnew\nresolvePagination\tMA==\tMA==\n");
 eq("IllegalArgumentException", at(actual,"trace","0","exception"));
 }
 @Test void job_000179_2() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R01_Pagination\nnew\nresolvePagination\tMA==\tMTAx\n");
 eq("IllegalArgumentException", at(actual,"trace","0","exception"));
 }
 @Test void job_000179_3() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R01_Pagination\nnew\nresolvePagination\tMA==\tMQ==\n");
 eq(null, at(actual,"trace","0","exception"));
 }
 @Test void job_000179_4() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R01_Pagination\nnew\nresolvePagination\tNQ==\tMjA=\n");
 eq(null, at(actual,"trace","0","exception"));
 }
 @Test void job_000187_0() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R04_CreditApproval\nnew\nevaluate\tNzIw\tMC4zNQ==\tNQ==\n");
 eq("APPROVED_TIER_1", at(actual,"trace","0","result","decision"));
 eq(4.5, at(actual,"trace","0","result","interestRate"));
 }
 @Test void job_000187_1() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R04_CreditApproval\nnew\nevaluate\tNjUw\tMC4zNQ==\tMg==\n");
 eq("APPROVED_TIER_2", at(actual,"trace","0","result","decision"));
 eq(6.5, at(actual,"trace","0","result","interestRate"));
 }
 @Test void job_000187_2() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R04_CreditApproval\nnew\nevaluate\tNjUw\tMC4zNg==\tMw==\n");
 eq("MANUAL_REVIEW", at(actual,"trace","0","result","decision"));
 eq(0, at(actual,"trace","0","result","interestRate"));
 }
 @Test void job_000187_3() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R04_CreditApproval\nnew\nevaluate\tNjQ5\tMC4y\tNQ==\n");
 eq("REJECTED", at(actual,"trace","0","result","decision"));
 eq(0, at(actual,"trace","0","result","interestRate"));
 }
 @Test void job_000187_4() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R04_CreditApproval\nnew\nevaluate\tNzAw\tMC40Ng==\tNQ==\n");
 eq("REJECTED", at(actual,"trace","0","result","decision"));
 eq(0, at(actual,"trace","0","result","interestRate"));
 }
 @Test void job_000188_0() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R08_AccountLockout\nnew\nhandleEvent\tTE9HSU5fU1VDQ0VTUw==\n");
 eq("ACTIVE", at(actual,"trace","0","snapshot","currentState"));
 eq(0, at(actual,"trace","0","snapshot","consecutiveFailedAttempts"));
 eq(null, at(actual,"trace","0","exception"));
 }
 @Test void job_000188_1() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R08_AccountLockout\nnew\nhandleEvent\tTE9HSU5fRkFJTFVSRQ==\nhandleEvent\tTE9HSU5fRkFJTFVSRQ==\nhandleEvent\tTE9HSU5fRkFJTFVSRQ==\n");
 eq("ACTIVE", at(actual,"trace","0","snapshot","currentState"));
 eq(1, at(actual,"trace","0","snapshot","consecutiveFailedAttempts"));
 eq(null, at(actual,"trace","0","exception"));
 eq("ACTIVE", at(actual,"trace","1","snapshot","currentState"));
 eq(2, at(actual,"trace","1","snapshot","consecutiveFailedAttempts"));
 eq(null, at(actual,"trace","1","exception"));
 eq("LOCKED_FAILED_LOGINS", at(actual,"trace","2","snapshot","currentState"));
 eq(3, at(actual,"trace","2","snapshot","consecutiveFailedAttempts"));
 eq(null, at(actual,"trace","2","exception"));
 }
 @Test void job_000188_2() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R08_AccountLockout\nnew\nhandleEvent\tUkVRVUlSRV9SRVNFVA==\n");
 eq("PASSWORD_RESET_REQUIRED", at(actual,"trace","0","snapshot","currentState"));
 eq(0, at(actual,"trace","0","snapshot","consecutiveFailedAttempts"));
 eq(null, at(actual,"trace","0","exception"));
 }
 @Test void job_000188_3() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R08_AccountLockout\nnew\nhandleEvent\tQURNSU5fU1VTUEVORA==\n");
 eq("SUSPENDED", at(actual,"trace","0","snapshot","currentState"));
 eq(0, at(actual,"trace","0","snapshot","consecutiveFailedAttempts"));
 eq(null, at(actual,"trace","0","exception"));
 }
 @Test void job_000188_4() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R08_AccountLockout\nnew\nhandleEvent\tTE9HSU5fRkFJTFVSRQ==\nhandleEvent\tTE9HSU5fRkFJTFVSRQ==\nhandleEvent\tTE9HSU5fRkFJTFVSRQ==\nhandleEvent\tQURNSU5fVU5MT0NL\n");
 eq("ACTIVE", at(actual,"trace","0","snapshot","currentState"));
 eq(1, at(actual,"trace","0","snapshot","consecutiveFailedAttempts"));
 eq(null, at(actual,"trace","0","exception"));
 eq("ACTIVE", at(actual,"trace","1","snapshot","currentState"));
 eq(2, at(actual,"trace","1","snapshot","consecutiveFailedAttempts"));
 eq(null, at(actual,"trace","1","exception"));
 eq("LOCKED_FAILED_LOGINS", at(actual,"trace","2","snapshot","currentState"));
 eq(3, at(actual,"trace","2","snapshot","consecutiveFailedAttempts"));
 eq(null, at(actual,"trace","2","exception"));
 eq("ACTIVE", at(actual,"trace","3","snapshot","currentState"));
 eq(0, at(actual,"trace","3","snapshot","consecutiveFailedAttempts"));
 eq(null, at(actual,"trace","3","exception"));
 }
 @Test void job_000188_5() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R08_AccountLockout\nnew\nhandleEvent\tUkVRVUlSRV9SRVNFVA==\nhandleEvent\tUkVTRVRfU1VDQ0VTUw==\n");
 eq("PASSWORD_RESET_REQUIRED", at(actual,"trace","0","snapshot","currentState"));
 eq(0, at(actual,"trace","0","snapshot","consecutiveFailedAttempts"));
 eq(null, at(actual,"trace","0","exception"));
 eq("ACTIVE", at(actual,"trace","1","snapshot","currentState"));
 eq(0, at(actual,"trace","1","snapshot","consecutiveFailedAttempts"));
 eq(null, at(actual,"trace","1","exception"));
 }
 @Test void job_000193_0() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R02_PetAgeValidation\nnew\nvalidateBirthDate\tMjAyMC0wMS0wMQ==\tMjAyNC0wMS0wMQ==\n");
 eq(null, at(actual,"trace","0","exception"));
 }
 @Test void job_000193_1() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R02_PetAgeValidation\nnew\nvalidateBirthDate\t~\tMjAyNC0wMS0wMQ==\n");
 eq("IllegalArgumentException", at(actual,"trace","0","exception"));
 }
 @Test void job_000193_2() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R02_PetAgeValidation\nnew\nvalidateBirthDate\tMjAyNS0wMS0wMQ==\tMjAyNC0wMS0wMQ==\n");
 eq("IllegalArgumentException", at(actual,"trace","0","exception"));
 }
 @Test void job_000193_3() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R02_PetAgeValidation\nnew\nvalidateBirthDate\tMTk5MC0wMS0wMQ==\tMjAyNC0wMS0wMQ==\n");
 eq("IllegalArgumentException", at(actual,"trace","0","exception"));
 }
 @Test void job_000197_0() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R05_DiscountShipping\nnew\ncalculatePricing\tR09MRA==\tNTA=\t~\n");
 eq(20, at(actual,"trace","0","result","discountPercentage"));
 eq("FREE", at(actual,"trace","0","result","shippingType"));
 }
 @Test void job_000197_1() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R05_DiscountShipping\nnew\ncalculatePricing\tR09MRA==\tNDkuOTk=\t~\n");
 eq(15, at(actual,"trace","0","result","discountPercentage"));
 eq("STANDARD", at(actual,"trace","0","result","shippingType"));
 }
 @Test void job_000197_2() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R05_DiscountShipping\nnew\ncalculatePricing\tU0lMVkVS\tNzU=\t~\n");
 eq(10, at(actual,"trace","0","result","discountPercentage"));
 eq("FREE", at(actual,"trace","0","result","shippingType"));
 }
 @Test void job_000197_3() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R05_DiscountShipping\nnew\ncalculatePricing\tU0lMVkVS\tNzQuOTk=\tU0FWRTU=\n");
 eq(5, at(actual,"trace","0","result","discountPercentage"));
 eq("STANDARD", at(actual,"trace","0","result","shippingType"));
 }
 @Test void job_000197_4() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R05_DiscountShipping\nnew\ncalculatePricing\tQlJPTlpF\tMTAw\t~\n");
 eq(0, at(actual,"trace","0","result","discountPercentage"));
 eq("FREE", at(actual,"trace","0","result","shippingType"));
 }
 @Test void job_000197_5() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R05_DiscountShipping\nnew\ncalculatePricing\tQlJPTlpF\tNTA=\t~\n");
 eq(0, at(actual,"trace","0","result","discountPercentage"));
 eq("STANDARD", at(actual,"trace","0","result","shippingType"));
 }
 @Test void job_000203_0() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R03_PhoneValidation\nnew\nvalidatePhoneNumber\tMTIzNDU2Nzg5MA==\n");
 eq(null, at(actual,"trace","0","exception"));
 }
 @Test void job_000203_1() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R03_PhoneValidation\nnew\nvalidatePhoneNumber\tMTIzNDU2Nzg5MDE=\n");
 eq(null, at(actual,"trace","0","exception"));
 }
 @Test void job_000203_2() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R03_PhoneValidation\nnew\nvalidatePhoneNumber\tMTIzNDU2Nzg5\n");
 eq("IllegalArgumentException", at(actual,"trace","0","exception"));
 }
 @Test void job_000203_3() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R03_PhoneValidation\nnew\nvalidatePhoneNumber\tMTIzNDU2Nzg5MDEy\n");
 eq("IllegalArgumentException", at(actual,"trace","0","exception"));
 }
 @Test void job_000203_4() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R03_PhoneValidation\nnew\nvalidatePhoneNumber\tMTIzNDU2Nzg5YQ==\n");
 eq("IllegalArgumentException", at(actual,"trace","0","exception"));
 }
 @Test void job_000203_5() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R03_PhoneValidation\nnew\nvalidatePhoneNumber\t\n");
 eq("IllegalArgumentException", at(actual,"trace","0","exception"));
 }
 @Test void job_000208_0() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R08_AccountLockout\nnew\nhandleEvent\tTE9HSU5fRkFJTFVSRQ==\nhandleEvent\tTE9HSU5fU1VDQ0VTUw==\n");
 eq("ACTIVE", at(actual,"trace","0","snapshot","currentState"));
 eq(1, at(actual,"trace","0","snapshot","consecutiveFailedAttempts"));
 eq(null, at(actual,"trace","0","exception"));
 eq("ACTIVE", at(actual,"trace","1","snapshot","currentState"));
 eq(0, at(actual,"trace","1","snapshot","consecutiveFailedAttempts"));
 eq(null, at(actual,"trace","1","exception"));
 }
 @Test void job_000208_1() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R08_AccountLockout\nnew\nhandleEvent\tTE9HSU5fRkFJTFVSRQ==\nhandleEvent\tTE9HSU5fRkFJTFVSRQ==\nhandleEvent\tTE9HSU5fRkFJTFVSRQ==\n");
 eq("ACTIVE", at(actual,"trace","0","snapshot","currentState"));
 eq(1, at(actual,"trace","0","snapshot","consecutiveFailedAttempts"));
 eq(null, at(actual,"trace","0","exception"));
 eq("ACTIVE", at(actual,"trace","1","snapshot","currentState"));
 eq(2, at(actual,"trace","1","snapshot","consecutiveFailedAttempts"));
 eq(null, at(actual,"trace","1","exception"));
 eq("LOCKED_FAILED_LOGINS", at(actual,"trace","2","snapshot","currentState"));
 eq(3, at(actual,"trace","2","snapshot","consecutiveFailedAttempts"));
 eq(null, at(actual,"trace","2","exception"));
 }
 @Test void job_000208_2() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R08_AccountLockout\nnew\nhandleEvent\tUkVRVUlSRV9SRVNFVA==\n");
 eq("PASSWORD_RESET_REQUIRED", at(actual,"trace","0","snapshot","currentState"));
 eq(0, at(actual,"trace","0","snapshot","consecutiveFailedAttempts"));
 eq(null, at(actual,"trace","0","exception"));
 }
 @Test void job_000208_3() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R08_AccountLockout\nnew\nhandleEvent\tQURNSU5fU1VTUEVORA==\n");
 eq("SUSPENDED", at(actual,"trace","0","snapshot","currentState"));
 eq(0, at(actual,"trace","0","snapshot","consecutiveFailedAttempts"));
 eq(null, at(actual,"trace","0","exception"));
 }
 @Test void job_000208_4() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R08_AccountLockout\nnew\nhandleEvent\tTE9HSU5fRkFJTFVSRQ==\nhandleEvent\tTE9HSU5fRkFJTFVSRQ==\nhandleEvent\tTE9HSU5fRkFJTFVSRQ==\nhandleEvent\tTE9HSU5fRkFJTFVSRQ==\nhandleEvent\tQURNSU5fVU5MT0NL\n");
 eq("ACTIVE", at(actual,"trace","0","snapshot","currentState"));
 eq(1, at(actual,"trace","0","snapshot","consecutiveFailedAttempts"));
 eq(null, at(actual,"trace","0","exception"));
 eq("ACTIVE", at(actual,"trace","1","snapshot","currentState"));
 eq(2, at(actual,"trace","1","snapshot","consecutiveFailedAttempts"));
 eq(null, at(actual,"trace","1","exception"));
 eq("LOCKED_FAILED_LOGINS", at(actual,"trace","2","snapshot","currentState"));
 eq(3, at(actual,"trace","2","snapshot","consecutiveFailedAttempts"));
 eq(null, at(actual,"trace","2","exception"));
 eq("LOCKED_FAILED_LOGINS", at(actual,"trace","3","snapshot","currentState"));
 eq(3, at(actual,"trace","3","snapshot","consecutiveFailedAttempts"));
 eq("IllegalStateException", at(actual,"trace","3","exception"));
 eq("ACTIVE", at(actual,"trace","4","snapshot","currentState"));
 eq(0, at(actual,"trace","4","snapshot","consecutiveFailedAttempts"));
 eq(null, at(actual,"trace","4","exception"));
 }
 @Test void job_000208_5() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R08_AccountLockout\nnew\nhandleEvent\tUkVRVUlSRV9SRVNFVA==\nhandleEvent\tUkVTRVRfU1VDQ0VTUw==\n");
 eq("PASSWORD_RESET_REQUIRED", at(actual,"trace","0","snapshot","currentState"));
 eq(0, at(actual,"trace","0","snapshot","consecutiveFailedAttempts"));
 eq(null, at(actual,"trace","0","exception"));
 eq("ACTIVE", at(actual,"trace","1","snapshot","currentState"));
 eq(0, at(actual,"trace","1","snapshot","consecutiveFailedAttempts"));
 eq(null, at(actual,"trace","1","exception"));
 }
 @Test void job_000209_0() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R11_EcommerceCheckout\nnew\tMTA=\npreparePayment\tMQ==\tNTA=\tZmFsc2U=\t~\n");
 eq(null, at(actual,"trace","0","exception"));
 eq("AWAITING_PAYMENT", at(actual,"trace","0","snapshot","state"));
 eq(10, at(actual,"trace","0","snapshot","stock"));
 eq("SUCCESS", at(actual,"trace","0","result","status"));
 eq(50, at(actual,"trace","0","result","finalPrice"));
 }
 @Test void job_000209_1() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R11_EcommerceCheckout\nnew\tNQ==\npreparePayment\tMjA=\tMTA=\tZmFsc2U=\t~\n");
 eq(null, at(actual,"trace","0","exception"));
 eq("CART", at(actual,"trace","0","snapshot","state"));
 eq(5, at(actual,"trace","0","snapshot","stock"));
 eq("OUT_OF_STOCK", at(actual,"trace","0","result","status"));
 eq(0, at(actual,"trace","0","result","finalPrice"));
 }
 @Test void job_000209_2() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R11_EcommerceCheckout\nnew\tMjA=\npreparePayment\tMTA=\tMTA=\tdHJ1ZQ==\tRElTQ09VTlQxMA==\n");
 eq(null, at(actual,"trace","0","exception"));
 eq("AWAITING_PAYMENT", at(actual,"trace","0","snapshot","state"));
 eq(20, at(actual,"trace","0","snapshot","stock"));
 eq("SUCCESS", at(actual,"trace","0","result","status"));
 eq(70, at(actual,"trace","0","result","finalPrice"));
 }
 @Test void job_000209_3() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R11_EcommerceCheckout\nnew\tMTA=\npreparePayment\tNQ==\tMTA=\tZmFsc2U=\t~\nconfirmPayment\tdHJ1ZQ==\tNQ==\n");
 eq(null, at(actual,"trace","0","exception"));
 eq("AWAITING_PAYMENT", at(actual,"trace","0","snapshot","state"));
 eq(10, at(actual,"trace","0","snapshot","stock"));
 eq("SUCCESS", at(actual,"trace","0","result","status"));
 eq(50, at(actual,"trace","0","result","finalPrice"));
 eq(null, at(actual,"trace","1","exception"));
 eq("COMPLETED", at(actual,"trace","1","snapshot","state"));
 eq(5, at(actual,"trace","1","snapshot","stock"));
 eq("SUCCESS", at(actual,"trace","1","result","status"));
 eq(0, at(actual,"trace","1","result","finalPrice"));
 }
 @Test void job_000209_4() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R11_EcommerceCheckout\nnew\tMTA=\npreparePayment\tMg==\tMTA=\tZmFsc2U=\t~\nconfirmPayment\tZmFsc2U=\tMg==\n");
 eq(null, at(actual,"trace","0","exception"));
 eq("AWAITING_PAYMENT", at(actual,"trace","0","snapshot","state"));
 eq(10, at(actual,"trace","0","snapshot","stock"));
 eq("SUCCESS", at(actual,"trace","0","result","status"));
 eq(20, at(actual,"trace","0","result","finalPrice"));
 eq(null, at(actual,"trace","1","exception"));
 eq("ABANDONED", at(actual,"trace","1","snapshot","state"));
 eq(10, at(actual,"trace","1","snapshot","stock"));
 eq("PAYMENT_REJECTED", at(actual,"trace","1","result","status"));
 eq(0, at(actual,"trace","1","result","finalPrice"));
 }
 @Test void job_000215_0() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R01_Pagination\nnew\nresolvePagination\tLTE=\tMjA=\n");
 eq("IllegalArgumentException", at(actual,"trace","0","exception"));
 }
 @Test void job_000215_1() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R01_Pagination\nnew\nresolvePagination\tMA==\tMjA=\n");
 eq(null, at(actual,"trace","0","exception"));
 }
 @Test void job_000215_2() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R01_Pagination\nnew\nresolvePagination\tMA==\tMA==\n");
 eq("IllegalArgumentException", at(actual,"trace","0","exception"));
 }
 @Test void job_000215_3() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R01_Pagination\nnew\nresolvePagination\tMA==\tMQ==\n");
 eq(null, at(actual,"trace","0","exception"));
 }
 @Test void job_000215_4() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R01_Pagination\nnew\nresolvePagination\tMA==\tMTAw\n");
 eq(null, at(actual,"trace","0","exception"));
 }
 @Test void job_000215_5() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R01_Pagination\nnew\nresolvePagination\tMA==\tMTAx\n");
 eq("IllegalArgumentException", at(actual,"trace","0","exception"));
 }
 @Test void job_000222_0() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R08_AccountLockout\nnew\nhandleEvent\tTE9HSU5fU1VDQ0VTUw==\n");
 eq("ACTIVE", at(actual,"trace","0","snapshot","currentState"));
 eq(0, at(actual,"trace","0","snapshot","consecutiveFailedAttempts"));
 eq(null, at(actual,"trace","0","exception"));
 }
 @Test void job_000222_1() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R08_AccountLockout\nnew\nhandleEvent\tTE9HSU5fRkFJTFVSRQ==\nhandleEvent\tTE9HSU5fRkFJTFVSRQ==\nhandleEvent\tTE9HSU5fRkFJTFVSRQ==\n");
 eq("ACTIVE", at(actual,"trace","0","snapshot","currentState"));
 eq(1, at(actual,"trace","0","snapshot","consecutiveFailedAttempts"));
 eq(null, at(actual,"trace","0","exception"));
 eq("ACTIVE", at(actual,"trace","1","snapshot","currentState"));
 eq(2, at(actual,"trace","1","snapshot","consecutiveFailedAttempts"));
 eq(null, at(actual,"trace","1","exception"));
 eq("LOCKED_FAILED_LOGINS", at(actual,"trace","2","snapshot","currentState"));
 eq(3, at(actual,"trace","2","snapshot","consecutiveFailedAttempts"));
 eq(null, at(actual,"trace","2","exception"));
 }
 @Test void job_000222_2() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R08_AccountLockout\nnew\nhandleEvent\tTE9HSU5fRkFJTFVSRQ==\nhandleEvent\tTE9HSU5fRkFJTFVSRQ==\nhandleEvent\tTE9HSU5fRkFJTFVSRQ==\nhandleEvent\tQURNSU5fVU5MT0NL\n");
 eq("ACTIVE", at(actual,"trace","0","snapshot","currentState"));
 eq(1, at(actual,"trace","0","snapshot","consecutiveFailedAttempts"));
 eq(null, at(actual,"trace","0","exception"));
 eq("ACTIVE", at(actual,"trace","1","snapshot","currentState"));
 eq(2, at(actual,"trace","1","snapshot","consecutiveFailedAttempts"));
 eq(null, at(actual,"trace","1","exception"));
 eq("LOCKED_FAILED_LOGINS", at(actual,"trace","2","snapshot","currentState"));
 eq(3, at(actual,"trace","2","snapshot","consecutiveFailedAttempts"));
 eq(null, at(actual,"trace","2","exception"));
 eq("ACTIVE", at(actual,"trace","3","snapshot","currentState"));
 eq(0, at(actual,"trace","3","snapshot","consecutiveFailedAttempts"));
 eq(null, at(actual,"trace","3","exception"));
 }
 @Test void job_000222_3() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R08_AccountLockout\nnew\nhandleEvent\tQURNSU5fU1VTUEVORA==\n");
 eq("SUSPENDED", at(actual,"trace","0","snapshot","currentState"));
 eq(0, at(actual,"trace","0","snapshot","consecutiveFailedAttempts"));
 eq(null, at(actual,"trace","0","exception"));
 }
 @Test void job_000222_4() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R08_AccountLockout\nnew\nhandleEvent\tUkVRVUlSRV9SRVNFVA==\nhandleEvent\tUkVTRVRfU1VDQ0VTUw==\n");
 eq("PASSWORD_RESET_REQUIRED", at(actual,"trace","0","snapshot","currentState"));
 eq(0, at(actual,"trace","0","snapshot","consecutiveFailedAttempts"));
 eq(null, at(actual,"trace","0","exception"));
 eq("ACTIVE", at(actual,"trace","1","snapshot","currentState"));
 eq(0, at(actual,"trace","1","snapshot","consecutiveFailedAttempts"));
 eq(null, at(actual,"trace","1","exception"));
 }
 @Test void job_000233_0() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R03_PhoneValidation\nnew\nvalidatePhoneNumber\tMTIzNDU2Nzg5\n");
 eq("IllegalArgumentException", at(actual,"trace","0","exception"));
 }
 @Test void job_000233_1() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R03_PhoneValidation\nnew\nvalidatePhoneNumber\tMTIzNDU2Nzg5MA==\n");
 eq(null, at(actual,"trace","0","exception"));
 }
 @Test void job_000233_2() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R03_PhoneValidation\nnew\nvalidatePhoneNumber\tMTIzNDU2Nzg5MDE=\n");
 eq(null, at(actual,"trace","0","exception"));
 }
 @Test void job_000233_3() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R03_PhoneValidation\nnew\nvalidatePhoneNumber\tMTIzNDU2Nzg5MDEy\n");
 eq("IllegalArgumentException", at(actual,"trace","0","exception"));
 }
 @Test void job_000233_4() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R03_PhoneValidation\nnew\nvalidatePhoneNumber\tMTIzNDVhYmM5MA==\n");
 eq("IllegalArgumentException", at(actual,"trace","0","exception"));
 }
 @Test void job_000233_5() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R03_PhoneValidation\nnew\nvalidatePhoneNumber\t~\n");
 eq("IllegalArgumentException", at(actual,"trace","0","exception"));
 }
 @Test void job_000239_0() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R07_OrderLifecycle\nnew\tQ1JFQVRFRA==\nhandleEvent\tUEFZ\n");
 eq("PAID", at(actual,"trace","0","snapshot","currentState"));
 eq(null, at(actual,"trace","0","exception"));
 }
 @Test void job_000239_1() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R07_OrderLifecycle\nnew\tQ1JFQVRFRA==\nhandleEvent\tQ0FOQ0VM\n");
 eq("CANCELLED", at(actual,"trace","0","snapshot","currentState"));
 eq(null, at(actual,"trace","0","exception"));
 }
 @Test void job_000239_2() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R07_OrderLifecycle\nnew\tQ1JFQVRFRA==\nhandleEvent\tUEFZ\nhandleEvent\tRlVMRklMTA==\n");
 eq("PAID", at(actual,"trace","0","snapshot","currentState"));
 eq(null, at(actual,"trace","0","exception"));
 eq("FULFILLED", at(actual,"trace","1","snapshot","currentState"));
 eq(null, at(actual,"trace","1","exception"));
 }
 @Test void job_000239_3() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R07_OrderLifecycle\nnew\tQ1JFQVRFRA==\nhandleEvent\tUEFZ\nhandleEvent\tQ0FOQ0VM\n");
 eq("PAID", at(actual,"trace","0","snapshot","currentState"));
 eq(null, at(actual,"trace","0","exception"));
 eq("REFUNDED", at(actual,"trace","1","snapshot","currentState"));
 eq(null, at(actual,"trace","1","exception"));
 }
 @Test void job_000239_4() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R07_OrderLifecycle\nnew\tQ1JFQVRFRA==\nhandleEvent\tRlVMRklMTA==\n");
 eq("CREATED", at(actual,"trace","0","snapshot","currentState"));
 eq("IllegalStateException", at(actual,"trace","0","exception"));
 }
 @Test void job_000240_0() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R11_EcommerceCheckout\nnew\tMTA=\npreparePayment\tMQ==\tMTAuMA==\tZmFsc2U=\t~\n");
 eq(null, at(actual,"trace","0","exception"));
 eq("AWAITING_PAYMENT", at(actual,"trace","0","snapshot","state"));
 eq(10, at(actual,"trace","0","snapshot","stock"));
 eq("SUCCESS", at(actual,"trace","0","result","status"));
 eq(10.0, at(actual,"trace","0","result","finalPrice"));
 }
 @Test void job_000240_1() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R11_EcommerceCheckout\nnew\tNQ==\npreparePayment\tMjA=\tMTAuMA==\tZmFsc2U=\t~\n");
 eq(null, at(actual,"trace","0","exception"));
 eq("CART", at(actual,"trace","0","snapshot","state"));
 eq(5, at(actual,"trace","0","snapshot","stock"));
 eq("OUT_OF_STOCK", at(actual,"trace","0","result","status"));
 eq(0.0, at(actual,"trace","0","result","finalPrice"));
 }
 @Test void job_000240_2() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R11_EcommerceCheckout\nnew\tMjA=\npreparePayment\tMTA=\tMTAuMA==\tdHJ1ZQ==\tRElTQ09VTlQxMA==\n");
 eq(null, at(actual,"trace","0","exception"));
 eq("AWAITING_PAYMENT", at(actual,"trace","0","snapshot","state"));
 eq(20, at(actual,"trace","0","snapshot","stock"));
 eq("SUCCESS", at(actual,"trace","0","result","status"));
 eq(70.0, at(actual,"trace","0","result","finalPrice"));
 }
 @Test void job_000240_3() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R11_EcommerceCheckout\nnew\tMTA=\npreparePayment\tNQ==\tMTAuMA==\tZmFsc2U=\t~\nconfirmPayment\tdHJ1ZQ==\tNQ==\n");
 eq(null, at(actual,"trace","0","exception"));
 eq("AWAITING_PAYMENT", at(actual,"trace","0","snapshot","state"));
 eq(10, at(actual,"trace","0","snapshot","stock"));
 eq("SUCCESS", at(actual,"trace","0","result","status"));
 eq(50.0, at(actual,"trace","0","result","finalPrice"));
 eq(null, at(actual,"trace","1","exception"));
 eq("COMPLETED", at(actual,"trace","1","snapshot","state"));
 eq(5, at(actual,"trace","1","snapshot","stock"));
 eq("SUCCESS", at(actual,"trace","1","result","status"));
 eq(0.0, at(actual,"trace","1","result","finalPrice"));
 }
 @Test void job_000240_4() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R11_EcommerceCheckout\nnew\tMTA=\npreparePayment\tNQ==\tMTAuMA==\tZmFsc2U=\t~\nconfirmPayment\tZmFsc2U=\tNQ==\n");
 eq(null, at(actual,"trace","0","exception"));
 eq("AWAITING_PAYMENT", at(actual,"trace","0","snapshot","state"));
 eq(10, at(actual,"trace","0","snapshot","stock"));
 eq("SUCCESS", at(actual,"trace","0","result","status"));
 eq(50.0, at(actual,"trace","0","result","finalPrice"));
 eq(null, at(actual,"trace","1","exception"));
 eq("ABANDONED", at(actual,"trace","1","snapshot","state"));
 eq(10, at(actual,"trace","1","snapshot","stock"));
 eq("PAYMENT_REJECTED", at(actual,"trace","1","result","status"));
 eq(0.0, at(actual,"trace","1","result","finalPrice"));
 }
}
