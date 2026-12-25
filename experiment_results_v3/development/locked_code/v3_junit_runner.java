import org.junit.runner.JUnitCore;
import org.junit.runner.Result;
import org.junit.runner.notification.Failure;

class V3JUnitRunner {
    private static String quote(String s) {
        if (s == null) return "null";
        StringBuilder b = new StringBuilder("\"");
        for (int i = 0; i < s.length(); ++i) {
            char c = s.charAt(i);
            if (c == '"' || c == '\\') b.append('\\').append(c);
            else if (c == '\n') b.append("\\n");
            else if (c == '\r') b.append("\\r");
            else if (c == '\t') b.append("\\t");
            else if (c < 32) b.append(String.format("\\u%04x", (int)c));
            else b.append(c);
        }
        return b.append('"').toString();
    }
    public static void main(String[] args) throws Exception {
        Result r = new JUnitCore().run(Class.forName(args[0]));
        StringBuilder b = new StringBuilder("V3_RESULT={\"run_count\":")
            .append(r.getRunCount()).append(",\"failure_count\":")
            .append(r.getFailureCount()).append(",\"ignore_count\":")
            .append(r.getIgnoreCount()).append(",\"failures\":[");
        boolean first = true;
        for (Failure f : r.getFailures()) {
            if (!first) b.append(',');
            first = false;
            b.append("{\"test\":").append(quote(f.getTestHeader()))
             .append(",\"exception\":").append(quote(f.getException().getClass().getName()))
             .append(",\"message\":").append(quote(f.getMessage()))
             .append(",\"trace\":").append(quote(f.getTrace())).append('}');
        }
        System.out.println(b.append("]}").toString());
    }
}
