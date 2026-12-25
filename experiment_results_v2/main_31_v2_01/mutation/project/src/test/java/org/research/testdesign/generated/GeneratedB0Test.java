package org.research.testdesign.generated;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import org.research.testdesign.bridge.StructuredTestBridge;
import java.util.*;
public class GeneratedB0Test {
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
 @Test void job_000004_0() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R05_DiscountShipping\nnew\ncalculatePricing\tR09MRA==\tNTAuMA==\t~\n");
 eq(20, at(actual,"trace","0","result","discountPercentage"));
 eq("FREE", at(actual,"trace","0","result","shippingType"));
 }
 @Test void job_000004_1() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R05_DiscountShipping\nnew\ncalculatePricing\tR09MRA==\tNDkuOTk=\t~\n");
 eq(15, at(actual,"trace","0","result","discountPercentage"));
 eq("STANDARD", at(actual,"trace","0","result","shippingType"));
 }
 @Test void job_000004_2() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R05_DiscountShipping\nnew\ncalculatePricing\tU0lMVkVS\tNzUuMA==\t~\n");
 eq(10, at(actual,"trace","0","result","discountPercentage"));
 eq("FREE", at(actual,"trace","0","result","shippingType"));
 }
 @Test void job_000004_3() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R05_DiscountShipping\nnew\ncalculatePricing\tU0lMVkVS\tMTAuMA==\tU0FWRTU=\n");
 eq(5, at(actual,"trace","0","result","discountPercentage"));
 eq("STANDARD", at(actual,"trace","0","result","shippingType"));
 }
 @Test void job_000004_4() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R05_DiscountShipping\nnew\ncalculatePricing\tQlJPTlpF\tMTAwLjA=\t~\n");
 eq(0, at(actual,"trace","0","result","discountPercentage"));
 eq("FREE", at(actual,"trace","0","result","shippingType"));
 }
 @Test void job_000004_5() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R05_DiscountShipping\nnew\ncalculatePricing\tQlJPTlpF\tNTAuMA==\t~\n");
 eq(0, at(actual,"trace","0","result","discountPercentage"));
 eq("STANDARD", at(actual,"trace","0","result","shippingType"));
 }
 @Test void job_000010_0() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R07_OrderLifecycle\nnew\tQ1JFQVRFRA==\nhandleEvent\tUEFZ\nhandleEvent\tRlVMRklMTA==\n");
 eq("PAID", at(actual,"trace","0","snapshot","currentState"));
 eq(null, at(actual,"trace","0","exception"));
 eq("FULFILLED", at(actual,"trace","1","snapshot","currentState"));
 eq(null, at(actual,"trace","1","exception"));
 }
 @Test void job_000010_1() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R07_OrderLifecycle\nnew\tQ1JFQVRFRA==\nhandleEvent\tUEFZ\nhandleEvent\tQ0FOQ0VM\n");
 eq("PAID", at(actual,"trace","0","snapshot","currentState"));
 eq(null, at(actual,"trace","0","exception"));
 eq("REFUNDED", at(actual,"trace","1","snapshot","currentState"));
 eq(null, at(actual,"trace","1","exception"));
 }
 @Test void job_000010_2() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R07_OrderLifecycle\nnew\tQ1JFQVRFRA==\nhandleEvent\tQ0FOQ0VM\n");
 eq("CANCELLED", at(actual,"trace","0","snapshot","currentState"));
 eq(null, at(actual,"trace","0","exception"));
 }
 @Test void job_000010_3() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R07_OrderLifecycle\nnew\tQ1JFQVRFRA==\nhandleEvent\tRlVMRklMTA==\n");
 eq("CREATED", at(actual,"trace","0","snapshot","currentState"));
 eq("IllegalStateException", at(actual,"trace","0","exception"));
 }
 @Test void job_000010_4() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R07_OrderLifecycle\nnew\tQ1JFQVRFRA==\nhandleEvent\tQ0FOQ0VM\nhandleEvent\tUEFZ\n");
 eq("CANCELLED", at(actual,"trace","0","snapshot","currentState"));
 eq(null, at(actual,"trace","0","exception"));
 eq("CANCELLED", at(actual,"trace","1","snapshot","currentState"));
 eq("IllegalStateException", at(actual,"trace","1","exception"));
 }
 @Test void job_000020_0() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R02_PetAgeValidation\nnew\nvalidateBirthDate\tMjAyMC0wMS0wMQ==\tMjAyMy0wMS0wMQ==\n");
 eq(null, at(actual,"trace","0","exception"));
 }
 @Test void job_000020_1() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R02_PetAgeValidation\nnew\nvalidateBirthDate\t~\tMjAyMy0wMS0wMQ==\n");
 eq("IllegalArgumentException", at(actual,"trace","0","exception"));
 }
 @Test void job_000020_2() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R02_PetAgeValidation\nnew\nvalidateBirthDate\tMjAyNS0wMS0wMQ==\tMjAyMy0wMS0wMQ==\n");
 eq("IllegalArgumentException", at(actual,"trace","0","exception"));
 }
 @Test void job_000020_3() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R02_PetAgeValidation\nnew\nvalidateBirthDate\tMTk5MC0wMS0wMQ==\tMjAyMy0wMS0wMQ==\n");
 eq("IllegalArgumentException", at(actual,"trace","0","exception"));
 }
 @Test void job_000020_4() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R02_PetAgeValidation\nnew\nvalidateBirthDate\tMTk5My0wMS0wMQ==\tMjAyMy0wMS0wMQ==\n");
 eq(null, at(actual,"trace","0","exception"));
 }
 @Test void job_000024_0() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R10_ATMWithdrawal\nnew\tNTAw\tNTAw\nenterPin\tMTIzNA==\tMTIzNA==\n");
 eq(null, at(actual,"trace","0","exception"));
 eq("PIN_VERIFIED", at(actual,"trace","0","snapshot","cardState"));
 eq(0, at(actual,"trace","0","snapshot","pinAttempts"));
 eq(500, at(actual,"trace","0","snapshot","balance"));
 eq(500, at(actual,"trace","0","snapshot","dailyLimitRemaining"));
 eq(null, at(actual,"trace","0","result","status"));
 eq(0, at(actual,"trace","0","result","dispensedAmount") == null ? 0 : at(actual,"trace","0","result","dispensedAmount"));
 }
 @Test void job_000024_1() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R10_ATMWithdrawal\nnew\tNTAw\tNTAw\nenterPin\tMDAwMA==\tMTIzNA==\n");
 eq(null, at(actual,"trace","0","exception"));
 eq("INSERTED", at(actual,"trace","0","snapshot","cardState"));
 eq(1, at(actual,"trace","0","snapshot","pinAttempts"));
 eq(500, at(actual,"trace","0","snapshot","balance"));
 eq(500, at(actual,"trace","0","snapshot","dailyLimitRemaining"));
 eq(null, at(actual,"trace","0","result","status"));
 eq(0, at(actual,"trace","0","result","dispensedAmount") == null ? 0 : at(actual,"trace","0","result","dispensedAmount"));
 }
 @Test void job_000024_2() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R10_ATMWithdrawal\nnew\tNTAw\tNTAw\nenterPin\tMDAwMA==\tMTIzNA==\nenterPin\tMDAwMA==\tMTIzNA==\nenterPin\tMDAwMA==\tMTIzNA==\n");
 eq(null, at(actual,"trace","0","exception"));
 eq("INSERTED", at(actual,"trace","0","snapshot","cardState"));
 eq(1, at(actual,"trace","0","snapshot","pinAttempts"));
 eq(500, at(actual,"trace","0","snapshot","balance"));
 eq(500, at(actual,"trace","0","snapshot","dailyLimitRemaining"));
 eq(null, at(actual,"trace","0","result","status"));
 eq(0, at(actual,"trace","0","result","dispensedAmount") == null ? 0 : at(actual,"trace","0","result","dispensedAmount"));
 eq(null, at(actual,"trace","1","exception"));
 eq("INSERTED", at(actual,"trace","1","snapshot","cardState"));
 eq(2, at(actual,"trace","1","snapshot","pinAttempts"));
 eq(500, at(actual,"trace","1","snapshot","balance"));
 eq(500, at(actual,"trace","1","snapshot","dailyLimitRemaining"));
 eq(null, at(actual,"trace","1","result","status"));
 eq(0, at(actual,"trace","1","result","dispensedAmount") == null ? 0 : at(actual,"trace","1","result","dispensedAmount"));
 eq(null, at(actual,"trace","2","exception"));
 eq("PIN_BLOCKED", at(actual,"trace","2","snapshot","cardState"));
 eq(3, at(actual,"trace","2","snapshot","pinAttempts"));
 eq(500, at(actual,"trace","2","snapshot","balance"));
 eq(500, at(actual,"trace","2","snapshot","dailyLimitRemaining"));
 eq(null, at(actual,"trace","2","result","status"));
 eq(0, at(actual,"trace","2","result","dispensedAmount") == null ? 0 : at(actual,"trace","2","result","dispensedAmount"));
 }
 @Test void job_000024_3() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R10_ATMWithdrawal\nnew\tNTAw\tNTAw\nrequestWithdrawal\tMTAw\n");
 eq(null, at(actual,"trace","0","exception"));
 eq("INSERTED", at(actual,"trace","0","snapshot","cardState"));
 eq(0, at(actual,"trace","0","snapshot","pinAttempts"));
 eq(500, at(actual,"trace","0","snapshot","balance"));
 eq(500, at(actual,"trace","0","snapshot","dailyLimitRemaining"));
 eq("CARD_NOT_VERIFIED", at(actual,"trace","0","result","status"));
 eq(0, at(actual,"trace","0","result","dispensedAmount") == null ? 0 : at(actual,"trace","0","result","dispensedAmount"));
 }
 @Test void job_000024_4() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R10_ATMWithdrawal\nnew\tNTAw\tNTAw\nenterPin\tMTIzNA==\tMTIzNA==\nrequestWithdrawal\tMTAw\n");
 eq(null, at(actual,"trace","0","exception"));
 eq("PIN_VERIFIED", at(actual,"trace","0","snapshot","cardState"));
 eq(0, at(actual,"trace","0","snapshot","pinAttempts"));
 eq(500, at(actual,"trace","0","snapshot","balance"));
 eq(500, at(actual,"trace","0","snapshot","dailyLimitRemaining"));
 eq(null, at(actual,"trace","0","result","status"));
 eq(0, at(actual,"trace","0","result","dispensedAmount") == null ? 0 : at(actual,"trace","0","result","dispensedAmount"));
 eq(null, at(actual,"trace","1","exception"));
 eq("PIN_VERIFIED", at(actual,"trace","1","snapshot","cardState"));
 eq(0, at(actual,"trace","1","snapshot","pinAttempts"));
 eq(400, at(actual,"trace","1","snapshot","balance"));
 eq(400, at(actual,"trace","1","snapshot","dailyLimitRemaining"));
 eq("SUCCESS", at(actual,"trace","1","result","status"));
 eq(100, at(actual,"trace","1","result","dispensedAmount") == null ? 0 : at(actual,"trace","1","result","dispensedAmount"));
 }
 @Test void job_000024_5() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R10_ATMWithdrawal\nnew\tNTAw\tNTAw\nenterPin\tMTIzNA==\tMTIzNA==\nrequestWithdrawal\tMTU=\n");
 eq(null, at(actual,"trace","0","exception"));
 eq("PIN_VERIFIED", at(actual,"trace","0","snapshot","cardState"));
 eq(0, at(actual,"trace","0","snapshot","pinAttempts"));
 eq(500, at(actual,"trace","0","snapshot","balance"));
 eq(500, at(actual,"trace","0","snapshot","dailyLimitRemaining"));
 eq(null, at(actual,"trace","0","result","status"));
 eq(0, at(actual,"trace","0","result","dispensedAmount") == null ? 0 : at(actual,"trace","0","result","dispensedAmount"));
 eq(null, at(actual,"trace","1","exception"));
 eq("PIN_VERIFIED", at(actual,"trace","1","snapshot","cardState"));
 eq(0, at(actual,"trace","1","snapshot","pinAttempts"));
 eq(500, at(actual,"trace","1","snapshot","balance"));
 eq(500, at(actual,"trace","1","snapshot","dailyLimitRemaining"));
 eq("INVALID_AMOUNT", at(actual,"trace","1","result","status"));
 eq(0, at(actual,"trace","1","result","dispensedAmount") == null ? 0 : at(actual,"trace","1","result","dispensedAmount"));
 }
 @Test void job_000024_6() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R10_ATMWithdrawal\nnew\tNTAw\tNTAw\nenterPin\tMTIzNA==\tMTIzNA==\nrequestWithdrawal\tNjAw\n");
 eq(null, at(actual,"trace","0","exception"));
 eq("PIN_VERIFIED", at(actual,"trace","0","snapshot","cardState"));
 eq(0, at(actual,"trace","0","snapshot","pinAttempts"));
 eq(500, at(actual,"trace","0","snapshot","balance"));
 eq(500, at(actual,"trace","0","snapshot","dailyLimitRemaining"));
 eq(null, at(actual,"trace","0","result","status"));
 eq(0, at(actual,"trace","0","result","dispensedAmount") == null ? 0 : at(actual,"trace","0","result","dispensedAmount"));
 eq(null, at(actual,"trace","1","exception"));
 eq("PIN_VERIFIED", at(actual,"trace","1","snapshot","cardState"));
 eq(0, at(actual,"trace","1","snapshot","pinAttempts"));
 eq(500, at(actual,"trace","1","snapshot","balance"));
 eq(500, at(actual,"trace","1","snapshot","dailyLimitRemaining"));
 eq("INVALID_AMOUNT", at(actual,"trace","1","result","status"));
 eq(0, at(actual,"trace","1","result","dispensedAmount") == null ? 0 : at(actual,"trace","1","result","dispensedAmount"));
 }
 @Test void job_000024_8() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R10_ATMWithdrawal\nnew\tNTAw\tNTA=\nenterPin\tMTIzNA==\tMTIzNA==\nrequestWithdrawal\tMTAw\n");
 eq(null, at(actual,"trace","0","exception"));
 eq("PIN_VERIFIED", at(actual,"trace","0","snapshot","cardState"));
 eq(0, at(actual,"trace","0","snapshot","pinAttempts"));
 eq(500, at(actual,"trace","0","snapshot","balance"));
 eq(50, at(actual,"trace","0","snapshot","dailyLimitRemaining"));
 eq(null, at(actual,"trace","0","result","status"));
 eq(0, at(actual,"trace","0","result","dispensedAmount") == null ? 0 : at(actual,"trace","0","result","dispensedAmount"));
 eq(null, at(actual,"trace","1","exception"));
 eq("PIN_VERIFIED", at(actual,"trace","1","snapshot","cardState"));
 eq(0, at(actual,"trace","1","snapshot","pinAttempts"));
 eq(500, at(actual,"trace","1","snapshot","balance"));
 eq(50, at(actual,"trace","1","snapshot","dailyLimitRemaining"));
 eq("DAILY_LIMIT_EXCEEDED", at(actual,"trace","1","result","status"));
 eq(0, at(actual,"trace","1","result","dispensedAmount") == null ? 0 : at(actual,"trace","1","result","dispensedAmount"));
 }
 @Test void job_000024_9() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R10_ATMWithdrawal\nnew\tNTAw\tNTAw\nenterPin\tMTIzNA==\tMTIzNA==\nejectCard\n");
 eq(null, at(actual,"trace","0","exception"));
 eq("PIN_VERIFIED", at(actual,"trace","0","snapshot","cardState"));
 eq(0, at(actual,"trace","0","snapshot","pinAttempts"));
 eq(500, at(actual,"trace","0","snapshot","balance"));
 eq(500, at(actual,"trace","0","snapshot","dailyLimitRemaining"));
 eq(null, at(actual,"trace","0","result","status"));
 eq(0, at(actual,"trace","0","result","dispensedAmount") == null ? 0 : at(actual,"trace","0","result","dispensedAmount"));
 eq(null, at(actual,"trace","1","exception"));
 eq("EJECTED", at(actual,"trace","1","snapshot","cardState"));
 eq(0, at(actual,"trace","1","snapshot","pinAttempts"));
 eq(500, at(actual,"trace","1","snapshot","balance"));
 eq(500, at(actual,"trace","1","snapshot","dailyLimitRemaining"));
 eq(null, at(actual,"trace","1","result","status"));
 eq(0, at(actual,"trace","1","result","dispensedAmount") == null ? 0 : at(actual,"trace","1","result","dispensedAmount"));
 }
 @Test void job_000026_0() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R01_Pagination\nnew\nresolvePagination\t~\t~\n");
 eq(null, at(actual,"trace","0","exception"));
 }
 @Test void job_000026_1() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R01_Pagination\nnew\nresolvePagination\tMQ==\tNTA=\n");
 eq(null, at(actual,"trace","0","exception"));
 }
 @Test void job_000026_2() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R01_Pagination\nnew\nresolvePagination\tLTE=\tMjA=\n");
 eq("IllegalArgumentException", at(actual,"trace","0","exception"));
 }
 @Test void job_000026_3() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R01_Pagination\nnew\nresolvePagination\tMA==\tMA==\n");
 eq("IllegalArgumentException", at(actual,"trace","0","exception"));
 }
 @Test void job_000026_4() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R01_Pagination\nnew\nresolvePagination\tMA==\tMTAx\n");
 eq("IllegalArgumentException", at(actual,"trace","0","exception"));
 }
 @Test void job_000037_0() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R08_AccountLockout\nnew\nhandleEvent\tTE9HSU5fRkFJTFVSRQ==\nhandleEvent\tTE9HSU5fRkFJTFVSRQ==\nhandleEvent\tTE9HSU5fRkFJTFVSRQ==\nhandleEvent\tTE9HSU5fU1VDQ0VTUw==\n");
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
 }
 @Test void job_000037_1() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R08_AccountLockout\nnew\nhandleEvent\tUkVRVUlSRV9SRVNFVA==\nhandleEvent\tUkVTRVRfU1VDQ0VTUw==\n");
 eq("PASSWORD_RESET_REQUIRED", at(actual,"trace","0","snapshot","currentState"));
 eq(0, at(actual,"trace","0","snapshot","consecutiveFailedAttempts"));
 eq(null, at(actual,"trace","0","exception"));
 eq("ACTIVE", at(actual,"trace","1","snapshot","currentState"));
 eq(0, at(actual,"trace","1","snapshot","consecutiveFailedAttempts"));
 eq(null, at(actual,"trace","1","exception"));
 }
 @Test void job_000037_2() throws Exception {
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
 @Test void job_000037_3() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R08_AccountLockout\nnew\nhandleEvent\tQURNSU5fU1VTUEVORA==\n");
 eq("SUSPENDED", at(actual,"trace","0","snapshot","currentState"));
 eq(0, at(actual,"trace","0","snapshot","consecutiveFailedAttempts"));
 eq(null, at(actual,"trace","0","exception"));
 }
 @Test void job_000045_0() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R10_ATMWithdrawal\nnew\tNTAw\tNTAw\nenterPin\tMTIzNA==\tMTIzNA==\nrequestWithdrawal\tMTAw\n");
 eq(null, at(actual,"trace","0","exception"));
 eq("PIN_VERIFIED", at(actual,"trace","0","snapshot","cardState"));
 eq(0, at(actual,"trace","0","snapshot","pinAttempts"));
 eq(500, at(actual,"trace","0","snapshot","balance"));
 eq(500, at(actual,"trace","0","snapshot","dailyLimitRemaining"));
 eq(null, at(actual,"trace","0","result","status"));
 eq(0, at(actual,"trace","0","result","dispensedAmount") == null ? 0 : at(actual,"trace","0","result","dispensedAmount"));
 eq(null, at(actual,"trace","1","exception"));
 eq("PIN_VERIFIED", at(actual,"trace","1","snapshot","cardState"));
 eq(0, at(actual,"trace","1","snapshot","pinAttempts"));
 eq(400, at(actual,"trace","1","snapshot","balance"));
 eq(400, at(actual,"trace","1","snapshot","dailyLimitRemaining"));
 eq("SUCCESS", at(actual,"trace","1","result","status"));
 eq(100, at(actual,"trace","1","result","dispensedAmount") == null ? 0 : at(actual,"trace","1","result","dispensedAmount"));
 }
 @Test void job_000045_1() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R10_ATMWithdrawal\nnew\tMTAwMA==\tMTAwMA==\nenterPin\tMDAwMA==\tMTIzNA==\nenterPin\tMDAwMA==\tMTIzNA==\nenterPin\tMDAwMA==\tMTIzNA==\n");
 eq(null, at(actual,"trace","0","exception"));
 eq("INSERTED", at(actual,"trace","0","snapshot","cardState"));
 eq(1, at(actual,"trace","0","snapshot","pinAttempts"));
 eq(1000, at(actual,"trace","0","snapshot","balance"));
 eq(1000, at(actual,"trace","0","snapshot","dailyLimitRemaining"));
 eq(null, at(actual,"trace","0","result","status"));
 eq(0, at(actual,"trace","0","result","dispensedAmount") == null ? 0 : at(actual,"trace","0","result","dispensedAmount"));
 eq(null, at(actual,"trace","1","exception"));
 eq("INSERTED", at(actual,"trace","1","snapshot","cardState"));
 eq(2, at(actual,"trace","1","snapshot","pinAttempts"));
 eq(1000, at(actual,"trace","1","snapshot","balance"));
 eq(1000, at(actual,"trace","1","snapshot","dailyLimitRemaining"));
 eq(null, at(actual,"trace","1","result","status"));
 eq(0, at(actual,"trace","1","result","dispensedAmount") == null ? 0 : at(actual,"trace","1","result","dispensedAmount"));
 eq(null, at(actual,"trace","2","exception"));
 eq("PIN_BLOCKED", at(actual,"trace","2","snapshot","cardState"));
 eq(3, at(actual,"trace","2","snapshot","pinAttempts"));
 eq(1000, at(actual,"trace","2","snapshot","balance"));
 eq(1000, at(actual,"trace","2","snapshot","dailyLimitRemaining"));
 eq(null, at(actual,"trace","2","result","status"));
 eq(0, at(actual,"trace","2","result","dispensedAmount") == null ? 0 : at(actual,"trace","2","result","dispensedAmount"));
 }
 @Test void job_000045_2() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R10_ATMWithdrawal\nnew\tMTAw\tNTAw\nenterPin\tMTIzNA==\tMTIzNA==\nrequestWithdrawal\tMjAw\n");
 eq(null, at(actual,"trace","0","exception"));
 eq("PIN_VERIFIED", at(actual,"trace","0","snapshot","cardState"));
 eq(0, at(actual,"trace","0","snapshot","pinAttempts"));
 eq(100, at(actual,"trace","0","snapshot","balance"));
 eq(500, at(actual,"trace","0","snapshot","dailyLimitRemaining"));
 eq(null, at(actual,"trace","0","result","status"));
 eq(0, at(actual,"trace","0","result","dispensedAmount") == null ? 0 : at(actual,"trace","0","result","dispensedAmount"));
 eq(null, at(actual,"trace","1","exception"));
 eq("PIN_VERIFIED", at(actual,"trace","1","snapshot","cardState"));
 eq(0, at(actual,"trace","1","snapshot","pinAttempts"));
 eq(100, at(actual,"trace","1","snapshot","balance"));
 eq(500, at(actual,"trace","1","snapshot","dailyLimitRemaining"));
 eq("INSUFFICIENT_FUNDS", at(actual,"trace","1","result","status"));
 eq(0, at(actual,"trace","1","result","dispensedAmount") == null ? 0 : at(actual,"trace","1","result","dispensedAmount"));
 }
 @Test void job_000045_3() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R10_ATMWithdrawal\nnew\tMTAwMA==\tMTAwMA==\nrequestWithdrawal\tMjA=\n");
 eq(null, at(actual,"trace","0","exception"));
 eq("INSERTED", at(actual,"trace","0","snapshot","cardState"));
 eq(0, at(actual,"trace","0","snapshot","pinAttempts"));
 eq(1000, at(actual,"trace","0","snapshot","balance"));
 eq(1000, at(actual,"trace","0","snapshot","dailyLimitRemaining"));
 eq("CARD_NOT_VERIFIED", at(actual,"trace","0","result","status"));
 eq(0, at(actual,"trace","0","result","dispensedAmount") == null ? 0 : at(actual,"trace","0","result","dispensedAmount"));
 }
 @Test void job_000045_4() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R10_ATMWithdrawal\nnew\tMTAwMA==\tMTAw\nenterPin\tMTIzNA==\tMTIzNA==\nrequestWithdrawal\tNTAw\n");
 eq(null, at(actual,"trace","0","exception"));
 eq("PIN_VERIFIED", at(actual,"trace","0","snapshot","cardState"));
 eq(0, at(actual,"trace","0","snapshot","pinAttempts"));
 eq(1000, at(actual,"trace","0","snapshot","balance"));
 eq(100, at(actual,"trace","0","snapshot","dailyLimitRemaining"));
 eq(null, at(actual,"trace","0","result","status"));
 eq(0, at(actual,"trace","0","result","dispensedAmount") == null ? 0 : at(actual,"trace","0","result","dispensedAmount"));
 eq(null, at(actual,"trace","1","exception"));
 eq("PIN_VERIFIED", at(actual,"trace","1","snapshot","cardState"));
 eq(0, at(actual,"trace","1","snapshot","pinAttempts"));
 eq(1000, at(actual,"trace","1","snapshot","balance"));
 eq(100, at(actual,"trace","1","snapshot","dailyLimitRemaining"));
 eq("DAILY_LIMIT_EXCEEDED", at(actual,"trace","1","result","status"));
 eq(0, at(actual,"trace","1","result","dispensedAmount") == null ? 0 : at(actual,"trace","1","result","dispensedAmount"));
 }
 @Test void job_000057_0() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R06_InsurancePremium\nnew\nassessRisk\tMjA=\tMTUw\tZmFsc2U=\tdHJ1ZQ==\n");
 eq("DECLINED", at(actual,"trace","0","result","category"));
 eq(0, at(actual,"trace","0","result","surchargePercent"));
 }
 @Test void job_000057_1() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R06_InsurancePremium\nnew\nassessRisk\tMjA=\tMjUw\tZmFsc2U=\tZmFsc2U=\n");
 eq("HIGH", at(actual,"trace","0","result","category"));
 eq(50, at(actual,"trace","0","result","surchargePercent"));
 }
 @Test void job_000057_2() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R06_InsurancePremium\nnew\nassessRisk\tMjA=\tMTAw\tZmFsc2U=\tZmFsc2U=\n");
 eq("MODERATE", at(actual,"trace","0","result","category"));
 eq(20, at(actual,"trace","0","result","surchargePercent"));
 }
 @Test void job_000057_3() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R06_InsurancePremium\nnew\nassessRisk\tMzA=\tMTUw\tdHJ1ZQ==\tZmFsc2U=\n");
 eq("MODERATE", at(actual,"trace","0","result","category"));
 eq(25, at(actual,"trace","0","result","surchargePercent"));
 }
 @Test void job_000057_4() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R06_InsurancePremium\nnew\nassessRisk\tMzA=\tMTUw\tZmFsc2U=\tZmFsc2U=\n");
 eq("STANDARD", at(actual,"trace","0","result","category"));
 eq(0, at(actual,"trace","0","result","surchargePercent"));
 }
 @Test void job_000058_0() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R03_PhoneValidation\nnew\nvalidatePhoneNumber\tMTIzNDU2Nzg5MA==\n");
 eq(null, at(actual,"trace","0","exception"));
 }
 @Test void job_000058_1() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R03_PhoneValidation\nnew\nvalidatePhoneNumber\tMTIzNDU2Nzg5MDE=\n");
 eq(null, at(actual,"trace","0","exception"));
 }
 @Test void job_000058_2() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R03_PhoneValidation\nnew\nvalidatePhoneNumber\tMTIzNDU2Nzg5\n");
 eq("IllegalArgumentException", at(actual,"trace","0","exception"));
 }
 @Test void job_000058_3() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R03_PhoneValidation\nnew\nvalidatePhoneNumber\tMTIzNDU2Nzg5MDEy\n");
 eq("IllegalArgumentException", at(actual,"trace","0","exception"));
 }
 @Test void job_000058_4() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R03_PhoneValidation\nnew\nvalidatePhoneNumber\tMTIzNDVhYmNkZQ==\n");
 eq("IllegalArgumentException", at(actual,"trace","0","exception"));
 }
 @Test void job_000058_5() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R03_PhoneValidation\nnew\nvalidatePhoneNumber\t\n");
 eq("IllegalArgumentException", at(actual,"trace","0","exception"));
 }
 @Test void job_000058_6() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R03_PhoneValidation\nnew\nvalidatePhoneNumber\t~\n");
 eq("IllegalArgumentException", at(actual,"trace","0","exception"));
 }
 @Test void job_000062_0() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R04_CreditApproval\nnew\nevaluate\tNzUw\tMC4z\tNQ==\n");
 eq("APPROVED_TIER_1", at(actual,"trace","0","result","decision"));
 eq(4.5, at(actual,"trace","0","result","interestRate"));
 }
 @Test void job_000062_1() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R04_CreditApproval\nnew\nevaluate\tNzAw\tMC4z\tMw==\n");
 eq("APPROVED_TIER_2", at(actual,"trace","0","result","decision"));
 eq(6.5, at(actual,"trace","0","result","interestRate"));
 }
 @Test void job_000062_2() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R04_CreditApproval\nnew\nevaluate\tNjgw\tMC40\tNA==\n");
 eq("MANUAL_REVIEW", at(actual,"trace","0","result","decision"));
 eq(0, at(actual,"trace","0","result","interestRate"));
 }
 @Test void job_000062_3() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R04_CreditApproval\nnew\nevaluate\tNjAw\tMC4y\tMTA=\n");
 eq("REJECTED", at(actual,"trace","0","result","decision"));
 eq(0, at(actual,"trace","0","result","interestRate"));
 }
 @Test void job_000062_4() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R04_CreditApproval\nnew\nevaluate\tNzIw\tMC41\tNQ==\n");
 eq("REJECTED", at(actual,"trace","0","result","decision"));
 eq(0, at(actual,"trace","0","result","interestRate"));
 }
 @Test void job_000080_0() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R06_InsurancePremium\nnew\nassessRisk\tMjA=\tMTUw\tZmFsc2U=\tdHJ1ZQ==\n");
 eq("DECLINED", at(actual,"trace","0","result","category"));
 eq(0, at(actual,"trace","0","result","surchargePercent"));
 }
 @Test void job_000080_1() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R06_InsurancePremium\nnew\nassessRisk\tMjA=\tMjUw\tZmFsc2U=\tZmFsc2U=\n");
 eq("HIGH", at(actual,"trace","0","result","category"));
 eq(50, at(actual,"trace","0","result","surchargePercent"));
 }
 @Test void job_000080_2() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R06_InsurancePremium\nnew\nassessRisk\tMjA=\tMTAw\tZmFsc2U=\tZmFsc2U=\n");
 eq("MODERATE", at(actual,"trace","0","result","category"));
 eq(20, at(actual,"trace","0","result","surchargePercent"));
 }
 @Test void job_000080_3() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R06_InsurancePremium\nnew\nassessRisk\tMzA=\tMTUw\tdHJ1ZQ==\tZmFsc2U=\n");
 eq("MODERATE", at(actual,"trace","0","result","category"));
 eq(25, at(actual,"trace","0","result","surchargePercent"));
 }
 @Test void job_000080_4() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R06_InsurancePremium\nnew\nassessRisk\tMzA=\tMTUw\tZmFsc2U=\tZmFsc2U=\n");
 eq("STANDARD", at(actual,"trace","0","result","category"));
 eq(0, at(actual,"trace","0","result","surchargePercent"));
 }
 @Test void job_000081_0() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R01_Pagination\nnew\nresolvePagination\t~\t~\n");
 eq(null, at(actual,"trace","0","exception"));
 }
 @Test void job_000081_1() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R01_Pagination\nnew\nresolvePagination\tMA==\tMjA=\n");
 eq(null, at(actual,"trace","0","exception"));
 }
 @Test void job_000081_2() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R01_Pagination\nnew\nresolvePagination\tNQ==\tMTAw\n");
 eq(null, at(actual,"trace","0","exception"));
 }
 @Test void job_000081_3() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R01_Pagination\nnew\nresolvePagination\tLTE=\tMjA=\n");
 eq("IllegalArgumentException", at(actual,"trace","0","exception"));
 }
 @Test void job_000081_4() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R01_Pagination\nnew\nresolvePagination\tMA==\tMA==\n");
 eq("IllegalArgumentException", at(actual,"trace","0","exception"));
 }
 @Test void job_000081_5() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R01_Pagination\nnew\nresolvePagination\tMA==\tMTAx\n");
 eq("IllegalArgumentException", at(actual,"trace","0","exception"));
 }
 @Test void job_000084_0() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R12_FlightReservation\nnew\tMTA=\nbook\tMg==\tRUNPTk9NWQ==\tZmFsc2U=\tMjA=\n");
 eq(null, at(actual,"trace","0","exception"));
 eq("CONFIRMED", at(actual,"trace","0","snapshot","status"));
 eq(8, at(actual,"trace","0","snapshot","availableSeats"));
 eq("SUCCESS", at(actual,"trace","0","result","outcome"));
 eq(360.0, at(actual,"trace","0","result","chargedPrice"));
 }
 @Test void job_000084_1() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R12_FlightReservation\nnew\tMg==\nbook\tNQ==\tQlVTSU5FU1M=\tZmFsc2U=\tNQ==\n");
 eq(null, at(actual,"trace","0","exception"));
 eq("HOLD", at(actual,"trace","0","snapshot","status"));
 eq(2, at(actual,"trace","0","snapshot","availableSeats"));
 eq("FLIGHT_FULL", at(actual,"trace","0","result","outcome"));
 eq(0.0, at(actual,"trace","0","result","chargedPrice"));
 }
 @Test void job_000084_3() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R12_FlightReservation\nnew\tNQ==\nbook\tMQ==\tQlVTSU5FU1M=\tZmFsc2U=\tMTA=\ncancel\tMTA=\tMQ==\n");
 eq(null, at(actual,"trace","0","exception"));
 eq("CONFIRMED", at(actual,"trace","0","snapshot","status"));
 eq(4, at(actual,"trace","0","snapshot","availableSeats"));
 eq("SUCCESS", at(actual,"trace","0","result","outcome"));
 eq(600.0, at(actual,"trace","0","result","chargedPrice"));
 eq(null, at(actual,"trace","1","exception"));
 eq("CANCELLED", at(actual,"trace","1","snapshot","status"));
 eq(5, at(actual,"trace","1","snapshot","availableSeats"));
 eq("CANCELLED_WITH_REFUND", at(actual,"trace","1","result","outcome"));
 eq(0.0, at(actual,"trace","1","result","chargedPrice"));
 }
 @Test void job_000084_4() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R12_FlightReservation\nnew\tNQ==\nbook\tMQ==\tRUNPTk9NWQ==\tZmFsc2U=\tMTA=\ncancel\tMw==\tMQ==\n");
 eq(null, at(actual,"trace","0","exception"));
 eq("CONFIRMED", at(actual,"trace","0","snapshot","status"));
 eq(4, at(actual,"trace","0","snapshot","availableSeats"));
 eq("SUCCESS", at(actual,"trace","0","result","outcome"));
 eq(200.0, at(actual,"trace","0","result","chargedPrice"));
 eq(null, at(actual,"trace","1","exception"));
 eq("CANCELLED", at(actual,"trace","1","snapshot","status"));
 eq(5, at(actual,"trace","1","snapshot","availableSeats"));
 eq("CANCELLED_NO_REFUND", at(actual,"trace","1","result","outcome"));
 eq(0.0, at(actual,"trace","1","result","chargedPrice"));
 }
 @Test void job_000089_0() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R04_CreditApproval\nnew\nevaluate\tNzUw\tMC4z\tNQ==\n");
 eq("APPROVED_TIER_1", at(actual,"trace","0","result","decision"));
 eq(4.5, at(actual,"trace","0","result","interestRate"));
 }
 @Test void job_000089_1() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R04_CreditApproval\nnew\nevaluate\tNzAw\tMC4y\tMg==\n");
 eq("APPROVED_TIER_2", at(actual,"trace","0","result","decision"));
 eq(6.5, at(actual,"trace","0","result","interestRate"));
 }
 @Test void job_000089_2() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R04_CreditApproval\nnew\nevaluate\tNjgw\tMC40\tMw==\n");
 eq("MANUAL_REVIEW", at(actual,"trace","0","result","decision"));
 eq(0, at(actual,"trace","0","result","interestRate"));
 }
 @Test void job_000089_3() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R04_CreditApproval\nnew\nevaluate\tNjAw\tMC4y\tNQ==\n");
 eq("REJECTED", at(actual,"trace","0","result","decision"));
 eq(0, at(actual,"trace","0","result","interestRate"));
 }
 @Test void job_000089_4() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R04_CreditApproval\nnew\nevaluate\tNzUw\tMC41\tNQ==\n");
 eq("REJECTED", at(actual,"trace","0","result","decision"));
 eq(0, at(actual,"trace","0","result","interestRate"));
 }
 @Test void job_000092_0() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R08_AccountLockout\nnew\nhandleEvent\tTE9HSU5fU1VDQ0VTUw==\n");
 eq("ACTIVE", at(actual,"trace","0","snapshot","currentState"));
 eq(0, at(actual,"trace","0","snapshot","consecutiveFailedAttempts"));
 eq(null, at(actual,"trace","0","exception"));
 }
 @Test void job_000092_1() throws Exception {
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
 @Test void job_000092_2() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R08_AccountLockout\nnew\nhandleEvent\tUkVRVUlSRV9SRVNFVA==\nhandleEvent\tUkVTRVRfU1VDQ0VTUw==\n");
 eq("PASSWORD_RESET_REQUIRED", at(actual,"trace","0","snapshot","currentState"));
 eq(0, at(actual,"trace","0","snapshot","consecutiveFailedAttempts"));
 eq(null, at(actual,"trace","0","exception"));
 eq("ACTIVE", at(actual,"trace","1","snapshot","currentState"));
 eq(0, at(actual,"trace","1","snapshot","consecutiveFailedAttempts"));
 eq(null, at(actual,"trace","1","exception"));
 }
 @Test void job_000092_3() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R08_AccountLockout\nnew\nhandleEvent\tQURNSU5fU1VTUEVORA==\n");
 eq("SUSPENDED", at(actual,"trace","0","snapshot","currentState"));
 eq(0, at(actual,"trace","0","snapshot","consecutiveFailedAttempts"));
 eq(null, at(actual,"trace","0","exception"));
 }
 @Test void job_000092_4() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R08_AccountLockout\nnew\nhandleEvent\tTE9HSU5fRkFJTFVSRQ==\nhandleEvent\tTE9HSU5fRkFJTFVSRQ==\nhandleEvent\tTE9HSU5fRkFJTFVSRQ==\nhandleEvent\tTE9HSU5fRkFJTFVSRQ==\n");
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
 }
 @Test void job_000094_0() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R03_PhoneValidation\nnew\nvalidatePhoneNumber\tMTIzNDU2Nzg5MA==\n");
 eq(null, at(actual,"trace","0","exception"));
 }
 @Test void job_000094_1() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R03_PhoneValidation\nnew\nvalidatePhoneNumber\tMTIzNDU2Nzg5MDE=\n");
 eq(null, at(actual,"trace","0","exception"));
 }
 @Test void job_000094_2() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R03_PhoneValidation\nnew\nvalidatePhoneNumber\tMTIzNDU2Nzg5\n");
 eq("IllegalArgumentException", at(actual,"trace","0","exception"));
 }
 @Test void job_000094_3() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R03_PhoneValidation\nnew\nvalidatePhoneNumber\tMTIzNDU2Nzg5MDEy\n");
 eq("IllegalArgumentException", at(actual,"trace","0","exception"));
 }
 @Test void job_000094_4() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R03_PhoneValidation\nnew\nvalidatePhoneNumber\tMTIzNDU2Nzg5YQ==\n");
 eq("IllegalArgumentException", at(actual,"trace","0","exception"));
 }
 @Test void job_000094_5() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R03_PhoneValidation\nnew\nvalidatePhoneNumber\t\n");
 eq("IllegalArgumentException", at(actual,"trace","0","exception"));
 }
 @Test void job_000094_6() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R03_PhoneValidation\nnew\nvalidatePhoneNumber\t~\n");
 eq("IllegalArgumentException", at(actual,"trace","0","exception"));
 }
 @Test void job_000096_0() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R02_PetAgeValidation\nnew\nvalidateBirthDate\tMjAyMC0wMS0wMQ==\tMjAyMy0wMS0wMQ==\n");
 eq(null, at(actual,"trace","0","exception"));
 }
 @Test void job_000096_1() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R02_PetAgeValidation\nnew\nvalidateBirthDate\t~\tMjAyMy0wMS0wMQ==\n");
 eq("IllegalArgumentException", at(actual,"trace","0","exception"));
 }
 @Test void job_000096_2() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R02_PetAgeValidation\nnew\nvalidateBirthDate\tMjAyNS0wMS0wMQ==\tMjAyMy0wMS0wMQ==\n");
 eq("IllegalArgumentException", at(actual,"trace","0","exception"));
 }
 @Test void job_000096_3() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R02_PetAgeValidation\nnew\nvalidateBirthDate\tMTk5MC0wMS0wMQ==\tMjAyMy0wMS0wMQ==\n");
 eq("IllegalArgumentException", at(actual,"trace","0","exception"));
 }
 @Test void job_000100_0() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R09_SubscriptionLifecycle\nnew\tVFJJQUw=\nhandleEvent\tVVBHUkFERQ==\n");
 eq("ACTIVE", at(actual,"trace","0","snapshot","currentState"));
 eq(null, at(actual,"trace","0","exception"));
 }
 @Test void job_000100_1() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R09_SubscriptionLifecycle\nnew\tVFJJQUw=\nhandleEvent\tQ1lDTEVfRU5E\n");
 eq("EXPIRED", at(actual,"trace","0","snapshot","currentState"));
 eq(null, at(actual,"trace","0","exception"));
 }
 @Test void job_000100_2() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R09_SubscriptionLifecycle\nnew\tVFJJQUw=\nhandleEvent\tVVBHUkFERQ==\nhandleEvent\tUEFZTUVOVF9GQUlMUw==\n");
 eq("ACTIVE", at(actual,"trace","0","snapshot","currentState"));
 eq(null, at(actual,"trace","0","exception"));
 eq("PAST_DUE", at(actual,"trace","1","snapshot","currentState"));
 eq(null, at(actual,"trace","1","exception"));
 }
 @Test void job_000100_3() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R09_SubscriptionLifecycle\nnew\tVFJJQUw=\nhandleEvent\tVVBHUkFERQ==\nhandleEvent\tVVNFUl9DQU5DRUw=\n");
 eq("ACTIVE", at(actual,"trace","0","snapshot","currentState"));
 eq(null, at(actual,"trace","0","exception"));
 eq("CANCELED", at(actual,"trace","1","snapshot","currentState"));
 eq(null, at(actual,"trace","1","exception"));
 }
 @Test void job_000100_4() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R09_SubscriptionLifecycle\nnew\tVFJJQUw=\nhandleEvent\tVVBHUkFERQ==\nhandleEvent\tUEFZTUVOVF9GQUlMUw==\nhandleEvent\tUEFZTUVOVF9SRUNPVkVSUw==\n");
 eq("ACTIVE", at(actual,"trace","0","snapshot","currentState"));
 eq(null, at(actual,"trace","0","exception"));
 eq("PAST_DUE", at(actual,"trace","1","snapshot","currentState"));
 eq(null, at(actual,"trace","1","exception"));
 eq("ACTIVE", at(actual,"trace","2","snapshot","currentState"));
 eq(null, at(actual,"trace","2","exception"));
 }
 @Test void job_000100_5() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R09_SubscriptionLifecycle\nnew\tVFJJQUw=\nhandleEvent\tVVBHUkFERQ==\nhandleEvent\tUEFZTUVOVF9GQUlMUw==\nhandleEvent\tR1JBQ0VfRVhDRUVERUQ=\n");
 eq("ACTIVE", at(actual,"trace","0","snapshot","currentState"));
 eq(null, at(actual,"trace","0","exception"));
 eq("PAST_DUE", at(actual,"trace","1","snapshot","currentState"));
 eq(null, at(actual,"trace","1","exception"));
 eq("EXPIRED", at(actual,"trace","2","snapshot","currentState"));
 eq(null, at(actual,"trace","2","exception"));
 }
 @Test void job_000100_6() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R09_SubscriptionLifecycle\nnew\tVFJJQUw=\nhandleEvent\tVVBHUkFERQ==\nhandleEvent\tVVNFUl9DQU5DRUw=\nhandleEvent\tUkVBQ1RJVkFURQ==\n");
 eq("ACTIVE", at(actual,"trace","0","snapshot","currentState"));
 eq(null, at(actual,"trace","0","exception"));
 eq("CANCELED", at(actual,"trace","1","snapshot","currentState"));
 eq(null, at(actual,"trace","1","exception"));
 eq("ACTIVE", at(actual,"trace","2","snapshot","currentState"));
 eq(null, at(actual,"trace","2","exception"));
 }
 @Test void job_000100_7() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R09_SubscriptionLifecycle\nnew\tVFJJQUw=\nhandleEvent\tVVBHUkFERQ==\nhandleEvent\tVVNFUl9DQU5DRUw=\nhandleEvent\tQ1lDTEVfRU5E\n");
 eq("ACTIVE", at(actual,"trace","0","snapshot","currentState"));
 eq(null, at(actual,"trace","0","exception"));
 eq("CANCELED", at(actual,"trace","1","snapshot","currentState"));
 eq(null, at(actual,"trace","1","exception"));
 eq("EXPIRED", at(actual,"trace","2","snapshot","currentState"));
 eq(null, at(actual,"trace","2","exception"));
 }
 @Test void job_000100_8() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R09_SubscriptionLifecycle\nnew\tVFJJQUw=\nhandleEvent\tUEFZTUVOVF9SRUNPVkVSUw==\n");
 eq("TRIAL", at(actual,"trace","0","snapshot","currentState"));
 eq("IllegalStateException", at(actual,"trace","0","exception"));
 }
 @Test void job_000105_0() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R10_ATMWithdrawal\nnew\tMTAwMA==\tNTAw\nenterPin\tMTIzNA==\tMTIzNA==\n");
 eq(null, at(actual,"trace","0","exception"));
 eq("PIN_VERIFIED", at(actual,"trace","0","snapshot","cardState"));
 eq(0, at(actual,"trace","0","snapshot","pinAttempts"));
 eq(1000, at(actual,"trace","0","snapshot","balance"));
 eq(500, at(actual,"trace","0","snapshot","dailyLimitRemaining"));
 eq(null, at(actual,"trace","0","result","status"));
 eq(0, at(actual,"trace","0","result","dispensedAmount") == null ? 0 : at(actual,"trace","0","result","dispensedAmount"));
 }
 @Test void job_000105_1() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R10_ATMWithdrawal\nnew\tMTAwMA==\tNTAw\nenterPin\tMDAwMA==\tMTIzNA==\n");
 eq(null, at(actual,"trace","0","exception"));
 eq("INSERTED", at(actual,"trace","0","snapshot","cardState"));
 eq(1, at(actual,"trace","0","snapshot","pinAttempts"));
 eq(1000, at(actual,"trace","0","snapshot","balance"));
 eq(500, at(actual,"trace","0","snapshot","dailyLimitRemaining"));
 eq(null, at(actual,"trace","0","result","status"));
 eq(0, at(actual,"trace","0","result","dispensedAmount") == null ? 0 : at(actual,"trace","0","result","dispensedAmount"));
 }
 @Test void job_000105_2() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R10_ATMWithdrawal\nnew\tMTAwMA==\tNTAw\nrequestWithdrawal\tMTAw\n");
 eq(null, at(actual,"trace","0","exception"));
 eq("INSERTED", at(actual,"trace","0","snapshot","cardState"));
 eq(0, at(actual,"trace","0","snapshot","pinAttempts"));
 eq(1000, at(actual,"trace","0","snapshot","balance"));
 eq(500, at(actual,"trace","0","snapshot","dailyLimitRemaining"));
 eq("CARD_NOT_VERIFIED", at(actual,"trace","0","result","status"));
 eq(0, at(actual,"trace","0","result","dispensedAmount") == null ? 0 : at(actual,"trace","0","result","dispensedAmount"));
 }
 @Test void job_000105_3() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R10_ATMWithdrawal\nnew\tMTAwMA==\tNTAw\nenterPin\tMTIzNA==\tMTIzNA==\nrequestWithdrawal\tMTAw\n");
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
 eq(900, at(actual,"trace","1","snapshot","balance"));
 eq(400, at(actual,"trace","1","snapshot","dailyLimitRemaining"));
 eq("SUCCESS", at(actual,"trace","1","result","status"));
 eq(100, at(actual,"trace","1","result","dispensedAmount") == null ? 0 : at(actual,"trace","1","result","dispensedAmount"));
 }
 @Test void job_000105_4() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R10_ATMWithdrawal\nnew\tMTAwMA==\tMTAwMA==\nenterPin\tMTIzNA==\tMTIzNA==\nrequestWithdrawal\tNjAw\n");
 eq(null, at(actual,"trace","0","exception"));
 eq("PIN_VERIFIED", at(actual,"trace","0","snapshot","cardState"));
 eq(0, at(actual,"trace","0","snapshot","pinAttempts"));
 eq(1000, at(actual,"trace","0","snapshot","balance"));
 eq(1000, at(actual,"trace","0","snapshot","dailyLimitRemaining"));
 eq(null, at(actual,"trace","0","result","status"));
 eq(0, at(actual,"trace","0","result","dispensedAmount") == null ? 0 : at(actual,"trace","0","result","dispensedAmount"));
 eq(null, at(actual,"trace","1","exception"));
 eq("PIN_VERIFIED", at(actual,"trace","1","snapshot","cardState"));
 eq(0, at(actual,"trace","1","snapshot","pinAttempts"));
 eq(1000, at(actual,"trace","1","snapshot","balance"));
 eq(1000, at(actual,"trace","1","snapshot","dailyLimitRemaining"));
 eq("INVALID_AMOUNT", at(actual,"trace","1","result","status"));
 eq(0, at(actual,"trace","1","result","dispensedAmount") == null ? 0 : at(actual,"trace","1","result","dispensedAmount"));
 }
 @Test void job_000105_5() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R10_ATMWithdrawal\nnew\tMTAwMA==\tMTAwMA==\nenterPin\tMTIzNA==\tMTIzNA==\nrequestWithdrawal\tMTU=\n");
 eq(null, at(actual,"trace","0","exception"));
 eq("PIN_VERIFIED", at(actual,"trace","0","snapshot","cardState"));
 eq(0, at(actual,"trace","0","snapshot","pinAttempts"));
 eq(1000, at(actual,"trace","0","snapshot","balance"));
 eq(1000, at(actual,"trace","0","snapshot","dailyLimitRemaining"));
 eq(null, at(actual,"trace","0","result","status"));
 eq(0, at(actual,"trace","0","result","dispensedAmount") == null ? 0 : at(actual,"trace","0","result","dispensedAmount"));
 eq(null, at(actual,"trace","1","exception"));
 eq("PIN_VERIFIED", at(actual,"trace","1","snapshot","cardState"));
 eq(0, at(actual,"trace","1","snapshot","pinAttempts"));
 eq(1000, at(actual,"trace","1","snapshot","balance"));
 eq(1000, at(actual,"trace","1","snapshot","dailyLimitRemaining"));
 eq("INVALID_AMOUNT", at(actual,"trace","1","result","status"));
 eq(0, at(actual,"trace","1","result","dispensedAmount") == null ? 0 : at(actual,"trace","1","result","dispensedAmount"));
 }
 @Test void job_000105_6() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R10_ATMWithdrawal\nnew\tNTA=\tNTAw\nenterPin\tMTIzNA==\tMTIzNA==\nrequestWithdrawal\tMTAw\n");
 eq(null, at(actual,"trace","0","exception"));
 eq("PIN_VERIFIED", at(actual,"trace","0","snapshot","cardState"));
 eq(0, at(actual,"trace","0","snapshot","pinAttempts"));
 eq(50, at(actual,"trace","0","snapshot","balance"));
 eq(500, at(actual,"trace","0","snapshot","dailyLimitRemaining"));
 eq(null, at(actual,"trace","0","result","status"));
 eq(0, at(actual,"trace","0","result","dispensedAmount") == null ? 0 : at(actual,"trace","0","result","dispensedAmount"));
 eq(null, at(actual,"trace","1","exception"));
 eq("PIN_VERIFIED", at(actual,"trace","1","snapshot","cardState"));
 eq(0, at(actual,"trace","1","snapshot","pinAttempts"));
 eq(50, at(actual,"trace","1","snapshot","balance"));
 eq(500, at(actual,"trace","1","snapshot","dailyLimitRemaining"));
 eq("INSUFFICIENT_FUNDS", at(actual,"trace","1","result","status"));
 eq(0, at(actual,"trace","1","result","dispensedAmount") == null ? 0 : at(actual,"trace","1","result","dispensedAmount"));
 }
 @Test void job_000105_7() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R10_ATMWithdrawal\nnew\tMTAwMA==\tMTAw\nenterPin\tMTIzNA==\tMTIzNA==\nrequestWithdrawal\tMjAw\n");
 eq(null, at(actual,"trace","0","exception"));
 eq("PIN_VERIFIED", at(actual,"trace","0","snapshot","cardState"));
 eq(0, at(actual,"trace","0","snapshot","pinAttempts"));
 eq(1000, at(actual,"trace","0","snapshot","balance"));
 eq(100, at(actual,"trace","0","snapshot","dailyLimitRemaining"));
 eq(null, at(actual,"trace","0","result","status"));
 eq(0, at(actual,"trace","0","result","dispensedAmount") == null ? 0 : at(actual,"trace","0","result","dispensedAmount"));
 eq(null, at(actual,"trace","1","exception"));
 eq("PIN_VERIFIED", at(actual,"trace","1","snapshot","cardState"));
 eq(0, at(actual,"trace","1","snapshot","pinAttempts"));
 eq(1000, at(actual,"trace","1","snapshot","balance"));
 eq(100, at(actual,"trace","1","snapshot","dailyLimitRemaining"));
 eq("DAILY_LIMIT_EXCEEDED", at(actual,"trace","1","result","status"));
 eq(0, at(actual,"trace","1","result","dispensedAmount") == null ? 0 : at(actual,"trace","1","result","dispensedAmount"));
 }
 @Test void job_000108_0() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R02_PetAgeValidation\nnew\nvalidateBirthDate\tMjAyMC0wMS0wMQ==\tMjAyMy0wMS0wMQ==\n");
 eq(null, at(actual,"trace","0","exception"));
 }
 @Test void job_000108_1() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R02_PetAgeValidation\nnew\nvalidateBirthDate\t~\tMjAyMy0wMS0wMQ==\n");
 eq("IllegalArgumentException", at(actual,"trace","0","exception"));
 }
 @Test void job_000108_2() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R02_PetAgeValidation\nnew\nvalidateBirthDate\tMjAyNS0wMS0wMQ==\tMjAyMy0wMS0wMQ==\n");
 eq("IllegalArgumentException", at(actual,"trace","0","exception"));
 }
 @Test void job_000108_3() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R02_PetAgeValidation\nnew\nvalidateBirthDate\tMTk5MC0wMS0wMQ==\tMjAyMy0wMS0wMQ==\n");
 eq("IllegalArgumentException", at(actual,"trace","0","exception"));
 }
 @Test void job_000108_4() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R02_PetAgeValidation\nnew\nvalidateBirthDate\tMTk5My0wMS0wMQ==\tMjAyMy0wMS0wMQ==\n");
 eq(null, at(actual,"trace","0","exception"));
 }
 @Test void job_000111_1() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R11_EcommerceCheckout\nnew\tNQ==\npreparePayment\tNTA=\tMTAuMA==\tZmFsc2U=\t~\n");
 eq(null, at(actual,"trace","0","exception"));
 eq("CART", at(actual,"trace","0","snapshot","state"));
 eq(5, at(actual,"trace","0","snapshot","stock"));
 eq("OUT_OF_STOCK", at(actual,"trace","0","result","status"));
 eq(0.0, at(actual,"trace","0","result","finalPrice"));
 }
 @Test void job_000111_2() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R11_EcommerceCheckout\nnew\tMTA=\npreparePayment\tMA==\tMTAuMA==\tZmFsc2U=\t~\n");
 eq(null, at(actual,"trace","0","exception"));
 eq("CART", at(actual,"trace","0","snapshot","state"));
 eq(10, at(actual,"trace","0","snapshot","stock"));
 eq("INVALID_QUANTITY", at(actual,"trace","0","result","status"));
 eq(0.0, at(actual,"trace","0","result","finalPrice"));
 }
 @Test void job_000111_3() throws Exception {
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
 @Test void job_000114_0() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R09_SubscriptionLifecycle\nnew\tVFJJQUw=\nhandleEvent\tVVBHUkFERQ==\n");
 eq("ACTIVE", at(actual,"trace","0","snapshot","currentState"));
 eq(null, at(actual,"trace","0","exception"));
 }
 @Test void job_000114_1() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R09_SubscriptionLifecycle\nnew\tVFJJQUw=\nhandleEvent\tQ1lDTEVfRU5E\n");
 eq("EXPIRED", at(actual,"trace","0","snapshot","currentState"));
 eq(null, at(actual,"trace","0","exception"));
 }
 @Test void job_000114_3() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R09_SubscriptionLifecycle\nnew\tVFJJQUw=\nhandleEvent\tVVBHUkFERQ==\nhandleEvent\tUEFZTUVOVF9GQUlMUw==\nhandleEvent\tUEFZTUVOVF9SRUNPVkVSUw==\nhandleEvent\tVVBHUkFERQ==\nhandleEvent\tUEFZTUVOVF9GQUlMUw==\nhandleEvent\tR1JBQ0VfRVhDRUVERUQ=\n");
 eq("ACTIVE", at(actual,"trace","0","snapshot","currentState"));
 eq(null, at(actual,"trace","0","exception"));
 eq("PAST_DUE", at(actual,"trace","1","snapshot","currentState"));
 eq(null, at(actual,"trace","1","exception"));
 eq("ACTIVE", at(actual,"trace","2","snapshot","currentState"));
 eq(null, at(actual,"trace","2","exception"));
 eq("ACTIVE", at(actual,"trace","3","snapshot","currentState"));
 eq("IllegalStateException", at(actual,"trace","3","exception"));
 eq("PAST_DUE", at(actual,"trace","4","snapshot","currentState"));
 eq(null, at(actual,"trace","4","exception"));
 eq("EXPIRED", at(actual,"trace","5","snapshot","currentState"));
 eq(null, at(actual,"trace","5","exception"));
 }
 @Test void job_000115_0() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R04_CreditApproval\nnew\nevaluate\tNzUw\tMC4z\tNQ==\n");
 eq("APPROVED_TIER_1", at(actual,"trace","0","result","decision"));
 eq(4.5, at(actual,"trace","0","result","interestRate"));
 }
 @Test void job_000115_1() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R04_CreditApproval\nnew\nevaluate\tNzAw\tMC4z\tMg==\n");
 eq("APPROVED_TIER_2", at(actual,"trace","0","result","decision"));
 eq(6.5, at(actual,"trace","0","result","interestRate"));
 }
 @Test void job_000115_2() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R04_CreditApproval\nnew\nevaluate\tNjgw\tMC40\tMw==\n");
 eq("MANUAL_REVIEW", at(actual,"trace","0","result","decision"));
 eq(0, at(actual,"trace","0","result","interestRate"));
 }
 @Test void job_000115_3() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R04_CreditApproval\nnew\nevaluate\tNjAw\tMC4y\tMTA=\n");
 eq("REJECTED", at(actual,"trace","0","result","decision"));
 eq(0, at(actual,"trace","0","result","interestRate"));
 }
 @Test void job_000115_4() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R04_CreditApproval\nnew\nevaluate\tNzAw\tMC41\tMTA=\n");
 eq("REJECTED", at(actual,"trace","0","result","decision"));
 eq(0, at(actual,"trace","0","result","interestRate"));
 }
 @Test void job_000122_0() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R05_DiscountShipping\nnew\ncalculatePricing\tR09MRA==\tNTA=\t~\n");
 eq(20, at(actual,"trace","0","result","discountPercentage"));
 eq("FREE", at(actual,"trace","0","result","shippingType"));
 }
 @Test void job_000122_1() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R05_DiscountShipping\nnew\ncalculatePricing\tR09MRA==\tNDkuOTk=\t~\n");
 eq(15, at(actual,"trace","0","result","discountPercentage"));
 eq("STANDARD", at(actual,"trace","0","result","shippingType"));
 }
 @Test void job_000122_2() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R05_DiscountShipping\nnew\ncalculatePricing\tU0lMVkVS\tNzU=\t~\n");
 eq(10, at(actual,"trace","0","result","discountPercentage"));
 eq("FREE", at(actual,"trace","0","result","shippingType"));
 }
 @Test void job_000122_3() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R05_DiscountShipping\nnew\ncalculatePricing\tU0lMVkVS\tMTA=\tU0FWRTU=\n");
 eq(5, at(actual,"trace","0","result","discountPercentage"));
 eq("STANDARD", at(actual,"trace","0","result","shippingType"));
 }
 @Test void job_000122_4() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R05_DiscountShipping\nnew\ncalculatePricing\tQlJPTlpF\tMTAw\t~\n");
 eq(0, at(actual,"trace","0","result","discountPercentage"));
 eq("FREE", at(actual,"trace","0","result","shippingType"));
 }
 @Test void job_000122_5() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R05_DiscountShipping\nnew\ncalculatePricing\tQlJPTlpF\tNTA=\t~\n");
 eq(0, at(actual,"trace","0","result","discountPercentage"));
 eq("STANDARD", at(actual,"trace","0","result","shippingType"));
 }
 @Test void job_000127_0() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R10_ATMWithdrawal\nnew\tNTAw\tNTAw\nenterPin\tMTIzNA==\tMTIzNA==\nrequestWithdrawal\tMTAw\n");
 eq(null, at(actual,"trace","0","exception"));
 eq("PIN_VERIFIED", at(actual,"trace","0","snapshot","cardState"));
 eq(0, at(actual,"trace","0","snapshot","pinAttempts"));
 eq(500, at(actual,"trace","0","snapshot","balance"));
 eq(500, at(actual,"trace","0","snapshot","dailyLimitRemaining"));
 eq(null, at(actual,"trace","0","result","status"));
 eq(0, at(actual,"trace","0","result","dispensedAmount") == null ? 0 : at(actual,"trace","0","result","dispensedAmount"));
 eq(null, at(actual,"trace","1","exception"));
 eq("PIN_VERIFIED", at(actual,"trace","1","snapshot","cardState"));
 eq(0, at(actual,"trace","1","snapshot","pinAttempts"));
 eq(400, at(actual,"trace","1","snapshot","balance"));
 eq(400, at(actual,"trace","1","snapshot","dailyLimitRemaining"));
 eq("SUCCESS", at(actual,"trace","1","result","status"));
 eq(100, at(actual,"trace","1","result","dispensedAmount") == null ? 0 : at(actual,"trace","1","result","dispensedAmount"));
 }
 @Test void job_000127_1() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R10_ATMWithdrawal\nnew\tMTAw\tMTAw\nenterPin\tMDAwMA==\tMTIzNA==\nenterPin\tMDAwMA==\tMTIzNA==\nenterPin\tMDAwMA==\tMTIzNA==\n");
 eq(null, at(actual,"trace","0","exception"));
 eq("INSERTED", at(actual,"trace","0","snapshot","cardState"));
 eq(1, at(actual,"trace","0","snapshot","pinAttempts"));
 eq(100, at(actual,"trace","0","snapshot","balance"));
 eq(100, at(actual,"trace","0","snapshot","dailyLimitRemaining"));
 eq(null, at(actual,"trace","0","result","status"));
 eq(0, at(actual,"trace","0","result","dispensedAmount") == null ? 0 : at(actual,"trace","0","result","dispensedAmount"));
 eq(null, at(actual,"trace","1","exception"));
 eq("INSERTED", at(actual,"trace","1","snapshot","cardState"));
 eq(2, at(actual,"trace","1","snapshot","pinAttempts"));
 eq(100, at(actual,"trace","1","snapshot","balance"));
 eq(100, at(actual,"trace","1","snapshot","dailyLimitRemaining"));
 eq(null, at(actual,"trace","1","result","status"));
 eq(0, at(actual,"trace","1","result","dispensedAmount") == null ? 0 : at(actual,"trace","1","result","dispensedAmount"));
 eq(null, at(actual,"trace","2","exception"));
 eq("PIN_BLOCKED", at(actual,"trace","2","snapshot","cardState"));
 eq(3, at(actual,"trace","2","snapshot","pinAttempts"));
 eq(100, at(actual,"trace","2","snapshot","balance"));
 eq(100, at(actual,"trace","2","snapshot","dailyLimitRemaining"));
 eq(null, at(actual,"trace","2","result","status"));
 eq(0, at(actual,"trace","2","result","dispensedAmount") == null ? 0 : at(actual,"trace","2","result","dispensedAmount"));
 }
 @Test void job_000127_2() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R10_ATMWithdrawal\nnew\tNTA=\tNTAw\nenterPin\tMTIzNA==\tMTIzNA==\nrequestWithdrawal\tMTAw\n");
 eq(null, at(actual,"trace","0","exception"));
 eq("PIN_VERIFIED", at(actual,"trace","0","snapshot","cardState"));
 eq(0, at(actual,"trace","0","snapshot","pinAttempts"));
 eq(50, at(actual,"trace","0","snapshot","balance"));
 eq(500, at(actual,"trace","0","snapshot","dailyLimitRemaining"));
 eq(null, at(actual,"trace","0","result","status"));
 eq(0, at(actual,"trace","0","result","dispensedAmount") == null ? 0 : at(actual,"trace","0","result","dispensedAmount"));
 eq(null, at(actual,"trace","1","exception"));
 eq("PIN_VERIFIED", at(actual,"trace","1","snapshot","cardState"));
 eq(0, at(actual,"trace","1","snapshot","pinAttempts"));
 eq(50, at(actual,"trace","1","snapshot","balance"));
 eq(500, at(actual,"trace","1","snapshot","dailyLimitRemaining"));
 eq("INSUFFICIENT_FUNDS", at(actual,"trace","1","result","status"));
 eq(0, at(actual,"trace","1","result","dispensedAmount") == null ? 0 : at(actual,"trace","1","result","dispensedAmount"));
 }
 @Test void job_000127_3() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R10_ATMWithdrawal\nnew\tNTAw\tNTAw\nenterPin\tMTIzNA==\tMTIzNA==\nrequestWithdrawal\tMTU=\n");
 eq(null, at(actual,"trace","0","exception"));
 eq("PIN_VERIFIED", at(actual,"trace","0","snapshot","cardState"));
 eq(0, at(actual,"trace","0","snapshot","pinAttempts"));
 eq(500, at(actual,"trace","0","snapshot","balance"));
 eq(500, at(actual,"trace","0","snapshot","dailyLimitRemaining"));
 eq(null, at(actual,"trace","0","result","status"));
 eq(0, at(actual,"trace","0","result","dispensedAmount") == null ? 0 : at(actual,"trace","0","result","dispensedAmount"));
 eq(null, at(actual,"trace","1","exception"));
 eq("PIN_VERIFIED", at(actual,"trace","1","snapshot","cardState"));
 eq(0, at(actual,"trace","1","snapshot","pinAttempts"));
 eq(500, at(actual,"trace","1","snapshot","balance"));
 eq(500, at(actual,"trace","1","snapshot","dailyLimitRemaining"));
 eq("INVALID_AMOUNT", at(actual,"trace","1","result","status"));
 eq(0, at(actual,"trace","1","result","dispensedAmount") == null ? 0 : at(actual,"trace","1","result","dispensedAmount"));
 }
 @Test void job_000127_4() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R10_ATMWithdrawal\nnew\tNTAw\tNTA=\nenterPin\tMTIzNA==\tMTIzNA==\nrequestWithdrawal\tMTAw\n");
 eq(null, at(actual,"trace","0","exception"));
 eq("PIN_VERIFIED", at(actual,"trace","0","snapshot","cardState"));
 eq(0, at(actual,"trace","0","snapshot","pinAttempts"));
 eq(500, at(actual,"trace","0","snapshot","balance"));
 eq(50, at(actual,"trace","0","snapshot","dailyLimitRemaining"));
 eq(null, at(actual,"trace","0","result","status"));
 eq(0, at(actual,"trace","0","result","dispensedAmount") == null ? 0 : at(actual,"trace","0","result","dispensedAmount"));
 eq(null, at(actual,"trace","1","exception"));
 eq("PIN_VERIFIED", at(actual,"trace","1","snapshot","cardState"));
 eq(0, at(actual,"trace","1","snapshot","pinAttempts"));
 eq(500, at(actual,"trace","1","snapshot","balance"));
 eq(50, at(actual,"trace","1","snapshot","dailyLimitRemaining"));
 eq("DAILY_LIMIT_EXCEEDED", at(actual,"trace","1","result","status"));
 eq(0, at(actual,"trace","1","result","dispensedAmount") == null ? 0 : at(actual,"trace","1","result","dispensedAmount"));
 }
 @Test void job_000127_5() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R10_ATMWithdrawal\nnew\tNTAw\tNTAw\nrequestWithdrawal\tMTAw\n");
 eq(null, at(actual,"trace","0","exception"));
 eq("INSERTED", at(actual,"trace","0","snapshot","cardState"));
 eq(0, at(actual,"trace","0","snapshot","pinAttempts"));
 eq(500, at(actual,"trace","0","snapshot","balance"));
 eq(500, at(actual,"trace","0","snapshot","dailyLimitRemaining"));
 eq("CARD_NOT_VERIFIED", at(actual,"trace","0","result","status"));
 eq(0, at(actual,"trace","0","result","dispensedAmount") == null ? 0 : at(actual,"trace","0","result","dispensedAmount"));
 }
 @Test void job_000135_0() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R09_SubscriptionLifecycle\nnew\tVFJJQUw=\nhandleEvent\tVVBHUkFERQ==\n");
 eq("ACTIVE", at(actual,"trace","0","snapshot","currentState"));
 eq(null, at(actual,"trace","0","exception"));
 }
 @Test void job_000135_1() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R09_SubscriptionLifecycle\nnew\tVFJJQUw=\nhandleEvent\tQ1lDTEVfRU5E\n");
 eq("EXPIRED", at(actual,"trace","0","snapshot","currentState"));
 eq(null, at(actual,"trace","0","exception"));
 }
 @Test void job_000135_2() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R09_SubscriptionLifecycle\nnew\tVFJJQUw=\nhandleEvent\tVVBHUkFERQ==\nhandleEvent\tUEFZTUVOVF9GQUlMUw==\nhandleEvent\tUEFZTUVOVF9SRUNPVkVSUw==\n");
 eq("ACTIVE", at(actual,"trace","0","snapshot","currentState"));
 eq(null, at(actual,"trace","0","exception"));
 eq("PAST_DUE", at(actual,"trace","1","snapshot","currentState"));
 eq(null, at(actual,"trace","1","exception"));
 eq("ACTIVE", at(actual,"trace","2","snapshot","currentState"));
 eq(null, at(actual,"trace","2","exception"));
 }
 @Test void job_000135_3() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R09_SubscriptionLifecycle\nnew\tVFJJQUw=\nhandleEvent\tVVBHUkFERQ==\nhandleEvent\tVVNFUl9DQU5DRUw=\nhandleEvent\tUkVBQ1RJVkFURQ==\n");
 eq("ACTIVE", at(actual,"trace","0","snapshot","currentState"));
 eq(null, at(actual,"trace","0","exception"));
 eq("CANCELED", at(actual,"trace","1","snapshot","currentState"));
 eq(null, at(actual,"trace","1","exception"));
 eq("ACTIVE", at(actual,"trace","2","snapshot","currentState"));
 eq(null, at(actual,"trace","2","exception"));
 }
 @Test void job_000135_4() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R09_SubscriptionLifecycle\nnew\tVFJJQUw=\nhandleEvent\tVVBHUkFERQ==\nhandleEvent\tUEFZTUVOVF9GQUlMUw==\nhandleEvent\tR1JBQ0VfRVhDRUVERUQ=\n");
 eq("ACTIVE", at(actual,"trace","0","snapshot","currentState"));
 eq(null, at(actual,"trace","0","exception"));
 eq("PAST_DUE", at(actual,"trace","1","snapshot","currentState"));
 eq(null, at(actual,"trace","1","exception"));
 eq("EXPIRED", at(actual,"trace","2","snapshot","currentState"));
 eq(null, at(actual,"trace","2","exception"));
 }
 @Test void job_000135_5() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R09_SubscriptionLifecycle\nnew\tVFJJQUw=\nhandleEvent\tVVBHUkFERQ==\nhandleEvent\tVVNFUl9DQU5DRUw=\nhandleEvent\tQ1lDTEVfRU5E\n");
 eq("ACTIVE", at(actual,"trace","0","snapshot","currentState"));
 eq(null, at(actual,"trace","0","exception"));
 eq("CANCELED", at(actual,"trace","1","snapshot","currentState"));
 eq(null, at(actual,"trace","1","exception"));
 eq("EXPIRED", at(actual,"trace","2","snapshot","currentState"));
 eq(null, at(actual,"trace","2","exception"));
 }
 @Test void job_000135_6() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R09_SubscriptionLifecycle\nnew\tVFJJQUw=\nhandleEvent\tVVNFUl9DQU5DRUw=\n");
 eq("TRIAL", at(actual,"trace","0","snapshot","currentState"));
 eq("IllegalStateException", at(actual,"trace","0","exception"));
 }
 @Test void job_000137_0() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R07_OrderLifecycle\nnew\tQ1JFQVRFRA==\nhandleEvent\tUEFZ\n");
 eq("PAID", at(actual,"trace","0","snapshot","currentState"));
 eq(null, at(actual,"trace","0","exception"));
 }
 @Test void job_000137_1() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R07_OrderLifecycle\nnew\tQ1JFQVRFRA==\nhandleEvent\tQ0FOQ0VM\n");
 eq("CANCELLED", at(actual,"trace","0","snapshot","currentState"));
 eq(null, at(actual,"trace","0","exception"));
 }
 @Test void job_000137_2() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R07_OrderLifecycle\nnew\tQ1JFQVRFRA==\nhandleEvent\tUEFZ\nhandleEvent\tRlVMRklMTA==\n");
 eq("PAID", at(actual,"trace","0","snapshot","currentState"));
 eq(null, at(actual,"trace","0","exception"));
 eq("FULFILLED", at(actual,"trace","1","snapshot","currentState"));
 eq(null, at(actual,"trace","1","exception"));
 }
 @Test void job_000137_3() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R07_OrderLifecycle\nnew\tQ1JFQVRFRA==\nhandleEvent\tUEFZ\nhandleEvent\tQ0FOQ0VM\n");
 eq("PAID", at(actual,"trace","0","snapshot","currentState"));
 eq(null, at(actual,"trace","0","exception"));
 eq("REFUNDED", at(actual,"trace","1","snapshot","currentState"));
 eq(null, at(actual,"trace","1","exception"));
 }
 @Test void job_000137_4() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R07_OrderLifecycle\nnew\tQ1JFQVRFRA==\nhandleEvent\tRlVMRklMTA==\n");
 eq("CREATED", at(actual,"trace","0","snapshot","currentState"));
 eq("IllegalStateException", at(actual,"trace","0","exception"));
 }
 @Test void job_000137_5() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R07_OrderLifecycle\nnew\tQ1JFQVRFRA==\nhandleEvent\tQ0FOQ0VM\nhandleEvent\tUEFZ\n");
 eq("CANCELLED", at(actual,"trace","0","snapshot","currentState"));
 eq(null, at(actual,"trace","0","exception"));
 eq("CANCELLED", at(actual,"trace","1","snapshot","currentState"));
 eq("IllegalStateException", at(actual,"trace","1","exception"));
 }
 @Test void job_000138_0() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R06_InsurancePremium\nnew\nassessRisk\tMzA=\tMTUw\tZmFsc2U=\tdHJ1ZQ==\n");
 eq("DECLINED", at(actual,"trace","0","result","category"));
 eq(0, at(actual,"trace","0","result","surchargePercent"));
 }
 @Test void job_000138_1() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R06_InsurancePremium\nnew\nassessRisk\tMjA=\tMjUw\tZmFsc2U=\tZmFsc2U=\n");
 eq("HIGH", at(actual,"trace","0","result","category"));
 eq(50, at(actual,"trace","0","result","surchargePercent"));
 }
 @Test void job_000138_2() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R06_InsurancePremium\nnew\nassessRisk\tMjA=\tMTAw\tZmFsc2U=\tZmFsc2U=\n");
 eq("MODERATE", at(actual,"trace","0","result","category"));
 eq(20, at(actual,"trace","0","result","surchargePercent"));
 }
 @Test void job_000138_3() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R06_InsurancePremium\nnew\nassessRisk\tNDA=\tMTUw\tdHJ1ZQ==\tZmFsc2U=\n");
 eq("MODERATE", at(actual,"trace","0","result","category"));
 eq(25, at(actual,"trace","0","result","surchargePercent"));
 }
 @Test void job_000138_4() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R06_InsurancePremium\nnew\nassessRisk\tNDA=\tMTUw\tZmFsc2U=\tZmFsc2U=\n");
 eq("STANDARD", at(actual,"trace","0","result","category"));
 eq(0, at(actual,"trace","0","result","surchargePercent"));
 }
 @Test void job_000139_0() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R12_FlightReservation\nnew\tMTA=\nbook\tMQ==\tRUNPTk9NWQ==\tZmFsc2U=\tMTA=\n");
 eq(null, at(actual,"trace","0","exception"));
 eq("CONFIRMED", at(actual,"trace","0","snapshot","status"));
 eq(9, at(actual,"trace","0","snapshot","availableSeats"));
 eq("SUCCESS", at(actual,"trace","0","result","outcome"));
 eq(200.0, at(actual,"trace","0","result","chargedPrice"));
 }
 @Test void job_000139_2() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R12_FlightReservation\nnew\tMg==\nbook\tNQ==\tRklSU1Q=\tZmFsc2U=\tMzA=\n");
 eq(null, at(actual,"trace","0","exception"));
 eq("HOLD", at(actual,"trace","0","snapshot","status"));
 eq(2, at(actual,"trace","0","snapshot","availableSeats"));
 eq("FLIGHT_FULL", at(actual,"trace","0","result","outcome"));
 eq(0.0, at(actual,"trace","0","result","chargedPrice"));
 }
 @Test void job_000139_3() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R12_FlightReservation\nnew\tMTA=\nbook\tMQ==\tRUNPTk9NWQ==\tZmFsc2U=\tNQ==\ncheckIn\n");
 eq(null, at(actual,"trace","0","exception"));
 eq("CONFIRMED", at(actual,"trace","0","snapshot","status"));
 eq(9, at(actual,"trace","0","snapshot","availableSeats"));
 eq("SUCCESS", at(actual,"trace","0","result","outcome"));
 eq(200.0, at(actual,"trace","0","result","chargedPrice"));
 eq(null, at(actual,"trace","1","exception"));
 eq("CHECKED_IN", at(actual,"trace","1","snapshot","status"));
 eq(9, at(actual,"trace","1","snapshot","availableSeats"));
 eq("SUCCESS", at(actual,"trace","1","result","outcome"));
 eq(0.0, at(actual,"trace","1","result","chargedPrice"));
 }
 @Test void job_000139_4() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R12_FlightReservation\nnew\tMTA=\nbook\tMg==\tRUNPTk9NWQ==\tZmFsc2U=\tNQ==\ncancel\tOA==\tMg==\n");
 eq(null, at(actual,"trace","0","exception"));
 eq("CONFIRMED", at(actual,"trace","0","snapshot","status"));
 eq(8, at(actual,"trace","0","snapshot","availableSeats"));
 eq("SUCCESS", at(actual,"trace","0","result","outcome"));
 eq(400.0, at(actual,"trace","0","result","chargedPrice"));
 eq(null, at(actual,"trace","1","exception"));
 eq("CANCELLED", at(actual,"trace","1","snapshot","status"));
 eq(10, at(actual,"trace","1","snapshot","availableSeats"));
 eq("CANCELLED_WITH_REFUND", at(actual,"trace","1","result","outcome"));
 eq(0.0, at(actual,"trace","1","result","chargedPrice"));
 }
 @Test void job_000139_5() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R12_FlightReservation\nnew\tMTA=\nbook\tMQ==\tRUNPTk9NWQ==\tZmFsc2U=\tNQ==\ncancel\tMw==\tMQ==\n");
 eq(null, at(actual,"trace","0","exception"));
 eq("CONFIRMED", at(actual,"trace","0","snapshot","status"));
 eq(9, at(actual,"trace","0","snapshot","availableSeats"));
 eq("SUCCESS", at(actual,"trace","0","result","outcome"));
 eq(200.0, at(actual,"trace","0","result","chargedPrice"));
 eq(null, at(actual,"trace","1","exception"));
 eq("CANCELLED", at(actual,"trace","1","snapshot","status"));
 eq(10, at(actual,"trace","1","snapshot","availableSeats"));
 eq("CANCELLED_NO_REFUND", at(actual,"trace","1","result","outcome"));
 eq(0.0, at(actual,"trace","1","result","chargedPrice"));
 }
 @Test void job_000145_0() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R02_PetAgeValidation\nnew\nvalidateBirthDate\tMjAyMC0wMS0wMQ==\tMjAyNC0wMS0wMQ==\n");
 eq(null, at(actual,"trace","0","exception"));
 }
 @Test void job_000145_1() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R02_PetAgeValidation\nnew\nvalidateBirthDate\t~\tMjAyNC0wMS0wMQ==\n");
 eq("IllegalArgumentException", at(actual,"trace","0","exception"));
 }
 @Test void job_000145_2() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R02_PetAgeValidation\nnew\nvalidateBirthDate\tMjAyNS0wMS0wMQ==\tMjAyNC0wMS0wMQ==\n");
 eq("IllegalArgumentException", at(actual,"trace","0","exception"));
 }
 @Test void job_000145_3() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R02_PetAgeValidation\nnew\nvalidateBirthDate\tMTk5MC0wMS0wMQ==\tMjAyNC0wMS0wMQ==\n");
 eq("IllegalArgumentException", at(actual,"trace","0","exception"));
 }
 @Test void job_000145_4() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R02_PetAgeValidation\nnew\nvalidateBirthDate\tMTk5NC0wMS0wMQ==\tMjAyNC0wMS0wMQ==\n");
 eq(null, at(actual,"trace","0","exception"));
 }
 @Test void job_000147_0() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R01_Pagination\nnew\nresolvePagination\t~\t~\n");
 eq(null, at(actual,"trace","0","exception"));
 }
 @Test void job_000147_1() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R01_Pagination\nnew\nresolvePagination\tMg==\tNTA=\n");
 eq(null, at(actual,"trace","0","exception"));
 }
 @Test void job_000147_2() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R01_Pagination\nnew\nresolvePagination\tLTE=\tMjA=\n");
 eq("IllegalArgumentException", at(actual,"trace","0","exception"));
 }
 @Test void job_000147_3() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R01_Pagination\nnew\nresolvePagination\tMA==\tMA==\n");
 eq("IllegalArgumentException", at(actual,"trace","0","exception"));
 }
 @Test void job_000147_4() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R01_Pagination\nnew\nresolvePagination\tMA==\tMTAx\n");
 eq("IllegalArgumentException", at(actual,"trace","0","exception"));
 }
 @Test void job_000150_0() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R09_SubscriptionLifecycle\nnew\tVFJJQUw=\nhandleEvent\tVVBHUkFERQ==\n");
 eq("ACTIVE", at(actual,"trace","0","snapshot","currentState"));
 eq(null, at(actual,"trace","0","exception"));
 }
 @Test void job_000150_1() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R09_SubscriptionLifecycle\nnew\tVFJJQUw=\nhandleEvent\tQ1lDTEVfRU5E\n");
 eq("EXPIRED", at(actual,"trace","0","snapshot","currentState"));
 eq(null, at(actual,"trace","0","exception"));
 }
 @Test void job_000150_2() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R09_SubscriptionLifecycle\nnew\tVFJJQUw=\nhandleEvent\tVVBHUkFERQ==\nhandleEvent\tUEFZTUVOVF9GQUlMUw==\nhandleEvent\tUEFZTUVOVF9SRUNPVkVSUw==\n");
 eq("ACTIVE", at(actual,"trace","0","snapshot","currentState"));
 eq(null, at(actual,"trace","0","exception"));
 eq("PAST_DUE", at(actual,"trace","1","snapshot","currentState"));
 eq(null, at(actual,"trace","1","exception"));
 eq("ACTIVE", at(actual,"trace","2","snapshot","currentState"));
 eq(null, at(actual,"trace","2","exception"));
 }
 @Test void job_000150_3() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R09_SubscriptionLifecycle\nnew\tVFJJQUw=\nhandleEvent\tVVBHUkFERQ==\nhandleEvent\tVVNFUl9DQU5DRUw=\nhandleEvent\tUkVBQ1RJVkFURQ==\n");
 eq("ACTIVE", at(actual,"trace","0","snapshot","currentState"));
 eq(null, at(actual,"trace","0","exception"));
 eq("CANCELED", at(actual,"trace","1","snapshot","currentState"));
 eq(null, at(actual,"trace","1","exception"));
 eq("ACTIVE", at(actual,"trace","2","snapshot","currentState"));
 eq(null, at(actual,"trace","2","exception"));
 }
 @Test void job_000150_4() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R09_SubscriptionLifecycle\nnew\tVFJJQUw=\nhandleEvent\tVVBHUkFERQ==\nhandleEvent\tUEFZTUVOVF9GQUlMUw==\nhandleEvent\tR1JBQ0VfRVhDRUVERUQ=\n");
 eq("ACTIVE", at(actual,"trace","0","snapshot","currentState"));
 eq(null, at(actual,"trace","0","exception"));
 eq("PAST_DUE", at(actual,"trace","1","snapshot","currentState"));
 eq(null, at(actual,"trace","1","exception"));
 eq("EXPIRED", at(actual,"trace","2","snapshot","currentState"));
 eq(null, at(actual,"trace","2","exception"));
 }
 @Test void job_000150_5() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R09_SubscriptionLifecycle\nnew\tVFJJQUw=\nhandleEvent\tVVBHUkFERQ==\nhandleEvent\tVVNFUl9DQU5DRUw=\nhandleEvent\tQ1lDTEVfRU5E\n");
 eq("ACTIVE", at(actual,"trace","0","snapshot","currentState"));
 eq(null, at(actual,"trace","0","exception"));
 eq("CANCELED", at(actual,"trace","1","snapshot","currentState"));
 eq(null, at(actual,"trace","1","exception"));
 eq("EXPIRED", at(actual,"trace","2","snapshot","currentState"));
 eq(null, at(actual,"trace","2","exception"));
 }
 @Test void job_000150_6() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R09_SubscriptionLifecycle\nnew\tVFJJQUw=\nhandleEvent\tUEFZTUVOVF9GQUlMUw==\n");
 eq("TRIAL", at(actual,"trace","0","snapshot","currentState"));
 eq("IllegalStateException", at(actual,"trace","0","exception"));
 }
 @Test void job_000151_0() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R03_PhoneValidation\nnew\nvalidatePhoneNumber\tMTIzNDU2Nzg5MA==\n");
 eq(null, at(actual,"trace","0","exception"));
 }
 @Test void job_000151_1() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R03_PhoneValidation\nnew\nvalidatePhoneNumber\tMTIzNDU2Nzg5MDE=\n");
 eq(null, at(actual,"trace","0","exception"));
 }
 @Test void job_000151_2() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R03_PhoneValidation\nnew\nvalidatePhoneNumber\tMTIzNDU2Nzg5\n");
 eq("IllegalArgumentException", at(actual,"trace","0","exception"));
 }
 @Test void job_000151_3() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R03_PhoneValidation\nnew\nvalidatePhoneNumber\tMTIzNDU2Nzg5MDEy\n");
 eq("IllegalArgumentException", at(actual,"trace","0","exception"));
 }
 @Test void job_000151_4() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R03_PhoneValidation\nnew\nvalidatePhoneNumber\tMTIzNDU2Nzg5YQ==\n");
 eq("IllegalArgumentException", at(actual,"trace","0","exception"));
 }
 @Test void job_000151_5() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R03_PhoneValidation\nnew\nvalidatePhoneNumber\t~\n");
 eq("IllegalArgumentException", at(actual,"trace","0","exception"));
 }
 @Test void job_000151_6() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R03_PhoneValidation\nnew\nvalidatePhoneNumber\t\n");
 eq("IllegalArgumentException", at(actual,"trace","0","exception"));
 }
 @Test void job_000155_0() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R06_InsurancePremium\nnew\nassessRisk\tMjA=\tMTAw\tZmFsc2U=\tdHJ1ZQ==\n");
 eq("DECLINED", at(actual,"trace","0","result","category"));
 eq(0, at(actual,"trace","0","result","surchargePercent"));
 }
 @Test void job_000155_1() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R06_InsurancePremium\nnew\nassessRisk\tMjA=\tMjUw\tZmFsc2U=\tZmFsc2U=\n");
 eq("HIGH", at(actual,"trace","0","result","category"));
 eq(50, at(actual,"trace","0","result","surchargePercent"));
 }
 @Test void job_000155_2() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R06_InsurancePremium\nnew\nassessRisk\tMjA=\tMTUw\tZmFsc2U=\tZmFsc2U=\n");
 eq("MODERATE", at(actual,"trace","0","result","category"));
 eq(20, at(actual,"trace","0","result","surchargePercent"));
 }
 @Test void job_000155_3() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R06_InsurancePremium\nnew\nassessRisk\tMzA=\tMTUw\tdHJ1ZQ==\tZmFsc2U=\n");
 eq("MODERATE", at(actual,"trace","0","result","category"));
 eq(25, at(actual,"trace","0","result","surchargePercent"));
 }
 @Test void job_000155_4() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R06_InsurancePremium\nnew\nassessRisk\tNDA=\tMjAw\tZmFsc2U=\tZmFsc2U=\n");
 eq("STANDARD", at(actual,"trace","0","result","category"));
 eq(0, at(actual,"trace","0","result","surchargePercent"));
 }
 @Test void job_000159_0() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R08_AccountLockout\nnew\nhandleEvent\tTE9HSU5fU1VDQ0VTUw==\n");
 eq("ACTIVE", at(actual,"trace","0","snapshot","currentState"));
 eq(0, at(actual,"trace","0","snapshot","consecutiveFailedAttempts"));
 eq(null, at(actual,"trace","0","exception"));
 }
 @Test void job_000159_1() throws Exception {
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
 @Test void job_000159_2() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R08_AccountLockout\nnew\nhandleEvent\tUkVRVUlSRV9SRVNFVA==\nhandleEvent\tUkVTRVRfU1VDQ0VTUw==\n");
 eq("PASSWORD_RESET_REQUIRED", at(actual,"trace","0","snapshot","currentState"));
 eq(0, at(actual,"trace","0","snapshot","consecutiveFailedAttempts"));
 eq(null, at(actual,"trace","0","exception"));
 eq("ACTIVE", at(actual,"trace","1","snapshot","currentState"));
 eq(0, at(actual,"trace","1","snapshot","consecutiveFailedAttempts"));
 eq(null, at(actual,"trace","1","exception"));
 }
 @Test void job_000159_3() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R08_AccountLockout\nnew\nhandleEvent\tQURNSU5fU1VTUEVORA==\n");
 eq("SUSPENDED", at(actual,"trace","0","snapshot","currentState"));
 eq(0, at(actual,"trace","0","snapshot","consecutiveFailedAttempts"));
 eq(null, at(actual,"trace","0","exception"));
 }
 @Test void job_000159_4() throws Exception {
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
 @Test void job_000159_5() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R08_AccountLockout\nnew\nhandleEvent\tTE9HSU5fRkFJTFVSRQ==\nhandleEvent\tTE9HSU5fRkFJTFVSRQ==\nhandleEvent\tTE9HSU5fRkFJTFVSRQ==\nhandleEvent\tTE9HSU5fRkFJTFVSRQ==\n");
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
 }
 @Test void job_000172_0() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R02_PetAgeValidation\nnew\nvalidateBirthDate\tMjAyMC0wMS0wMQ==\tMjAyMy0wMS0wMQ==\n");
 eq(null, at(actual,"trace","0","exception"));
 }
 @Test void job_000172_1() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R02_PetAgeValidation\nnew\nvalidateBirthDate\t~\tMjAyMy0wMS0wMQ==\n");
 eq("IllegalArgumentException", at(actual,"trace","0","exception"));
 }
 @Test void job_000172_2() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R02_PetAgeValidation\nnew\nvalidateBirthDate\tMjAyNS0wMS0wMQ==\tMjAyMy0wMS0wMQ==\n");
 eq("IllegalArgumentException", at(actual,"trace","0","exception"));
 }
 @Test void job_000172_3() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R02_PetAgeValidation\nnew\nvalidateBirthDate\tMTk5MC0wMS0wMQ==\tMjAyMy0wMS0wMQ==\n");
 eq("IllegalArgumentException", at(actual,"trace","0","exception"));
 }
 @Test void job_000172_4() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R02_PetAgeValidation\nnew\nvalidateBirthDate\tMTk5My0wMS0wMQ==\tMjAyMy0wMS0wMQ==\n");
 eq(null, at(actual,"trace","0","exception"));
 }
 @Test void job_000176_0() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R03_PhoneValidation\nnew\nvalidatePhoneNumber\tMTIzNDU2Nzg5MA==\n");
 eq(null, at(actual,"trace","0","exception"));
 }
 @Test void job_000176_1() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R03_PhoneValidation\nnew\nvalidatePhoneNumber\tMTIzNDU2Nzg5MDE=\n");
 eq(null, at(actual,"trace","0","exception"));
 }
 @Test void job_000176_2() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R03_PhoneValidation\nnew\nvalidatePhoneNumber\tMTIzNDU2Nzg5\n");
 eq("IllegalArgumentException", at(actual,"trace","0","exception"));
 }
 @Test void job_000176_3() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R03_PhoneValidation\nnew\nvalidatePhoneNumber\tMTIzNDU2Nzg5MDEy\n");
 eq("IllegalArgumentException", at(actual,"trace","0","exception"));
 }
 @Test void job_000176_4() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R03_PhoneValidation\nnew\nvalidatePhoneNumber\tMTIzNDVhYmNkZQ==\n");
 eq("IllegalArgumentException", at(actual,"trace","0","exception"));
 }
 @Test void job_000176_5() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R03_PhoneValidation\nnew\nvalidatePhoneNumber\t\n");
 eq("IllegalArgumentException", at(actual,"trace","0","exception"));
 }
 @Test void job_000176_6() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R03_PhoneValidation\nnew\nvalidatePhoneNumber\t~\n");
 eq("IllegalArgumentException", at(actual,"trace","0","exception"));
 }
 @Test void job_000184_0() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R06_InsurancePremium\nnew\nassessRisk\tMjA=\tMTAw\tZmFsc2U=\tdHJ1ZQ==\n");
 eq("DECLINED", at(actual,"trace","0","result","category"));
 eq(0, at(actual,"trace","0","result","surchargePercent"));
 }
 @Test void job_000184_1() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R06_InsurancePremium\nnew\nassessRisk\tMjA=\tMjUw\tZmFsc2U=\tZmFsc2U=\n");
 eq("HIGH", at(actual,"trace","0","result","category"));
 eq(50, at(actual,"trace","0","result","surchargePercent"));
 }
 @Test void job_000184_2() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R06_InsurancePremium\nnew\nassessRisk\tMjA=\tMTUw\tZmFsc2U=\tZmFsc2U=\n");
 eq("MODERATE", at(actual,"trace","0","result","category"));
 eq(20, at(actual,"trace","0","result","surchargePercent"));
 }
 @Test void job_000184_3() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R06_InsurancePremium\nnew\nassessRisk\tMzA=\tMTUw\tdHJ1ZQ==\tZmFsc2U=\n");
 eq("MODERATE", at(actual,"trace","0","result","category"));
 eq(25, at(actual,"trace","0","result","surchargePercent"));
 }
 @Test void job_000184_4() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R06_InsurancePremium\nnew\nassessRisk\tNDA=\tMTUw\tZmFsc2U=\tZmFsc2U=\n");
 eq("STANDARD", at(actual,"trace","0","result","category"));
 eq(0, at(actual,"trace","0","result","surchargePercent"));
 }
 @Test void job_000189_0() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R03_PhoneValidation\nnew\nvalidatePhoneNumber\tMTIzNDU2Nzg5MA==\n");
 eq(null, at(actual,"trace","0","exception"));
 }
 @Test void job_000189_1() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R03_PhoneValidation\nnew\nvalidatePhoneNumber\tMTIzNDU2Nzg5MDE=\n");
 eq(null, at(actual,"trace","0","exception"));
 }
 @Test void job_000189_2() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R03_PhoneValidation\nnew\nvalidatePhoneNumber\tMTIzNDU2Nzg5\n");
 eq("IllegalArgumentException", at(actual,"trace","0","exception"));
 }
 @Test void job_000189_3() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R03_PhoneValidation\nnew\nvalidatePhoneNumber\tMTIzNDU2Nzg5MDEy\n");
 eq("IllegalArgumentException", at(actual,"trace","0","exception"));
 }
 @Test void job_000189_4() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R03_PhoneValidation\nnew\nvalidatePhoneNumber\tMTIzNDVhYmM5MA==\n");
 eq("IllegalArgumentException", at(actual,"trace","0","exception"));
 }
 @Test void job_000189_5() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R03_PhoneValidation\nnew\nvalidatePhoneNumber\t\n");
 eq("IllegalArgumentException", at(actual,"trace","0","exception"));
 }
 @Test void job_000189_6() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R03_PhoneValidation\nnew\nvalidatePhoneNumber\t~\n");
 eq("IllegalArgumentException", at(actual,"trace","0","exception"));
 }
 @Test void job_000192_0() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R07_OrderLifecycle\nnew\tQ1JFQVRFRA==\nhandleEvent\tUEFZ\nhandleEvent\tRlVMRklMTA==\n");
 eq("PAID", at(actual,"trace","0","snapshot","currentState"));
 eq(null, at(actual,"trace","0","exception"));
 eq("FULFILLED", at(actual,"trace","1","snapshot","currentState"));
 eq(null, at(actual,"trace","1","exception"));
 }
 @Test void job_000192_1() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R07_OrderLifecycle\nnew\tQ1JFQVRFRA==\nhandleEvent\tQ0FOQ0VM\n");
 eq("CANCELLED", at(actual,"trace","0","snapshot","currentState"));
 eq(null, at(actual,"trace","0","exception"));
 }
 @Test void job_000192_2() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R07_OrderLifecycle\nnew\tQ1JFQVRFRA==\nhandleEvent\tUEFZ\nhandleEvent\tQ0FOQ0VM\n");
 eq("PAID", at(actual,"trace","0","snapshot","currentState"));
 eq(null, at(actual,"trace","0","exception"));
 eq("REFUNDED", at(actual,"trace","1","snapshot","currentState"));
 eq(null, at(actual,"trace","1","exception"));
 }
 @Test void job_000192_3() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R07_OrderLifecycle\nnew\tQ1JFQVRFRA==\nhandleEvent\tRlVMRklMTA==\n");
 eq("CREATED", at(actual,"trace","0","snapshot","currentState"));
 eq("IllegalStateException", at(actual,"trace","0","exception"));
 }
 @Test void job_000192_4() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R07_OrderLifecycle\nnew\tQ1JFQVRFRA==\nhandleEvent\tQ0FOQ0VM\nhandleEvent\tUEFZ\n");
 eq("CANCELLED", at(actual,"trace","0","snapshot","currentState"));
 eq(null, at(actual,"trace","0","exception"));
 eq("CANCELLED", at(actual,"trace","1","snapshot","currentState"));
 eq("IllegalStateException", at(actual,"trace","1","exception"));
 }
 @Test void job_000194_1() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R11_EcommerceCheckout\nnew\tMTA=\npreparePayment\tNTA=\tMTAuMA==\tZmFsc2U=\t~\n");
 eq(null, at(actual,"trace","0","exception"));
 eq("CART", at(actual,"trace","0","snapshot","state"));
 eq(10, at(actual,"trace","0","snapshot","stock"));
 eq("OUT_OF_STOCK", at(actual,"trace","0","result","status"));
 eq(0.0, at(actual,"trace","0","result","finalPrice"));
 }
 @Test void job_000194_2() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R11_EcommerceCheckout\nnew\tMTA=\npreparePayment\tMA==\tMTAuMA==\tZmFsc2U=\t~\n");
 eq(null, at(actual,"trace","0","exception"));
 eq("CART", at(actual,"trace","0","snapshot","state"));
 eq(10, at(actual,"trace","0","snapshot","stock"));
 eq("INVALID_QUANTITY", at(actual,"trace","0","result","status"));
 eq(0.0, at(actual,"trace","0","result","finalPrice"));
 }
 @Test void job_000194_3() throws Exception {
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
 @Test void job_000196_0() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R01_Pagination\nnew\nresolvePagination\t~\t~\n");
 eq(null, at(actual,"trace","0","exception"));
 }
 @Test void job_000196_1() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R01_Pagination\nnew\nresolvePagination\tMg==\tNTA=\n");
 eq(null, at(actual,"trace","0","exception"));
 }
 @Test void job_000196_2() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R01_Pagination\nnew\nresolvePagination\tLTE=\tMjA=\n");
 eq("IllegalArgumentException", at(actual,"trace","0","exception"));
 }
 @Test void job_000196_3() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R01_Pagination\nnew\nresolvePagination\tMA==\tMA==\n");
 eq("IllegalArgumentException", at(actual,"trace","0","exception"));
 }
 @Test void job_000196_4() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R01_Pagination\nnew\nresolvePagination\tMA==\tMTAx\n");
 eq("IllegalArgumentException", at(actual,"trace","0","exception"));
 }
 @Test void job_000198_0() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R05_DiscountShipping\nnew\ncalculatePricing\tR09MRA==\tNjA=\t~\n");
 eq(20, at(actual,"trace","0","result","discountPercentage"));
 eq("FREE", at(actual,"trace","0","result","shippingType"));
 }
 @Test void job_000198_1() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R05_DiscountShipping\nnew\ncalculatePricing\tR09MRA==\tNDA=\t~\n");
 eq(15, at(actual,"trace","0","result","discountPercentage"));
 eq("STANDARD", at(actual,"trace","0","result","shippingType"));
 }
 @Test void job_000198_2() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R05_DiscountShipping\nnew\ncalculatePricing\tU0lMVkVS\tODA=\t~\n");
 eq(10, at(actual,"trace","0","result","discountPercentage"));
 eq("FREE", at(actual,"trace","0","result","shippingType"));
 }
 @Test void job_000198_3() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R05_DiscountShipping\nnew\ncalculatePricing\tU0lMVkVS\tMzA=\tU0FWRTU=\n");
 eq(5, at(actual,"trace","0","result","discountPercentage"));
 eq("STANDARD", at(actual,"trace","0","result","shippingType"));
 }
 @Test void job_000198_4() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R05_DiscountShipping\nnew\ncalculatePricing\tQlJPTlpF\tMTUw\t~\n");
 eq(0, at(actual,"trace","0","result","discountPercentage"));
 eq("FREE", at(actual,"trace","0","result","shippingType"));
 }
 @Test void job_000198_5() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R05_DiscountShipping\nnew\ncalculatePricing\tQlJPTlpF\tMjA=\t~\n");
 eq(0, at(actual,"trace","0","result","discountPercentage"));
 eq("STANDARD", at(actual,"trace","0","result","shippingType"));
 }
 @Test void job_000206_0() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R12_FlightReservation\nnew\tMTA=\nbook\tMg==\tRUNPTk9NWQ==\tZmFsc2U=\tMTA=\n");
 eq(null, at(actual,"trace","0","exception"));
 eq("CONFIRMED", at(actual,"trace","0","snapshot","status"));
 eq(8, at(actual,"trace","0","snapshot","availableSeats"));
 eq("SUCCESS", at(actual,"trace","0","result","outcome"));
 eq(400.0, at(actual,"trace","0","result","chargedPrice"));
 }
 @Test void job_000206_1() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R12_FlightReservation\nnew\tMg==\nbook\tNQ==\tRklSU1Q=\tZmFsc2U=\tMjA=\n");
 eq(null, at(actual,"trace","0","exception"));
 eq("HOLD", at(actual,"trace","0","snapshot","status"));
 eq(2, at(actual,"trace","0","snapshot","availableSeats"));
 eq("FLIGHT_FULL", at(actual,"trace","0","result","outcome"));
 eq(0.0, at(actual,"trace","0","result","chargedPrice"));
 }
 @Test void job_000206_3() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R12_FlightReservation\nnew\tNQ==\nbook\tMQ==\tRUNPTk9NWQ==\tZmFsc2U=\tNQ==\ncancel\tOA==\tMQ==\n");
 eq(null, at(actual,"trace","0","exception"));
 eq("CONFIRMED", at(actual,"trace","0","snapshot","status"));
 eq(4, at(actual,"trace","0","snapshot","availableSeats"));
 eq("SUCCESS", at(actual,"trace","0","result","outcome"));
 eq(200.0, at(actual,"trace","0","result","chargedPrice"));
 eq(null, at(actual,"trace","1","exception"));
 eq("CANCELLED", at(actual,"trace","1","snapshot","status"));
 eq(5, at(actual,"trace","1","snapshot","availableSeats"));
 eq("CANCELLED_WITH_REFUND", at(actual,"trace","1","result","outcome"));
 eq(0.0, at(actual,"trace","1","result","chargedPrice"));
 }
 @Test void job_000206_4() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R12_FlightReservation\nnew\tNQ==\nbook\tMQ==\tRUNPTk9NWQ==\tZmFsc2U=\tNQ==\ncancel\tMw==\tMQ==\n");
 eq(null, at(actual,"trace","0","exception"));
 eq("CONFIRMED", at(actual,"trace","0","snapshot","status"));
 eq(4, at(actual,"trace","0","snapshot","availableSeats"));
 eq("SUCCESS", at(actual,"trace","0","result","outcome"));
 eq(200.0, at(actual,"trace","0","result","chargedPrice"));
 eq(null, at(actual,"trace","1","exception"));
 eq("CANCELLED", at(actual,"trace","1","snapshot","status"));
 eq(5, at(actual,"trace","1","snapshot","availableSeats"));
 eq("CANCELLED_NO_REFUND", at(actual,"trace","1","result","outcome"));
 eq(0.0, at(actual,"trace","1","result","chargedPrice"));
 }
 @Test void job_000210_0() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R04_CreditApproval\nnew\nevaluate\tNzUw\tMC4z\tNQ==\n");
 eq("APPROVED_TIER_1", at(actual,"trace","0","result","decision"));
 eq(4.5, at(actual,"trace","0","result","interestRate"));
 }
 @Test void job_000210_1() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R04_CreditApproval\nnew\nevaluate\tNzAw\tMC4z\tMw==\n");
 eq("APPROVED_TIER_2", at(actual,"trace","0","result","decision"));
 eq(6.5, at(actual,"trace","0","result","interestRate"));
 }
 @Test void job_000210_2() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R04_CreditApproval\nnew\nevaluate\tNjgw\tMC40\tNA==\n");
 eq("MANUAL_REVIEW", at(actual,"trace","0","result","decision"));
 eq(0, at(actual,"trace","0","result","interestRate"));
 }
 @Test void job_000210_3() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R04_CreditApproval\nnew\nevaluate\tNjAw\tMC4y\tMTA=\n");
 eq("REJECTED", at(actual,"trace","0","result","decision"));
 eq(0, at(actual,"trace","0","result","interestRate"));
 }
 @Test void job_000210_4() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R04_CreditApproval\nnew\nevaluate\tNzAw\tMC41\tNQ==\n");
 eq("REJECTED", at(actual,"trace","0","result","decision"));
 eq(0, at(actual,"trace","0","result","interestRate"));
 }
 @Test void job_000211_0() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R05_DiscountShipping\nnew\ncalculatePricing\tR09MRA==\tNTA=\t~\n");
 eq(20, at(actual,"trace","0","result","discountPercentage"));
 eq("FREE", at(actual,"trace","0","result","shippingType"));
 }
 @Test void job_000211_1() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R05_DiscountShipping\nnew\ncalculatePricing\tR09MRA==\tNDkuOTk=\t~\n");
 eq(15, at(actual,"trace","0","result","discountPercentage"));
 eq("STANDARD", at(actual,"trace","0","result","shippingType"));
 }
 @Test void job_000211_2() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R05_DiscountShipping\nnew\ncalculatePricing\tU0lMVkVS\tNzU=\t~\n");
 eq(10, at(actual,"trace","0","result","discountPercentage"));
 eq("FREE", at(actual,"trace","0","result","shippingType"));
 }
 @Test void job_000211_3() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R05_DiscountShipping\nnew\ncalculatePricing\tU0lMVkVS\tNTA=\tU0FWRTU=\n");
 eq(5, at(actual,"trace","0","result","discountPercentage"));
 eq("STANDARD", at(actual,"trace","0","result","shippingType"));
 }
 @Test void job_000211_4() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R05_DiscountShipping\nnew\ncalculatePricing\tQlJPTlpF\tMTAw\t~\n");
 eq(0, at(actual,"trace","0","result","discountPercentage"));
 eq("FREE", at(actual,"trace","0","result","shippingType"));
 }
 @Test void job_000211_5() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R05_DiscountShipping\nnew\ncalculatePricing\tQlJPTlpF\tMTA=\t~\n");
 eq(0, at(actual,"trace","0","result","discountPercentage"));
 eq("STANDARD", at(actual,"trace","0","result","shippingType"));
 }
 @Test void job_000213_0() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R07_OrderLifecycle\nnew\tQ1JFQVRFRA==\nhandleEvent\tUEFZ\nhandleEvent\tRlVMRklMTA==\n");
 eq("PAID", at(actual,"trace","0","snapshot","currentState"));
 eq(null, at(actual,"trace","0","exception"));
 eq("FULFILLED", at(actual,"trace","1","snapshot","currentState"));
 eq(null, at(actual,"trace","1","exception"));
 }
 @Test void job_000213_1() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R07_OrderLifecycle\nnew\tQ1JFQVRFRA==\nhandleEvent\tQ0FOQ0VM\n");
 eq("CANCELLED", at(actual,"trace","0","snapshot","currentState"));
 eq(null, at(actual,"trace","0","exception"));
 }
 @Test void job_000213_2() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R07_OrderLifecycle\nnew\tQ1JFQVRFRA==\nhandleEvent\tUEFZ\nhandleEvent\tQ0FOQ0VM\n");
 eq("PAID", at(actual,"trace","0","snapshot","currentState"));
 eq(null, at(actual,"trace","0","exception"));
 eq("REFUNDED", at(actual,"trace","1","snapshot","currentState"));
 eq(null, at(actual,"trace","1","exception"));
 }
 @Test void job_000213_3() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R07_OrderLifecycle\nnew\tQ1JFQVRFRA==\nhandleEvent\tRlVMRklMTA==\n");
 eq("CREATED", at(actual,"trace","0","snapshot","currentState"));
 eq("IllegalStateException", at(actual,"trace","0","exception"));
 }
 @Test void job_000213_4() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R07_OrderLifecycle\nnew\tQ1JFQVRFRA==\nhandleEvent\tQ0FOQ0VM\nhandleEvent\tUEFZ\n");
 eq("CANCELLED", at(actual,"trace","0","snapshot","currentState"));
 eq(null, at(actual,"trace","0","exception"));
 eq("CANCELLED", at(actual,"trace","1","snapshot","currentState"));
 eq("IllegalStateException", at(actual,"trace","1","exception"));
 }
 @Test void job_000216_0() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R04_CreditApproval\nnew\nevaluate\tNzUw\tMC4z\tNQ==\n");
 eq("APPROVED_TIER_1", at(actual,"trace","0","result","decision"));
 eq(4.5, at(actual,"trace","0","result","interestRate"));
 }
 @Test void job_000216_1() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R04_CreditApproval\nnew\nevaluate\tNzAw\tMC4z\tMw==\n");
 eq("APPROVED_TIER_2", at(actual,"trace","0","result","decision"));
 eq(6.5, at(actual,"trace","0","result","interestRate"));
 }
 @Test void job_000216_2() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R04_CreditApproval\nnew\nevaluate\tNjgw\tMC40\tNA==\n");
 eq("MANUAL_REVIEW", at(actual,"trace","0","result","decision"));
 eq(0, at(actual,"trace","0","result","interestRate"));
 }
 @Test void job_000216_3() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R04_CreditApproval\nnew\nevaluate\tNjAw\tMC4y\tMTA=\n");
 eq("REJECTED", at(actual,"trace","0","result","decision"));
 eq(0, at(actual,"trace","0","result","interestRate"));
 }
 @Test void job_000216_4() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R04_CreditApproval\nnew\nevaluate\tNzUw\tMC41\tMTA=\n");
 eq("REJECTED", at(actual,"trace","0","result","decision"));
 eq(0, at(actual,"trace","0","result","interestRate"));
 }
 @Test void job_000221_0() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R01_Pagination\nnew\nresolvePagination\t~\t~\n");
 eq(null, at(actual,"trace","0","exception"));
 }
 @Test void job_000221_1() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R01_Pagination\nnew\nresolvePagination\tMg==\tNTA=\n");
 eq(null, at(actual,"trace","0","exception"));
 }
 @Test void job_000221_2() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R01_Pagination\nnew\nresolvePagination\tLTE=\tMjA=\n");
 eq("IllegalArgumentException", at(actual,"trace","0","exception"));
 }
 @Test void job_000221_3() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R01_Pagination\nnew\nresolvePagination\tMA==\tMA==\n");
 eq("IllegalArgumentException", at(actual,"trace","0","exception"));
 }
 @Test void job_000221_4() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R01_Pagination\nnew\nresolvePagination\tMA==\tMTAx\n");
 eq("IllegalArgumentException", at(actual,"trace","0","exception"));
 }
 @Test void job_000225_0() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R12_FlightReservation\nnew\tMTA=\nbook\tMQ==\tRUNPTk9NWQ==\tZmFsc2U=\tMTA=\n");
 eq(null, at(actual,"trace","0","exception"));
 eq("CONFIRMED", at(actual,"trace","0","snapshot","status"));
 eq(9, at(actual,"trace","0","snapshot","availableSeats"));
 eq("SUCCESS", at(actual,"trace","0","result","outcome"));
 eq(200.0, at(actual,"trace","0","result","chargedPrice"));
 }
 @Test void job_000225_1() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R12_FlightReservation\nnew\tNQ==\nbook\tMQ==\tQlVTSU5FU1M=\tdHJ1ZQ==\tNQ==\n");
 eq(null, at(actual,"trace","0","exception"));
 eq("CONFIRMED", at(actual,"trace","0","snapshot","status"));
 eq(4, at(actual,"trace","0","snapshot","availableSeats"));
 eq("SUCCESS", at(actual,"trace","0","result","outcome"));
 eq(480.0, at(actual,"trace","0","result","chargedPrice"));
 }
 @Test void job_000225_2() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R12_FlightReservation\nnew\tMg==\nbook\tNQ==\tRklSU1Q=\tZmFsc2U=\tMjA=\n");
 eq(null, at(actual,"trace","0","exception"));
 eq("HOLD", at(actual,"trace","0","snapshot","status"));
 eq(2, at(actual,"trace","0","snapshot","availableSeats"));
 eq("FLIGHT_FULL", at(actual,"trace","0","result","outcome"));
 eq(0.0, at(actual,"trace","0","result","chargedPrice"));
 }
 @Test void job_000225_3() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R12_FlightReservation\nnew\tMTA=\nbook\tMQ==\tRUNPTk9NWQ==\tZmFsc2U=\tMTA=\ncheckIn\n");
 eq(null, at(actual,"trace","0","exception"));
 eq("CONFIRMED", at(actual,"trace","0","snapshot","status"));
 eq(9, at(actual,"trace","0","snapshot","availableSeats"));
 eq("SUCCESS", at(actual,"trace","0","result","outcome"));
 eq(200.0, at(actual,"trace","0","result","chargedPrice"));
 eq(null, at(actual,"trace","1","exception"));
 eq("CHECKED_IN", at(actual,"trace","1","snapshot","status"));
 eq(9, at(actual,"trace","1","snapshot","availableSeats"));
 eq("SUCCESS", at(actual,"trace","1","result","outcome"));
 eq(0.0, at(actual,"trace","1","result","chargedPrice"));
 }
 @Test void job_000225_4() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R12_FlightReservation\nnew\tMTA=\nbook\tMQ==\tRUNPTk9NWQ==\tZmFsc2U=\tMTA=\ncancel\tMTQ=\tMQ==\n");
 eq(null, at(actual,"trace","0","exception"));
 eq("CONFIRMED", at(actual,"trace","0","snapshot","status"));
 eq(9, at(actual,"trace","0","snapshot","availableSeats"));
 eq("SUCCESS", at(actual,"trace","0","result","outcome"));
 eq(200.0, at(actual,"trace","0","result","chargedPrice"));
 eq(null, at(actual,"trace","1","exception"));
 eq("CANCELLED", at(actual,"trace","1","snapshot","status"));
 eq(10, at(actual,"trace","1","snapshot","availableSeats"));
 eq("CANCELLED_WITH_REFUND", at(actual,"trace","1","result","outcome"));
 eq(0.0, at(actual,"trace","1","result","chargedPrice"));
 }
 @Test void job_000225_5() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R12_FlightReservation\nnew\tMTA=\nbook\tMQ==\tRUNPTk9NWQ==\tZmFsc2U=\tMTA=\ncancel\tMw==\tMQ==\n");
 eq(null, at(actual,"trace","0","exception"));
 eq("CONFIRMED", at(actual,"trace","0","snapshot","status"));
 eq(9, at(actual,"trace","0","snapshot","availableSeats"));
 eq("SUCCESS", at(actual,"trace","0","result","outcome"));
 eq(200.0, at(actual,"trace","0","result","chargedPrice"));
 eq(null, at(actual,"trace","1","exception"));
 eq("CANCELLED", at(actual,"trace","1","snapshot","status"));
 eq(10, at(actual,"trace","1","snapshot","availableSeats"));
 eq("CANCELLED_NO_REFUND", at(actual,"trace","1","result","outcome"));
 eq(0.0, at(actual,"trace","1","result","chargedPrice"));
 }
 @Test void job_000226_0() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R05_DiscountShipping\nnew\ncalculatePricing\tR09MRA==\tNTA=\t~\n");
 eq(20, at(actual,"trace","0","result","discountPercentage"));
 eq("FREE", at(actual,"trace","0","result","shippingType"));
 }
 @Test void job_000226_1() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R05_DiscountShipping\nnew\ncalculatePricing\tR09MRA==\tNDkuOTk=\t~\n");
 eq(15, at(actual,"trace","0","result","discountPercentage"));
 eq("STANDARD", at(actual,"trace","0","result","shippingType"));
 }
 @Test void job_000226_2() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R05_DiscountShipping\nnew\ncalculatePricing\tU0lMVkVS\tNzU=\t~\n");
 eq(10, at(actual,"trace","0","result","discountPercentage"));
 eq("FREE", at(actual,"trace","0","result","shippingType"));
 }
 @Test void job_000226_3() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R05_DiscountShipping\nnew\ncalculatePricing\tU0lMVkVS\tNTA=\tU0FWRTU=\n");
 eq(5, at(actual,"trace","0","result","discountPercentage"));
 eq("STANDARD", at(actual,"trace","0","result","shippingType"));
 }
 @Test void job_000226_4() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R05_DiscountShipping\nnew\ncalculatePricing\tQlJPTlpF\tMTAw\t~\n");
 eq(0, at(actual,"trace","0","result","discountPercentage"));
 eq("FREE", at(actual,"trace","0","result","shippingType"));
 }
 @Test void job_000226_5() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R05_DiscountShipping\nnew\ncalculatePricing\tQlJPTlpF\tMTA=\t~\n");
 eq(0, at(actual,"trace","0","result","discountPercentage"));
 eq("STANDARD", at(actual,"trace","0","result","shippingType"));
 }
 @Test void job_000229_0() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R08_AccountLockout\nnew\nhandleEvent\tTE9HSU5fU1VDQ0VTUw==\n");
 eq("ACTIVE", at(actual,"trace","0","snapshot","currentState"));
 eq(0, at(actual,"trace","0","snapshot","consecutiveFailedAttempts"));
 eq(null, at(actual,"trace","0","exception"));
 }
 @Test void job_000229_1() throws Exception {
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
 @Test void job_000229_2() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R08_AccountLockout\nnew\nhandleEvent\tUkVRVUlSRV9SRVNFVA==\nhandleEvent\tUkVTRVRfU1VDQ0VTUw==\n");
 eq("PASSWORD_RESET_REQUIRED", at(actual,"trace","0","snapshot","currentState"));
 eq(0, at(actual,"trace","0","snapshot","consecutiveFailedAttempts"));
 eq(null, at(actual,"trace","0","exception"));
 eq("ACTIVE", at(actual,"trace","1","snapshot","currentState"));
 eq(0, at(actual,"trace","1","snapshot","consecutiveFailedAttempts"));
 eq(null, at(actual,"trace","1","exception"));
 }
 @Test void job_000229_4() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R08_AccountLockout\nnew\nhandleEvent\tTE9HSU5fRkFJTFVSRQ==\nhandleEvent\tTE9HSU5fRkFJTFVSRQ==\nhandleEvent\tTE9HSU5fRkFJTFVSRQ==\nhandleEvent\tTE9HSU5fU1VDQ0VTUw==\n");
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
 }
 @Test void job_000232_2() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R11_EcommerceCheckout\nnew\tMTA=\npreparePayment\tMA==\tMTAuMA==\tZmFsc2U=\t~\n");
 eq(null, at(actual,"trace","0","exception"));
 eq("CART", at(actual,"trace","0","snapshot","state"));
 eq(10, at(actual,"trace","0","snapshot","stock"));
 eq("INVALID_QUANTITY", at(actual,"trace","0","result","status"));
 eq(0.0, at(actual,"trace","0","result","finalPrice"));
 }
 @Test void job_000232_3() throws Exception {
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
 @Test void job_000234_0() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R08_AccountLockout\nnew\nhandleEvent\tTE9HSU5fU1VDQ0VTUw==\n");
 eq("ACTIVE", at(actual,"trace","0","snapshot","currentState"));
 eq(0, at(actual,"trace","0","snapshot","consecutiveFailedAttempts"));
 eq(null, at(actual,"trace","0","exception"));
 }
 @Test void job_000234_1() throws Exception {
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
 @Test void job_000234_2() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R08_AccountLockout\nnew\nhandleEvent\tTE9HSU5fRkFJTFVSRQ==\nhandleEvent\tTE9HSU5fRkFJTFVSRQ==\nhandleEvent\tTE9HSU5fRkFJTFVSRQ==\nhandleEvent\tTE9HSU5fRkFJTFVSRQ==\n");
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
 }
 @Test void job_000234_3() throws Exception {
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
 @Test void job_000234_4() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R08_AccountLockout\nnew\nhandleEvent\tUkVRVUlSRV9SRVNFVA==\nhandleEvent\tUkVTRVRfU1VDQ0VTUw==\n");
 eq("PASSWORD_RESET_REQUIRED", at(actual,"trace","0","snapshot","currentState"));
 eq(0, at(actual,"trace","0","snapshot","consecutiveFailedAttempts"));
 eq(null, at(actual,"trace","0","exception"));
 eq("ACTIVE", at(actual,"trace","1","snapshot","currentState"));
 eq(0, at(actual,"trace","1","snapshot","consecutiveFailedAttempts"));
 eq(null, at(actual,"trace","1","exception"));
 }
 @Test void job_000234_5() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R08_AccountLockout\nnew\nhandleEvent\tQURNSU5fU1VTUEVORA==\n");
 eq("SUSPENDED", at(actual,"trace","0","snapshot","currentState"));
 eq(0, at(actual,"trace","0","snapshot","consecutiveFailedAttempts"));
 eq(null, at(actual,"trace","0","exception"));
 }
 @Test void job_000237_0() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R07_OrderLifecycle\nnew\tQ1JFQVRFRA==\nhandleEvent\tUEFZ\nhandleEvent\tRlVMRklMTA==\n");
 eq("PAID", at(actual,"trace","0","snapshot","currentState"));
 eq(null, at(actual,"trace","0","exception"));
 eq("FULFILLED", at(actual,"trace","1","snapshot","currentState"));
 eq(null, at(actual,"trace","1","exception"));
 }
 @Test void job_000237_1() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R07_OrderLifecycle\nnew\tQ1JFQVRFRA==\nhandleEvent\tQ0FOQ0VM\n");
 eq("CANCELLED", at(actual,"trace","0","snapshot","currentState"));
 eq(null, at(actual,"trace","0","exception"));
 }
 @Test void job_000237_2() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R07_OrderLifecycle\nnew\tQ1JFQVRFRA==\nhandleEvent\tUEFZ\nhandleEvent\tQ0FOQ0VM\n");
 eq("PAID", at(actual,"trace","0","snapshot","currentState"));
 eq(null, at(actual,"trace","0","exception"));
 eq("REFUNDED", at(actual,"trace","1","snapshot","currentState"));
 eq(null, at(actual,"trace","1","exception"));
 }
 @Test void job_000237_3() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R07_OrderLifecycle\nnew\tQ1JFQVRFRA==\nhandleEvent\tRlVMRklMTA==\n");
 eq("CREATED", at(actual,"trace","0","snapshot","currentState"));
 eq("IllegalStateException", at(actual,"trace","0","exception"));
 }
 @Test void job_000237_4() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R07_OrderLifecycle\nnew\tQ1JFQVRFRA==\nhandleEvent\tQ0FOQ0VM\nhandleEvent\tUEFZ\n");
 eq("CANCELLED", at(actual,"trace","0","snapshot","currentState"));
 eq(null, at(actual,"trace","0","exception"));
 eq("CANCELLED", at(actual,"trace","1","snapshot","currentState"));
 eq("IllegalStateException", at(actual,"trace","1","exception"));
 }
 @Test void job_000238_0() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R10_ATMWithdrawal\nnew\tNTAw\tNTAw\nenterPin\tMTIzNA==\tMTIzNA==\nrequestWithdrawal\tMTAw\n");
 eq(null, at(actual,"trace","0","exception"));
 eq("PIN_VERIFIED", at(actual,"trace","0","snapshot","cardState"));
 eq(0, at(actual,"trace","0","snapshot","pinAttempts"));
 eq(500, at(actual,"trace","0","snapshot","balance"));
 eq(500, at(actual,"trace","0","snapshot","dailyLimitRemaining"));
 eq(null, at(actual,"trace","0","result","status"));
 eq(0, at(actual,"trace","0","result","dispensedAmount") == null ? 0 : at(actual,"trace","0","result","dispensedAmount"));
 eq(null, at(actual,"trace","1","exception"));
 eq("PIN_VERIFIED", at(actual,"trace","1","snapshot","cardState"));
 eq(0, at(actual,"trace","1","snapshot","pinAttempts"));
 eq(400, at(actual,"trace","1","snapshot","balance"));
 eq(400, at(actual,"trace","1","snapshot","dailyLimitRemaining"));
 eq("SUCCESS", at(actual,"trace","1","result","status"));
 eq(100, at(actual,"trace","1","result","dispensedAmount") == null ? 0 : at(actual,"trace","1","result","dispensedAmount"));
 }
 @Test void job_000238_1() throws Exception {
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
 @Test void job_000238_2() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R10_ATMWithdrawal\nnew\tMTAw\tNTAw\nenterPin\tMTIzNA==\tMTIzNA==\nrequestWithdrawal\tMjAw\n");
 eq(null, at(actual,"trace","0","exception"));
 eq("PIN_VERIFIED", at(actual,"trace","0","snapshot","cardState"));
 eq(0, at(actual,"trace","0","snapshot","pinAttempts"));
 eq(100, at(actual,"trace","0","snapshot","balance"));
 eq(500, at(actual,"trace","0","snapshot","dailyLimitRemaining"));
 eq(null, at(actual,"trace","0","result","status"));
 eq(0, at(actual,"trace","0","result","dispensedAmount") == null ? 0 : at(actual,"trace","0","result","dispensedAmount"));
 eq(null, at(actual,"trace","1","exception"));
 eq("PIN_VERIFIED", at(actual,"trace","1","snapshot","cardState"));
 eq(0, at(actual,"trace","1","snapshot","pinAttempts"));
 eq(100, at(actual,"trace","1","snapshot","balance"));
 eq(500, at(actual,"trace","1","snapshot","dailyLimitRemaining"));
 eq("INSUFFICIENT_FUNDS", at(actual,"trace","1","result","status"));
 eq(0, at(actual,"trace","1","result","dispensedAmount") == null ? 0 : at(actual,"trace","1","result","dispensedAmount"));
 }
 @Test void job_000238_3() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R10_ATMWithdrawal\nnew\tMTAwMA==\tNTAw\nrequestWithdrawal\tMjA=\n");
 eq(null, at(actual,"trace","0","exception"));
 eq("INSERTED", at(actual,"trace","0","snapshot","cardState"));
 eq(0, at(actual,"trace","0","snapshot","pinAttempts"));
 eq(1000, at(actual,"trace","0","snapshot","balance"));
 eq(500, at(actual,"trace","0","snapshot","dailyLimitRemaining"));
 eq("CARD_NOT_VERIFIED", at(actual,"trace","0","result","status"));
 eq(0, at(actual,"trace","0","result","dispensedAmount") == null ? 0 : at(actual,"trace","0","result","dispensedAmount"));
 }
 @Test void job_000238_4() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R10_ATMWithdrawal\nnew\tMTAwMA==\tNTAw\nenterPin\tMTIzNA==\tMTIzNA==\nrequestWithdrawal\tMjU=\n");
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
}
