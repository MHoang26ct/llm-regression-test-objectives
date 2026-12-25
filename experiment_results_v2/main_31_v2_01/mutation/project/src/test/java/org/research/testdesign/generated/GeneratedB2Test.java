package org.research.testdesign.generated;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import org.research.testdesign.bridge.StructuredTestBridge;
import java.util.*;
public class GeneratedB2Test {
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
 @Test void job_000001_0() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R05_DiscountShipping\nnew\ncalculatePricing\tR09MRA==\tNTAuMA==\t~\n");
 eq(20, at(actual,"trace","0","result","discountPercentage"));
 eq("FREE", at(actual,"trace","0","result","shippingType"));
 }
 @Test void job_000001_1() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R05_DiscountShipping\nnew\ncalculatePricing\tR09MRA==\tNDkuOTk=\t~\n");
 eq(15, at(actual,"trace","0","result","discountPercentage"));
 eq("STANDARD", at(actual,"trace","0","result","shippingType"));
 }
 @Test void job_000001_2() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R05_DiscountShipping\nnew\ncalculatePricing\tU0lMVkVS\tNzUuMA==\t~\n");
 eq(10, at(actual,"trace","0","result","discountPercentage"));
 eq("FREE", at(actual,"trace","0","result","shippingType"));
 }
 @Test void job_000001_3() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R05_DiscountShipping\nnew\ncalculatePricing\tU0lMVkVS\tNTAuMA==\tU0FWRTU=\n");
 eq(5, at(actual,"trace","0","result","discountPercentage"));
 eq("STANDARD", at(actual,"trace","0","result","shippingType"));
 }
 @Test void job_000001_4() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R05_DiscountShipping\nnew\ncalculatePricing\tQlJPTlpF\tMTAwLjA=\t~\n");
 eq(0, at(actual,"trace","0","result","discountPercentage"));
 eq("FREE", at(actual,"trace","0","result","shippingType"));
 }
 @Test void job_000001_5() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R05_DiscountShipping\nnew\ncalculatePricing\tQlJPTlpF\tMTAuMA==\t~\n");
 eq(0, at(actual,"trace","0","result","discountPercentage"));
 eq("STANDARD", at(actual,"trace","0","result","shippingType"));
 }
 @Test void job_000003_0() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R10_ATMWithdrawal\nnew\tMTAw\tMTAw\nenterPin\tMTIzNA==\tMTIzNA==\n");
 eq(null, at(actual,"trace","0","exception"));
 eq("PIN_VERIFIED", at(actual,"trace","0","snapshot","cardState"));
 eq(0, at(actual,"trace","0","snapshot","pinAttempts"));
 eq(100, at(actual,"trace","0","snapshot","balance"));
 eq(100, at(actual,"trace","0","snapshot","dailyLimitRemaining"));
 eq(null, at(actual,"trace","0","result","status"));
 eq(0, at(actual,"trace","0","result","dispensedAmount") == null ? 0 : at(actual,"trace","0","result","dispensedAmount"));
 }
 @Test void job_000003_1() throws Exception {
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
 @Test void job_000003_2() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R10_ATMWithdrawal\nnew\tMTAw\tMTAw\nrequestWithdrawal\tMjA=\n");
 eq(null, at(actual,"trace","0","exception"));
 eq("INSERTED", at(actual,"trace","0","snapshot","cardState"));
 eq(0, at(actual,"trace","0","snapshot","pinAttempts"));
 eq(100, at(actual,"trace","0","snapshot","balance"));
 eq(100, at(actual,"trace","0","snapshot","dailyLimitRemaining"));
 eq("CARD_NOT_VERIFIED", at(actual,"trace","0","result","status"));
 eq(0, at(actual,"trace","0","result","dispensedAmount") == null ? 0 : at(actual,"trace","0","result","dispensedAmount"));
 }
 @Test void job_000003_3() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R10_ATMWithdrawal\nnew\tMTAw\tMTAw\nenterPin\tMTIzNA==\tMTIzNA==\nrequestWithdrawal\tMjA=\n");
 eq(null, at(actual,"trace","0","exception"));
 eq("PIN_VERIFIED", at(actual,"trace","0","snapshot","cardState"));
 eq(0, at(actual,"trace","0","snapshot","pinAttempts"));
 eq(100, at(actual,"trace","0","snapshot","balance"));
 eq(100, at(actual,"trace","0","snapshot","dailyLimitRemaining"));
 eq(null, at(actual,"trace","0","result","status"));
 eq(0, at(actual,"trace","0","result","dispensedAmount") == null ? 0 : at(actual,"trace","0","result","dispensedAmount"));
 eq(null, at(actual,"trace","1","exception"));
 eq("PIN_VERIFIED", at(actual,"trace","1","snapshot","cardState"));
 eq(0, at(actual,"trace","1","snapshot","pinAttempts"));
 eq(80, at(actual,"trace","1","snapshot","balance"));
 eq(80, at(actual,"trace","1","snapshot","dailyLimitRemaining"));
 eq("SUCCESS", at(actual,"trace","1","result","status"));
 eq(20, at(actual,"trace","1","result","dispensedAmount") == null ? 0 : at(actual,"trace","1","result","dispensedAmount"));
 }
 @Test void job_000006_0() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R06_InsurancePremium\nnew\nassessRisk\tMzA=\tMTUw\tZmFsc2U=\tdHJ1ZQ==\n");
 eq("DECLINED", at(actual,"trace","0","result","category"));
 eq(0, at(actual,"trace","0","result","surchargePercent"));
 }
 @Test void job_000006_1() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R06_InsurancePremium\nnew\nassessRisk\tMjQ=\tMjAw\tZmFsc2U=\tZmFsc2U=\n");
 eq("HIGH", at(actual,"trace","0","result","category"));
 eq(50, at(actual,"trace","0","result","surchargePercent"));
 }
 @Test void job_000006_2() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R06_InsurancePremium\nnew\nassessRisk\tMTY=\tMTAw\tZmFsc2U=\tZmFsc2U=\n");
 eq("MODERATE", at(actual,"trace","0","result","category"));
 eq(20, at(actual,"trace","0","result","surchargePercent"));
 }
 @Test void job_000006_3() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R06_InsurancePremium\nnew\nassessRisk\tMjU=\tMTUw\tdHJ1ZQ==\tZmFsc2U=\n");
 eq("MODERATE", at(actual,"trace","0","result","category"));
 eq(25, at(actual,"trace","0","result","surchargePercent"));
 }
 @Test void job_000006_4() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R06_InsurancePremium\nnew\nassessRisk\tNDA=\tMTAw\tZmFsc2U=\tZmFsc2U=\n");
 eq("STANDARD", at(actual,"trace","0","result","category"));
 eq(0, at(actual,"trace","0","result","surchargePercent"));
 }
 @Test void job_000007_0() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R02_PetAgeValidation\nnew\nvalidateBirthDate\tMjAyMC0wMS0wMQ==\tMjAyNC0wMS0wMQ==\n");
 eq(null, at(actual,"trace","0","exception"));
 }
 @Test void job_000007_1() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R02_PetAgeValidation\nnew\nvalidateBirthDate\tMjAyNS0wMS0wMQ==\tMjAyNC0wMS0wMQ==\n");
 eq("IllegalArgumentException", at(actual,"trace","0","exception"));
 }
 @Test void job_000007_2() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R02_PetAgeValidation\nnew\nvalidateBirthDate\tMTk5MC0wMS0wMQ==\tMjAyNC0wMS0wMQ==\n");
 eq("IllegalArgumentException", at(actual,"trace","0","exception"));
 }
 @Test void job_000007_3() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R02_PetAgeValidation\nnew\nvalidateBirthDate\tMTk5NC0wMS0wMg==\tMjAyNC0wMS0wMQ==\n");
 eq(null, at(actual,"trace","0","exception"));
 }
 @Test void job_000007_4() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R02_PetAgeValidation\nnew\nvalidateBirthDate\tMTk5NC0wMS0wMQ==\tMjAyNC0wMS0wMQ==\n");
 eq(null, at(actual,"trace","0","exception"));
 }
 @Test void job_000012_0() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R09_SubscriptionLifecycle\nnew\tVFJJQUw=\nhandleEvent\tVVBHUkFERQ==\n");
 eq("ACTIVE", at(actual,"trace","0","snapshot","currentState"));
 eq(null, at(actual,"trace","0","exception"));
 }
 @Test void job_000012_1() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R09_SubscriptionLifecycle\nnew\tVFJJQUw=\nhandleEvent\tQ1lDTEVfRU5E\n");
 eq("EXPIRED", at(actual,"trace","0","snapshot","currentState"));
 eq(null, at(actual,"trace","0","exception"));
 }
 @Test void job_000012_2() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R09_SubscriptionLifecycle\nnew\tVFJJQUw=\nhandleEvent\tVVBHUkFERQ==\nhandleEvent\tUEFZTUVOVF9GQUlMUw==\nhandleEvent\tUEFZTUVOVF9SRUNPVkVSUw==\nhandleEvent\tVVNFUl9DQU5DRUw=\n");
 eq("ACTIVE", at(actual,"trace","0","snapshot","currentState"));
 eq(null, at(actual,"trace","0","exception"));
 eq("PAST_DUE", at(actual,"trace","1","snapshot","currentState"));
 eq(null, at(actual,"trace","1","exception"));
 eq("ACTIVE", at(actual,"trace","2","snapshot","currentState"));
 eq(null, at(actual,"trace","2","exception"));
 eq("CANCELED", at(actual,"trace","3","snapshot","currentState"));
 eq(null, at(actual,"trace","3","exception"));
 }
 @Test void job_000012_3() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R09_SubscriptionLifecycle\nnew\tVFJJQUw=\nhandleEvent\tVVBHUkFERQ==\nhandleEvent\tUEFZTUVOVF9GQUlMUw==\nhandleEvent\tR1JBQ0VfRVhDRUVERUQ=\n");
 eq("ACTIVE", at(actual,"trace","0","snapshot","currentState"));
 eq(null, at(actual,"trace","0","exception"));
 eq("PAST_DUE", at(actual,"trace","1","snapshot","currentState"));
 eq(null, at(actual,"trace","1","exception"));
 eq("EXPIRED", at(actual,"trace","2","snapshot","currentState"));
 eq(null, at(actual,"trace","2","exception"));
 }
 @Test void job_000012_4() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R09_SubscriptionLifecycle\nnew\tVFJJQUw=\nhandleEvent\tVVBHUkFERQ==\nhandleEvent\tVVNFUl9DQU5DRUw=\nhandleEvent\tUkVBQ1RJVkFURQ==\n");
 eq("ACTIVE", at(actual,"trace","0","snapshot","currentState"));
 eq(null, at(actual,"trace","0","exception"));
 eq("CANCELED", at(actual,"trace","1","snapshot","currentState"));
 eq(null, at(actual,"trace","1","exception"));
 eq("ACTIVE", at(actual,"trace","2","snapshot","currentState"));
 eq(null, at(actual,"trace","2","exception"));
 }
 @Test void job_000012_5() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R09_SubscriptionLifecycle\nnew\tVFJJQUw=\nhandleEvent\tVVBHUkFERQ==\nhandleEvent\tVVNFUl9DQU5DRUw=\nhandleEvent\tQ1lDTEVfRU5E\n");
 eq("ACTIVE", at(actual,"trace","0","snapshot","currentState"));
 eq(null, at(actual,"trace","0","exception"));
 eq("CANCELED", at(actual,"trace","1","snapshot","currentState"));
 eq(null, at(actual,"trace","1","exception"));
 eq("EXPIRED", at(actual,"trace","2","snapshot","currentState"));
 eq(null, at(actual,"trace","2","exception"));
 }
 @Test void job_000012_6() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R09_SubscriptionLifecycle\nnew\tVFJJQUw=\nhandleEvent\tUEFZTUVOVF9GQUlMUw==\n");
 eq("TRIAL", at(actual,"trace","0","snapshot","currentState"));
 eq("IllegalStateException", at(actual,"trace","0","exception"));
 }
 @Test void job_000013_0() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R10_ATMWithdrawal\nnew\tMTAw\tMTAw\nenterPin\tMTIzNA==\tMTIzNA==\nrequestWithdrawal\tMjA=\n");
 eq(null, at(actual,"trace","0","exception"));
 eq("PIN_VERIFIED", at(actual,"trace","0","snapshot","cardState"));
 eq(0, at(actual,"trace","0","snapshot","pinAttempts"));
 eq(100, at(actual,"trace","0","snapshot","balance"));
 eq(100, at(actual,"trace","0","snapshot","dailyLimitRemaining"));
 eq(null, at(actual,"trace","0","result","status"));
 eq(0, at(actual,"trace","0","result","dispensedAmount") == null ? 0 : at(actual,"trace","0","result","dispensedAmount"));
 eq(null, at(actual,"trace","1","exception"));
 eq("PIN_VERIFIED", at(actual,"trace","1","snapshot","cardState"));
 eq(0, at(actual,"trace","1","snapshot","pinAttempts"));
 eq(80, at(actual,"trace","1","snapshot","balance"));
 eq(80, at(actual,"trace","1","snapshot","dailyLimitRemaining"));
 eq("SUCCESS", at(actual,"trace","1","result","status"));
 eq(20, at(actual,"trace","1","result","dispensedAmount") == null ? 0 : at(actual,"trace","1","result","dispensedAmount"));
 }
 @Test void job_000013_1() throws Exception {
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
 @Test void job_000013_2() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R10_ATMWithdrawal\nnew\tMTAw\tMTAw\nrequestWithdrawal\tMjA=\n");
 eq(null, at(actual,"trace","0","exception"));
 eq("INSERTED", at(actual,"trace","0","snapshot","cardState"));
 eq(0, at(actual,"trace","0","snapshot","pinAttempts"));
 eq(100, at(actual,"trace","0","snapshot","balance"));
 eq(100, at(actual,"trace","0","snapshot","dailyLimitRemaining"));
 eq("CARD_NOT_VERIFIED", at(actual,"trace","0","result","status"));
 eq(0, at(actual,"trace","0","result","dispensedAmount") == null ? 0 : at(actual,"trace","0","result","dispensedAmount"));
 }
 @Test void job_000013_3() throws Exception {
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
 @Test void job_000019_0() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R07_OrderLifecycle\nnew\tQ1JFQVRFRA==\nhandleEvent\tUEFZ\n");
 eq("PAID", at(actual,"trace","0","snapshot","currentState"));
 eq(null, at(actual,"trace","0","exception"));
 }
 @Test void job_000019_1() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R07_OrderLifecycle\nnew\tQ1JFQVRFRA==\nhandleEvent\tQ0FOQ0VM\n");
 eq("CANCELLED", at(actual,"trace","0","snapshot","currentState"));
 eq(null, at(actual,"trace","0","exception"));
 }
 @Test void job_000019_2() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R07_OrderLifecycle\nnew\tQ1JFQVRFRA==\nhandleEvent\tUEFZ\nhandleEvent\tRlVMRklMTA==\n");
 eq("PAID", at(actual,"trace","0","snapshot","currentState"));
 eq(null, at(actual,"trace","0","exception"));
 eq("FULFILLED", at(actual,"trace","1","snapshot","currentState"));
 eq(null, at(actual,"trace","1","exception"));
 }
 @Test void job_000019_3() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R07_OrderLifecycle\nnew\tQ1JFQVRFRA==\nhandleEvent\tUEFZ\nhandleEvent\tQ0FOQ0VM\n");
 eq("PAID", at(actual,"trace","0","snapshot","currentState"));
 eq(null, at(actual,"trace","0","exception"));
 eq("REFUNDED", at(actual,"trace","1","snapshot","currentState"));
 eq(null, at(actual,"trace","1","exception"));
 }
 @Test void job_000019_4() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R07_OrderLifecycle\nnew\tQ1JFQVRFRA==\nhandleEvent\tRlVMRklMTA==\n");
 eq("CREATED", at(actual,"trace","0","snapshot","currentState"));
 eq("IllegalStateException", at(actual,"trace","0","exception"));
 }
 @Test void job_000019_5() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R07_OrderLifecycle\nnew\tQ1JFQVRFRA==\nhandleEvent\tQ0FOQ0VM\nhandleEvent\tUEFZ\n");
 eq("CANCELLED", at(actual,"trace","0","snapshot","currentState"));
 eq(null, at(actual,"trace","0","exception"));
 eq("CANCELLED", at(actual,"trace","1","snapshot","currentState"));
 eq("IllegalStateException", at(actual,"trace","1","exception"));
 }
 @Test void job_000021_0() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R07_OrderLifecycle\nnew\tQ1JFQVRFRA==\nhandleEvent\tUEFZ\n");
 eq("PAID", at(actual,"trace","0","snapshot","currentState"));
 eq(null, at(actual,"trace","0","exception"));
 }
 @Test void job_000021_1() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R07_OrderLifecycle\nnew\tQ1JFQVRFRA==\nhandleEvent\tQ0FOQ0VM\n");
 eq("CANCELLED", at(actual,"trace","0","snapshot","currentState"));
 eq(null, at(actual,"trace","0","exception"));
 }
 @Test void job_000021_2() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R07_OrderLifecycle\nnew\tQ1JFQVRFRA==\nhandleEvent\tUEFZ\nhandleEvent\tRlVMRklMTA==\n");
 eq("PAID", at(actual,"trace","0","snapshot","currentState"));
 eq(null, at(actual,"trace","0","exception"));
 eq("FULFILLED", at(actual,"trace","1","snapshot","currentState"));
 eq(null, at(actual,"trace","1","exception"));
 }
 @Test void job_000021_3() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R07_OrderLifecycle\nnew\tQ1JFQVRFRA==\nhandleEvent\tUEFZ\nhandleEvent\tQ0FOQ0VM\n");
 eq("PAID", at(actual,"trace","0","snapshot","currentState"));
 eq(null, at(actual,"trace","0","exception"));
 eq("REFUNDED", at(actual,"trace","1","snapshot","currentState"));
 eq(null, at(actual,"trace","1","exception"));
 }
 @Test void job_000021_4() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R07_OrderLifecycle\nnew\tQ1JFQVRFRA==\nhandleEvent\tRlVMRklMTA==\n");
 eq("CREATED", at(actual,"trace","0","snapshot","currentState"));
 eq("IllegalStateException", at(actual,"trace","0","exception"));
 }
 @Test void job_000021_5() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R07_OrderLifecycle\nnew\tQ1JFQVRFRA==\nhandleEvent\tQ0FOQ0VM\nhandleEvent\tUEFZ\n");
 eq("CANCELLED", at(actual,"trace","0","snapshot","currentState"));
 eq(null, at(actual,"trace","0","exception"));
 eq("CANCELLED", at(actual,"trace","1","snapshot","currentState"));
 eq("IllegalStateException", at(actual,"trace","1","exception"));
 }
 @Test void job_000025_0() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R08_AccountLockout\nnew\nhandleEvent\tTE9HSU5fU1VDQ0VTUw==\n");
 eq("ACTIVE", at(actual,"trace","0","snapshot","currentState"));
 eq(0, at(actual,"trace","0","snapshot","consecutiveFailedAttempts"));
 eq(null, at(actual,"trace","0","exception"));
 }
 @Test void job_000025_1() throws Exception {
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
 @Test void job_000025_2() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R08_AccountLockout\nnew\nhandleEvent\tUkVRVUlSRV9SRVNFVA==\nhandleEvent\tUkVTRVRfU1VDQ0VTUw==\n");
 eq("PASSWORD_RESET_REQUIRED", at(actual,"trace","0","snapshot","currentState"));
 eq(0, at(actual,"trace","0","snapshot","consecutiveFailedAttempts"));
 eq(null, at(actual,"trace","0","exception"));
 eq("ACTIVE", at(actual,"trace","1","snapshot","currentState"));
 eq(0, at(actual,"trace","1","snapshot","consecutiveFailedAttempts"));
 eq(null, at(actual,"trace","1","exception"));
 }
 @Test void job_000025_3() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R08_AccountLockout\nnew\nhandleEvent\tQURNSU5fU1VTUEVORA==\n");
 eq("SUSPENDED", at(actual,"trace","0","snapshot","currentState"));
 eq(0, at(actual,"trace","0","snapshot","consecutiveFailedAttempts"));
 eq(null, at(actual,"trace","0","exception"));
 }
 @Test void job_000025_4() throws Exception {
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
 @Test void job_000025_5() throws Exception {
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
 @Test void job_000027_1() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R11_EcommerceCheckout\nnew\tMjA=\npreparePayment\tMzA=\tMTAuMA==\tZmFsc2U=\t~\n");
 eq(null, at(actual,"trace","0","exception"));
 eq("CART", at(actual,"trace","0","snapshot","state"));
 eq(20, at(actual,"trace","0","snapshot","stock"));
 eq("OUT_OF_STOCK", at(actual,"trace","0","result","status"));
 eq(0.0, at(actual,"trace","0","result","finalPrice"));
 }
 @Test void job_000027_2() throws Exception {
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
 @Test void job_000027_3() throws Exception {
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
 @Test void job_000030_0() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R01_Pagination\nnew\nresolvePagination\t~\t~\n");
 eq(null, at(actual,"trace","0","exception"));
 }
 @Test void job_000030_1() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R01_Pagination\nnew\nresolvePagination\tMA==\tMjA=\n");
 eq(null, at(actual,"trace","0","exception"));
 }
 @Test void job_000030_2() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R01_Pagination\nnew\nresolvePagination\tNQ==\tMQ==\n");
 eq(null, at(actual,"trace","0","exception"));
 }
 @Test void job_000030_3() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R01_Pagination\nnew\nresolvePagination\tNQ==\tMTAw\n");
 eq(null, at(actual,"trace","0","exception"));
 }
 @Test void job_000030_4() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R01_Pagination\nnew\nresolvePagination\tLTE=\tMjA=\n");
 eq("IllegalArgumentException", at(actual,"trace","0","exception"));
 }
 @Test void job_000030_5() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R01_Pagination\nnew\nresolvePagination\tMA==\tMA==\n");
 eq("IllegalArgumentException", at(actual,"trace","0","exception"));
 }
 @Test void job_000030_6() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R01_Pagination\nnew\nresolvePagination\tMA==\tMTAx\n");
 eq("IllegalArgumentException", at(actual,"trace","0","exception"));
 }
 @Test void job_000031_0() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R04_CreditApproval\nnew\nevaluate\tNzIw\tMC4zNQ==\tMA==\n");
 eq("APPROVED_TIER_1", at(actual,"trace","0","result","decision"));
 eq(4.5, at(actual,"trace","0","result","interestRate"));
 }
 @Test void job_000031_1() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R04_CreditApproval\nnew\nevaluate\tNjUw\tMC4zNQ==\tMg==\n");
 eq("APPROVED_TIER_2", at(actual,"trace","0","result","decision"));
 eq(6.5, at(actual,"trace","0","result","interestRate"));
 }
 @Test void job_000031_2() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R04_CreditApproval\nnew\nevaluate\tNjUw\tMC40NQ==\tMw==\n");
 eq("MANUAL_REVIEW", at(actual,"trace","0","result","decision"));
 eq(0, at(actual,"trace","0","result","interestRate"));
 }
 @Test void job_000031_3() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R04_CreditApproval\nnew\nevaluate\tNjQ5\tMC4x\tMTA=\n");
 eq("REJECTED", at(actual,"trace","0","result","decision"));
 eq(0, at(actual,"trace","0","result","interestRate"));
 }
 @Test void job_000031_4() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R04_CreditApproval\nnew\nevaluate\tODAw\tMC40Ng==\tNQ==\n");
 eq("REJECTED", at(actual,"trace","0","result","decision"));
 eq(0, at(actual,"trace","0","result","interestRate"));
 }
 @Test void job_000032_0() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R02_PetAgeValidation\nnew\nvalidateBirthDate\tMjAyMC0wMS0wMQ==\tMjAyMy0wMS0wMQ==\n");
 eq(null, at(actual,"trace","0","exception"));
 }
 @Test void job_000032_1() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R02_PetAgeValidation\nnew\nvalidateBirthDate\tMjAyNS0wMS0wMQ==\tMjAyMy0wMS0wMQ==\n");
 eq("IllegalArgumentException", at(actual,"trace","0","exception"));
 }
 @Test void job_000032_2() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R02_PetAgeValidation\nnew\nvalidateBirthDate\tMTk5MC0wMS0wMQ==\tMjAyMy0wMS0wMQ==\n");
 eq("IllegalArgumentException", at(actual,"trace","0","exception"));
 }
 @Test void job_000032_3() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R02_PetAgeValidation\nnew\nvalidateBirthDate\tMTk5My0wMS0wMQ==\tMjAyMy0wMS0wMQ==\n");
 eq(null, at(actual,"trace","0","exception"));
 }
 @Test void job_000033_0() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R02_PetAgeValidation\nnew\nvalidateBirthDate\tMjAyMC0wMS0wMQ==\tMjAyNC0wMS0wMQ==\n");
 eq(null, at(actual,"trace","0","exception"));
 }
 @Test void job_000033_1() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R02_PetAgeValidation\nnew\nvalidateBirthDate\tMjAyNS0wMS0wMQ==\tMjAyNC0wMS0wMQ==\n");
 eq("IllegalArgumentException", at(actual,"trace","0","exception"));
 }
 @Test void job_000035_0() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R05_DiscountShipping\nnew\ncalculatePricing\tR09MRA==\tNTA=\t~\n");
 eq(20, at(actual,"trace","0","result","discountPercentage"));
 eq("FREE", at(actual,"trace","0","result","shippingType"));
 }
 @Test void job_000035_1() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R05_DiscountShipping\nnew\ncalculatePricing\tR09MRA==\tNDkuOTk=\t~\n");
 eq(15, at(actual,"trace","0","result","discountPercentage"));
 eq("STANDARD", at(actual,"trace","0","result","shippingType"));
 }
 @Test void job_000035_2() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R05_DiscountShipping\nnew\ncalculatePricing\tU0lMVkVS\tNzU=\t~\n");
 eq(10, at(actual,"trace","0","result","discountPercentage"));
 eq("FREE", at(actual,"trace","0","result","shippingType"));
 }
 @Test void job_000035_3() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R05_DiscountShipping\nnew\ncalculatePricing\tU0lMVkVS\tMTA=\tU0FWRTU=\n");
 eq(5, at(actual,"trace","0","result","discountPercentage"));
 eq("STANDARD", at(actual,"trace","0","result","shippingType"));
 }
 @Test void job_000035_4() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R05_DiscountShipping\nnew\ncalculatePricing\tQlJPTlpF\tMTAw\t~\n");
 eq(0, at(actual,"trace","0","result","discountPercentage"));
 eq("FREE", at(actual,"trace","0","result","shippingType"));
 }
 @Test void job_000035_5() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R05_DiscountShipping\nnew\ncalculatePricing\tQlJPTlpF\tNTA=\t~\n");
 eq(0, at(actual,"trace","0","result","discountPercentage"));
 eq("STANDARD", at(actual,"trace","0","result","shippingType"));
 }
 @Test void job_000039_0() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R01_Pagination\nnew\nresolvePagination\t~\t~\n");
 eq(null, at(actual,"trace","0","exception"));
 }
 @Test void job_000039_1() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R01_Pagination\nnew\nresolvePagination\tMA==\tMQ==\n");
 eq(null, at(actual,"trace","0","exception"));
 }
 @Test void job_000039_2() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R01_Pagination\nnew\nresolvePagination\tMTAw\tMTAw\n");
 eq(null, at(actual,"trace","0","exception"));
 }
 @Test void job_000039_3() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R01_Pagination\nnew\nresolvePagination\tLTE=\tMjA=\n");
 eq("IllegalArgumentException", at(actual,"trace","0","exception"));
 }
 @Test void job_000039_4() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R01_Pagination\nnew\nresolvePagination\tMA==\tMA==\n");
 eq("IllegalArgumentException", at(actual,"trace","0","exception"));
 }
 @Test void job_000039_5() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R01_Pagination\nnew\nresolvePagination\tMA==\tMTAx\n");
 eq("IllegalArgumentException", at(actual,"trace","0","exception"));
 }
 @Test void job_000046_1() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R12_FlightReservation\nnew\tMw==\nbook\tNQ==\tRklSU1Q=\tZmFsc2U=\tNQ==\n");
 eq(null, at(actual,"trace","0","exception"));
 eq("HOLD", at(actual,"trace","0","snapshot","status"));
 eq(3, at(actual,"trace","0","snapshot","availableSeats"));
 eq("FLIGHT_FULL", at(actual,"trace","0","result","outcome"));
 eq(0.0, at(actual,"trace","0","result","chargedPrice"));
 }
 @Test void job_000046_2() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R12_FlightReservation\nnew\tMTA=\ncheckIn\n");
 eq(null, at(actual,"trace","0","exception"));
 eq("HOLD", at(actual,"trace","0","snapshot","status"));
 eq(10, at(actual,"trace","0","snapshot","availableSeats"));
 eq("INVALID_STATUS", at(actual,"trace","0","result","outcome"));
 eq(0.0, at(actual,"trace","0","result","chargedPrice"));
 }
 @Test void job_000052_0() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R06_InsurancePremium\nnew\nassessRisk\tMzA=\tMTUw\tZmFsc2U=\tdHJ1ZQ==\n");
 eq("DECLINED", at(actual,"trace","0","result","category"));
 eq(0, at(actual,"trace","0","result","surchargePercent"));
 }
 @Test void job_000052_1() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R06_InsurancePremium\nnew\nassessRisk\tMjQ=\tMjAw\tZmFsc2U=\tZmFsc2U=\n");
 eq("HIGH", at(actual,"trace","0","result","category"));
 eq(50, at(actual,"trace","0","result","surchargePercent"));
 }
 @Test void job_000052_2() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R06_InsurancePremium\nnew\nassessRisk\tMTY=\tMTk5\tZmFsc2U=\tZmFsc2U=\n");
 eq("MODERATE", at(actual,"trace","0","result","category"));
 eq(20, at(actual,"trace","0","result","surchargePercent"));
 }
 @Test void job_000052_3() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R06_InsurancePremium\nnew\nassessRisk\tMjU=\tMTAw\tdHJ1ZQ==\tZmFsc2U=\n");
 eq("MODERATE", at(actual,"trace","0","result","category"));
 eq(25, at(actual,"trace","0","result","surchargePercent"));
 }
 @Test void job_000052_4() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R06_InsurancePremium\nnew\nassessRisk\tNTA=\tMTUw\tZmFsc2U=\tZmFsc2U=\n");
 eq("STANDARD", at(actual,"trace","0","result","category"));
 eq(0, at(actual,"trace","0","result","surchargePercent"));
 }
 @Test void job_000054_0() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R08_AccountLockout\nnew\nhandleEvent\tTE9HSU5fU1VDQ0VTUw==\n");
 eq("ACTIVE", at(actual,"trace","0","snapshot","currentState"));
 eq(0, at(actual,"trace","0","snapshot","consecutiveFailedAttempts"));
 eq(null, at(actual,"trace","0","exception"));
 }
 @Test void job_000054_1() throws Exception {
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
 @Test void job_000054_2() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R08_AccountLockout\nnew\nhandleEvent\tUkVRVUlSRV9SRVNFVA==\nhandleEvent\tUkVTRVRfU1VDQ0VTUw==\n");
 eq("PASSWORD_RESET_REQUIRED", at(actual,"trace","0","snapshot","currentState"));
 eq(0, at(actual,"trace","0","snapshot","consecutiveFailedAttempts"));
 eq(null, at(actual,"trace","0","exception"));
 eq("ACTIVE", at(actual,"trace","1","snapshot","currentState"));
 eq(0, at(actual,"trace","1","snapshot","consecutiveFailedAttempts"));
 eq(null, at(actual,"trace","1","exception"));
 }
 @Test void job_000054_3() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R08_AccountLockout\nnew\nhandleEvent\tQURNSU5fU1VTUEVORA==\n");
 eq("SUSPENDED", at(actual,"trace","0","snapshot","currentState"));
 eq(0, at(actual,"trace","0","snapshot","consecutiveFailedAttempts"));
 eq(null, at(actual,"trace","0","exception"));
 }
 @Test void job_000054_4() throws Exception {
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
 @Test void job_000054_5() throws Exception {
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
 @Test void job_000055_1() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R11_EcommerceCheckout\nnew\tMTA=\npreparePayment\tNTA=\tMTAuMA==\tZmFsc2U=\t~\n");
 eq(null, at(actual,"trace","0","exception"));
 eq("CART", at(actual,"trace","0","snapshot","state"));
 eq(10, at(actual,"trace","0","snapshot","stock"));
 eq("OUT_OF_STOCK", at(actual,"trace","0","result","status"));
 eq(0.0, at(actual,"trace","0","result","finalPrice"));
 }
 @Test void job_000055_2() throws Exception {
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
 @Test void job_000055_3() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R11_EcommerceCheckout\nnew\tNQ==\npreparePayment\tMg==\tMTAuMA==\tZmFsc2U=\t~\nconfirmPayment\tZmFsc2U=\tMg==\n");
 eq(null, at(actual,"trace","0","exception"));
 eq("AWAITING_PAYMENT", at(actual,"trace","0","snapshot","state"));
 eq(5, at(actual,"trace","0","snapshot","stock"));
 eq("SUCCESS", at(actual,"trace","0","result","status"));
 eq(20.0, at(actual,"trace","0","result","finalPrice"));
 eq(null, at(actual,"trace","1","exception"));
 eq("ABANDONED", at(actual,"trace","1","snapshot","state"));
 eq(5, at(actual,"trace","1","snapshot","stock"));
 eq("PAYMENT_REJECTED", at(actual,"trace","1","result","status"));
 eq(0.0, at(actual,"trace","1","result","finalPrice"));
 }
 @Test void job_000060_0() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R04_CreditApproval\nnew\nevaluate\tNzUw\tMC4y\tNQ==\n");
 eq("APPROVED_TIER_1", at(actual,"trace","0","result","decision"));
 eq(4.5, at(actual,"trace","0","result","interestRate"));
 }
 @Test void job_000060_1() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R04_CreditApproval\nnew\nevaluate\tNjgw\tMC4z\tMg==\n");
 eq("APPROVED_TIER_2", at(actual,"trace","0","result","decision"));
 eq(6.5, at(actual,"trace","0","result","interestRate"));
 }
 @Test void job_000060_2() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R04_CreditApproval\nnew\nevaluate\tNjgw\tMC40\tMw==\n");
 eq("MANUAL_REVIEW", at(actual,"trace","0","result","decision"));
 eq(0, at(actual,"trace","0","result","interestRate"));
 }
 @Test void job_000060_3() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R04_CreditApproval\nnew\nevaluate\tNjAw\tMC4x\tNQ==\n");
 eq("REJECTED", at(actual,"trace","0","result","decision"));
 eq(0, at(actual,"trace","0","result","interestRate"));
 }
 @Test void job_000060_4() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R04_CreditApproval\nnew\nevaluate\tNzAw\tMC41\tNQ==\n");
 eq("REJECTED", at(actual,"trace","0","result","decision"));
 eq(0, at(actual,"trace","0","result","interestRate"));
 }
 @Test void job_000065_1() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R12_FlightReservation\nnew\tNQ==\nbook\tMQ==\tQlVTSU5FU1M=\tZmFsc2U=\tMTA=\ncheckIn\n");
 eq(null, at(actual,"trace","0","exception"));
 eq("CONFIRMED", at(actual,"trace","0","snapshot","status"));
 eq(4, at(actual,"trace","0","snapshot","availableSeats"));
 eq("SUCCESS", at(actual,"trace","0","result","outcome"));
 eq(600.0, at(actual,"trace","0","result","chargedPrice"));
 eq(null, at(actual,"trace","1","exception"));
 eq("CHECKED_IN", at(actual,"trace","1","snapshot","status"));
 eq(4, at(actual,"trace","1","snapshot","availableSeats"));
 eq("SUCCESS", at(actual,"trace","1","result","outcome"));
 eq(0.0, at(actual,"trace","1","result","chargedPrice"));
 }
 @Test void job_000065_2() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R12_FlightReservation\nnew\tNQ==\nbook\tMg==\tRklSU1Q=\tZmFsc2U=\tMTA=\ncancel\tNw==\tMg==\n");
 eq(null, at(actual,"trace","0","exception"));
 eq("CONFIRMED", at(actual,"trace","0","snapshot","status"));
 eq(3, at(actual,"trace","0","snapshot","availableSeats"));
 eq("SUCCESS", at(actual,"trace","0","result","outcome"));
 eq(2400.0, at(actual,"trace","0","result","chargedPrice"));
 eq(null, at(actual,"trace","1","exception"));
 eq("CANCELLED", at(actual,"trace","1","snapshot","status"));
 eq(5, at(actual,"trace","1","snapshot","availableSeats"));
 eq("CANCELLED_WITH_REFUND", at(actual,"trace","1","result","outcome"));
 eq(0.0, at(actual,"trace","1","result","chargedPrice"));
 }
 @Test void job_000067_0() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R09_SubscriptionLifecycle\nnew\tVFJJQUw=\nhandleEvent\tVVBHUkFERQ==\n");
 eq("ACTIVE", at(actual,"trace","0","snapshot","currentState"));
 eq(null, at(actual,"trace","0","exception"));
 }
 @Test void job_000067_1() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R09_SubscriptionLifecycle\nnew\tVFJJQUw=\nhandleEvent\tQ1lDTEVfRU5E\n");
 eq("EXPIRED", at(actual,"trace","0","snapshot","currentState"));
 eq(null, at(actual,"trace","0","exception"));
 }
 @Test void job_000067_2() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R09_SubscriptionLifecycle\nnew\tVFJJQUw=\nhandleEvent\tVVBHUkFERQ==\nhandleEvent\tUEFZTUVOVF9GQUlMUw==\nhandleEvent\tUEFZTUVOVF9SRUNPVkVSUw==\n");
 eq("ACTIVE", at(actual,"trace","0","snapshot","currentState"));
 eq(null, at(actual,"trace","0","exception"));
 eq("PAST_DUE", at(actual,"trace","1","snapshot","currentState"));
 eq(null, at(actual,"trace","1","exception"));
 eq("ACTIVE", at(actual,"trace","2","snapshot","currentState"));
 eq(null, at(actual,"trace","2","exception"));
 }
 @Test void job_000067_3() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R09_SubscriptionLifecycle\nnew\tVFJJQUw=\nhandleEvent\tVVBHUkFERQ==\nhandleEvent\tVVNFUl9DQU5DRUw=\nhandleEvent\tUkVBQ1RJVkFURQ==\n");
 eq("ACTIVE", at(actual,"trace","0","snapshot","currentState"));
 eq(null, at(actual,"trace","0","exception"));
 eq("CANCELED", at(actual,"trace","1","snapshot","currentState"));
 eq(null, at(actual,"trace","1","exception"));
 eq("ACTIVE", at(actual,"trace","2","snapshot","currentState"));
 eq(null, at(actual,"trace","2","exception"));
 }
 @Test void job_000067_4() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R09_SubscriptionLifecycle\nnew\tVFJJQUw=\nhandleEvent\tVVBHUkFERQ==\nhandleEvent\tUEFZTUVOVF9GQUlMUw==\nhandleEvent\tR1JBQ0VfRVhDRUVERUQ=\n");
 eq("ACTIVE", at(actual,"trace","0","snapshot","currentState"));
 eq(null, at(actual,"trace","0","exception"));
 eq("PAST_DUE", at(actual,"trace","1","snapshot","currentState"));
 eq(null, at(actual,"trace","1","exception"));
 eq("EXPIRED", at(actual,"trace","2","snapshot","currentState"));
 eq(null, at(actual,"trace","2","exception"));
 }
 @Test void job_000067_5() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R09_SubscriptionLifecycle\nnew\tVFJJQUw=\nhandleEvent\tVVBHUkFERQ==\nhandleEvent\tVVNFUl9DQU5DRUw=\nhandleEvent\tQ1lDTEVfRU5E\n");
 eq("ACTIVE", at(actual,"trace","0","snapshot","currentState"));
 eq(null, at(actual,"trace","0","exception"));
 eq("CANCELED", at(actual,"trace","1","snapshot","currentState"));
 eq(null, at(actual,"trace","1","exception"));
 eq("EXPIRED", at(actual,"trace","2","snapshot","currentState"));
 eq(null, at(actual,"trace","2","exception"));
 }
 @Test void job_000075_0() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R06_InsurancePremium\nnew\nassessRisk\tMzA=\tMTUw\tZmFsc2U=\tdHJ1ZQ==\n");
 eq("DECLINED", at(actual,"trace","0","result","category"));
 eq(0, at(actual,"trace","0","result","surchargePercent"));
 }
 @Test void job_000075_1() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R06_InsurancePremium\nnew\nassessRisk\tMjQ=\tMjAw\tZmFsc2U=\tZmFsc2U=\n");
 eq("HIGH", at(actual,"trace","0","result","category"));
 eq(50, at(actual,"trace","0","result","surchargePercent"));
 }
 @Test void job_000075_2() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R06_InsurancePremium\nnew\nassessRisk\tMTY=\tMTAw\tZmFsc2U=\tZmFsc2U=\n");
 eq("MODERATE", at(actual,"trace","0","result","category"));
 eq(20, at(actual,"trace","0","result","surchargePercent"));
 }
 @Test void job_000075_3() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R06_InsurancePremium\nnew\nassessRisk\tMjU=\tMTUw\tdHJ1ZQ==\tZmFsc2U=\n");
 eq("MODERATE", at(actual,"trace","0","result","category"));
 eq(25, at(actual,"trace","0","result","surchargePercent"));
 }
 @Test void job_000075_4() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R06_InsurancePremium\nnew\nassessRisk\tNTA=\tMTUw\tZmFsc2U=\tZmFsc2U=\n");
 eq("STANDARD", at(actual,"trace","0","result","category"));
 eq(0, at(actual,"trace","0","result","surchargePercent"));
 }
 @Test void job_000076_0() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R05_DiscountShipping\nnew\ncalculatePricing\tR09MRA==\tNTA=\t~\n");
 eq(20, at(actual,"trace","0","result","discountPercentage"));
 eq("FREE", at(actual,"trace","0","result","shippingType"));
 }
 @Test void job_000076_1() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R05_DiscountShipping\nnew\ncalculatePricing\tR09MRA==\tNDkuOTk=\t~\n");
 eq(15, at(actual,"trace","0","result","discountPercentage"));
 eq("STANDARD", at(actual,"trace","0","result","shippingType"));
 }
 @Test void job_000076_2() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R05_DiscountShipping\nnew\ncalculatePricing\tU0lMVkVS\tNzU=\t~\n");
 eq(10, at(actual,"trace","0","result","discountPercentage"));
 eq("FREE", at(actual,"trace","0","result","shippingType"));
 }
 @Test void job_000076_3() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R05_DiscountShipping\nnew\ncalculatePricing\tU0lMVkVS\tMTA=\tU0FWRTU=\n");
 eq(5, at(actual,"trace","0","result","discountPercentage"));
 eq("STANDARD", at(actual,"trace","0","result","shippingType"));
 }
 @Test void job_000076_4() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R05_DiscountShipping\nnew\ncalculatePricing\tQlJPTlpF\tMTAw\t~\n");
 eq(0, at(actual,"trace","0","result","discountPercentage"));
 eq("FREE", at(actual,"trace","0","result","shippingType"));
 }
 @Test void job_000076_5() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R05_DiscountShipping\nnew\ncalculatePricing\tQlJPTlpF\tNTA=\t~\n");
 eq(0, at(actual,"trace","0","result","discountPercentage"));
 eq("STANDARD", at(actual,"trace","0","result","shippingType"));
 }
 @Test void job_000082_0() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R03_PhoneValidation\nnew\nvalidatePhoneNumber\tMTIzNDU2Nzg5MA==\n");
 eq(null, at(actual,"trace","0","exception"));
 }
 @Test void job_000082_1() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R03_PhoneValidation\nnew\nvalidatePhoneNumber\tMTIzNDU2Nzg5MDE=\n");
 eq(null, at(actual,"trace","0","exception"));
 }
 @Test void job_000082_2() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R03_PhoneValidation\nnew\nvalidatePhoneNumber\tMTIzNDU2Nzg5\n");
 eq("IllegalArgumentException", at(actual,"trace","0","exception"));
 }
 @Test void job_000082_3() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R03_PhoneValidation\nnew\nvalidatePhoneNumber\tMTIzNDU2Nzg5MDEy\n");
 eq("IllegalArgumentException", at(actual,"trace","0","exception"));
 }
 @Test void job_000082_4() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R03_PhoneValidation\nnew\nvalidatePhoneNumber\tMTIzNDVhNzg5MA==\n");
 eq("IllegalArgumentException", at(actual,"trace","0","exception"));
 }
 @Test void job_000082_5() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R03_PhoneValidation\nnew\nvalidatePhoneNumber\t\n");
 eq("IllegalArgumentException", at(actual,"trace","0","exception"));
 }
 @Test void job_000082_6() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R03_PhoneValidation\nnew\nvalidatePhoneNumber\t~\n");
 eq("IllegalArgumentException", at(actual,"trace","0","exception"));
 }
 @Test void job_000085_0() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R02_PetAgeValidation\nnew\nvalidateBirthDate\tMjAyMC0wMS0wMQ==\tMjAyMy0wMS0wMQ==\n");
 eq(null, at(actual,"trace","0","exception"));
 }
 @Test void job_000085_1() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R02_PetAgeValidation\nnew\nvalidateBirthDate\tMjAyNS0wMS0wMQ==\tMjAyMy0wMS0wMQ==\n");
 eq("IllegalArgumentException", at(actual,"trace","0","exception"));
 }
 @Test void job_000085_2() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R02_PetAgeValidation\nnew\nvalidateBirthDate\tMTk5MC0wMS0wMQ==\tMjAyMy0wMS0wMQ==\n");
 eq("IllegalArgumentException", at(actual,"trace","0","exception"));
 }
 @Test void job_000085_3() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R02_PetAgeValidation\nnew\nvalidateBirthDate\tMTk5My0wMS0wMQ==\tMjAyMy0wMS0wMQ==\n");
 eq(null, at(actual,"trace","0","exception"));
 }
 @Test void job_000085_4() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R02_PetAgeValidation\nnew\nvalidateBirthDate\t~\tMjAyMy0wMS0wMQ==\n");
 eq("IllegalArgumentException", at(actual,"trace","0","exception"));
 }
 @Test void job_000090_0() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R04_CreditApproval\nnew\nevaluate\tNzIw\tMC4zNQ==\tMA==\n");
 eq("APPROVED_TIER_1", at(actual,"trace","0","result","decision"));
 eq(4.5, at(actual,"trace","0","result","interestRate"));
 }
 @Test void job_000090_1() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R04_CreditApproval\nnew\nevaluate\tNjUw\tMC4zNQ==\tMg==\n");
 eq("APPROVED_TIER_2", at(actual,"trace","0","result","decision"));
 eq(6.5, at(actual,"trace","0","result","interestRate"));
 }
 @Test void job_000090_2() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R04_CreditApproval\nnew\nevaluate\tNjUw\tMC40NQ==\tMw==\n");
 eq("MANUAL_REVIEW", at(actual,"trace","0","result","decision"));
 eq(0, at(actual,"trace","0","result","interestRate"));
 }
 @Test void job_000090_3() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R04_CreditApproval\nnew\nevaluate\tNjQ5\tMC4x\tNQ==\n");
 eq("REJECTED", at(actual,"trace","0","result","decision"));
 eq(0, at(actual,"trace","0","result","interestRate"));
 }
 @Test void job_000090_4() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R04_CreditApproval\nnew\nevaluate\tODAw\tMC40Ng==\tMTA=\n");
 eq("REJECTED", at(actual,"trace","0","result","decision"));
 eq(0, at(actual,"trace","0","result","interestRate"));
 }
 @Test void job_000093_0() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R07_OrderLifecycle\nnew\tQ1JFQVRFRA==\nhandleEvent\tUEFZ\n");
 eq("PAID", at(actual,"trace","0","snapshot","currentState"));
 eq(null, at(actual,"trace","0","exception"));
 }
 @Test void job_000093_1() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R07_OrderLifecycle\nnew\tQ1JFQVRFRA==\nhandleEvent\tQ0FOQ0VM\n");
 eq("CANCELLED", at(actual,"trace","0","snapshot","currentState"));
 eq(null, at(actual,"trace","0","exception"));
 }
 @Test void job_000093_2() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R07_OrderLifecycle\nnew\tQ1JFQVRFRA==\nhandleEvent\tUEFZ\nhandleEvent\tRlVMRklMTA==\n");
 eq("PAID", at(actual,"trace","0","snapshot","currentState"));
 eq(null, at(actual,"trace","0","exception"));
 eq("FULFILLED", at(actual,"trace","1","snapshot","currentState"));
 eq(null, at(actual,"trace","1","exception"));
 }
 @Test void job_000093_3() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R07_OrderLifecycle\nnew\tQ1JFQVRFRA==\nhandleEvent\tUEFZ\nhandleEvent\tQ0FOQ0VM\n");
 eq("PAID", at(actual,"trace","0","snapshot","currentState"));
 eq(null, at(actual,"trace","0","exception"));
 eq("REFUNDED", at(actual,"trace","1","snapshot","currentState"));
 eq(null, at(actual,"trace","1","exception"));
 }
 @Test void job_000093_4() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R07_OrderLifecycle\nnew\tQ1JFQVRFRA==\nhandleEvent\tRlVMRklMTA==\n");
 eq("CREATED", at(actual,"trace","0","snapshot","currentState"));
 eq("IllegalStateException", at(actual,"trace","0","exception"));
 }
 @Test void job_000093_5() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R07_OrderLifecycle\nnew\tQ1JFQVRFRA==\nhandleEvent\tQ0FOQ0VM\nhandleEvent\tUEFZ\n");
 eq("CANCELLED", at(actual,"trace","0","snapshot","currentState"));
 eq(null, at(actual,"trace","0","exception"));
 eq("CANCELLED", at(actual,"trace","1","snapshot","currentState"));
 eq("IllegalStateException", at(actual,"trace","1","exception"));
 }
 @Test void job_000095_0() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R09_SubscriptionLifecycle\nnew\tVFJJQUw=\nhandleEvent\tVVBHUkFERQ==\n");
 eq("ACTIVE", at(actual,"trace","0","snapshot","currentState"));
 eq(null, at(actual,"trace","0","exception"));
 }
 @Test void job_000095_1() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R09_SubscriptionLifecycle\nnew\tVFJJQUw=\nhandleEvent\tQ1lDTEVfRU5E\n");
 eq("EXPIRED", at(actual,"trace","0","snapshot","currentState"));
 eq(null, at(actual,"trace","0","exception"));
 }
 @Test void job_000095_2() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R09_SubscriptionLifecycle\nnew\tVFJJQUw=\nhandleEvent\tVVBHUkFERQ==\nhandleEvent\tUEFZTUVOVF9GQUlMUw==\nhandleEvent\tUEFZTUVOVF9SRUNPVkVSUw==\nhandleEvent\tVVNFUl9DQU5DRUw=\n");
 eq("ACTIVE", at(actual,"trace","0","snapshot","currentState"));
 eq(null, at(actual,"trace","0","exception"));
 eq("PAST_DUE", at(actual,"trace","1","snapshot","currentState"));
 eq(null, at(actual,"trace","1","exception"));
 eq("ACTIVE", at(actual,"trace","2","snapshot","currentState"));
 eq(null, at(actual,"trace","2","exception"));
 eq("CANCELED", at(actual,"trace","3","snapshot","currentState"));
 eq(null, at(actual,"trace","3","exception"));
 }
 @Test void job_000095_3() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R09_SubscriptionLifecycle\nnew\tVFJJQUw=\nhandleEvent\tVVBHUkFERQ==\nhandleEvent\tUEFZTUVOVF9GQUlMUw==\nhandleEvent\tR1JBQ0VfRVhDRUVERUQ=\n");
 eq("ACTIVE", at(actual,"trace","0","snapshot","currentState"));
 eq(null, at(actual,"trace","0","exception"));
 eq("PAST_DUE", at(actual,"trace","1","snapshot","currentState"));
 eq(null, at(actual,"trace","1","exception"));
 eq("EXPIRED", at(actual,"trace","2","snapshot","currentState"));
 eq(null, at(actual,"trace","2","exception"));
 }
 @Test void job_000095_4() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R09_SubscriptionLifecycle\nnew\tVFJJQUw=\nhandleEvent\tVVBHUkFERQ==\nhandleEvent\tVVNFUl9DQU5DRUw=\nhandleEvent\tUkVBQ1RJVkFURQ==\nhandleEvent\tVVNFUl9DQU5DRUw=\nhandleEvent\tQ1lDTEVfRU5E\n");
 eq("ACTIVE", at(actual,"trace","0","snapshot","currentState"));
 eq(null, at(actual,"trace","0","exception"));
 eq("CANCELED", at(actual,"trace","1","snapshot","currentState"));
 eq(null, at(actual,"trace","1","exception"));
 eq("ACTIVE", at(actual,"trace","2","snapshot","currentState"));
 eq(null, at(actual,"trace","2","exception"));
 eq("CANCELED", at(actual,"trace","3","snapshot","currentState"));
 eq(null, at(actual,"trace","3","exception"));
 eq("EXPIRED", at(actual,"trace","4","snapshot","currentState"));
 eq(null, at(actual,"trace","4","exception"));
 }
 @Test void job_000095_5() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R09_SubscriptionLifecycle\nnew\tVFJJQUw=\nhandleEvent\tUEFZTUVOVF9GQUlMUw==\n");
 eq("TRIAL", at(actual,"trace","0","snapshot","currentState"));
 eq("IllegalStateException", at(actual,"trace","0","exception"));
 }
 @Test void job_000109_0() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R11_EcommerceCheckout\nnew\tMTA=\npreparePayment\tMQ==\tMTAuMA==\tZmFsc2U=\t~\n");
 eq(null, at(actual,"trace","0","exception"));
 eq("AWAITING_PAYMENT", at(actual,"trace","0","snapshot","state"));
 eq(10, at(actual,"trace","0","snapshot","stock"));
 eq("SUCCESS", at(actual,"trace","0","result","status"));
 eq(10.0, at(actual,"trace","0","result","finalPrice"));
 }
 @Test void job_000109_1() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R11_EcommerceCheckout\nnew\tMg==\npreparePayment\tNQ==\tMTAuMA==\tZmFsc2U=\t~\n");
 eq(null, at(actual,"trace","0","exception"));
 eq("CART", at(actual,"trace","0","snapshot","state"));
 eq(2, at(actual,"trace","0","snapshot","stock"));
 eq("OUT_OF_STOCK", at(actual,"trace","0","result","status"));
 eq(0, at(actual,"trace","0","result","finalPrice"));
 }
 @Test void job_000109_3() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R11_EcommerceCheckout\nnew\tNQ==\npreparePayment\tMQ==\tMTAuMA==\tZmFsc2U=\t~\nconfirmPayment\tZmFsc2U=\tMQ==\n");
 eq(null, at(actual,"trace","0","exception"));
 eq("AWAITING_PAYMENT", at(actual,"trace","0","snapshot","state"));
 eq(5, at(actual,"trace","0","snapshot","stock"));
 eq("SUCCESS", at(actual,"trace","0","result","status"));
 eq(10.0, at(actual,"trace","0","result","finalPrice"));
 eq(null, at(actual,"trace","1","exception"));
 eq("ABANDONED", at(actual,"trace","1","snapshot","state"));
 eq(5, at(actual,"trace","1","snapshot","stock"));
 eq("PAYMENT_REJECTED", at(actual,"trace","1","result","status"));
 eq(0, at(actual,"trace","1","result","finalPrice"));
 }
 @Test void job_000112_1() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R12_FlightReservation\nnew\tMw==\nbook\tNQ==\tRklSU1Q=\tZmFsc2U=\tMjA=\n");
 eq(null, at(actual,"trace","0","exception"));
 eq("HOLD", at(actual,"trace","0","snapshot","status"));
 eq(3, at(actual,"trace","0","snapshot","availableSeats"));
 eq("FLIGHT_FULL", at(actual,"trace","0","result","outcome"));
 eq(0.0, at(actual,"trace","0","result","chargedPrice"));
 }
 @Test void job_000113_0() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R11_EcommerceCheckout\nnew\tMTA=\npreparePayment\tMQ==\tMTAuMA==\tZmFsc2U=\t~\n");
 eq(null, at(actual,"trace","0","exception"));
 eq("AWAITING_PAYMENT", at(actual,"trace","0","snapshot","state"));
 eq(10, at(actual,"trace","0","snapshot","stock"));
 eq("SUCCESS", at(actual,"trace","0","result","status"));
 eq(10.0, at(actual,"trace","0","result","finalPrice"));
 }
 @Test void job_000113_1() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R11_EcommerceCheckout\nnew\tMTA=\npreparePayment\tMA==\tMTAuMA==\tZmFsc2U=\t~\n");
 eq(null, at(actual,"trace","0","exception"));
 eq("CART", at(actual,"trace","0","snapshot","state"));
 eq(10, at(actual,"trace","0","snapshot","stock"));
 eq("INVALID_QUANTITY", at(actual,"trace","0","result","status"));
 eq(0.0, at(actual,"trace","0","result","finalPrice"));
 }
 @Test void job_000113_2() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R11_EcommerceCheckout\nnew\tMg==\npreparePayment\tNQ==\tMTAuMA==\tZmFsc2U=\t~\n");
 eq(null, at(actual,"trace","0","exception"));
 eq("CART", at(actual,"trace","0","snapshot","state"));
 eq(2, at(actual,"trace","0","snapshot","stock"));
 eq("OUT_OF_STOCK", at(actual,"trace","0","result","status"));
 eq(0.0, at(actual,"trace","0","result","finalPrice"));
 }
 @Test void job_000113_3() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R11_EcommerceCheckout\nnew\tMTA=\npreparePayment\tMg==\tMTAuMA==\tZmFsc2U=\t~\nconfirmPayment\tdHJ1ZQ==\tMg==\n");
 eq(null, at(actual,"trace","0","exception"));
 eq("AWAITING_PAYMENT", at(actual,"trace","0","snapshot","state"));
 eq(10, at(actual,"trace","0","snapshot","stock"));
 eq("SUCCESS", at(actual,"trace","0","result","status"));
 eq(20.0, at(actual,"trace","0","result","finalPrice"));
 eq(null, at(actual,"trace","1","exception"));
 eq("COMPLETED", at(actual,"trace","1","snapshot","state"));
 eq(8, at(actual,"trace","1","snapshot","stock"));
 eq("SUCCESS", at(actual,"trace","1","result","status"));
 eq(0.0, at(actual,"trace","1","result","finalPrice"));
 }
 @Test void job_000113_4() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R11_EcommerceCheckout\nnew\tMTA=\npreparePayment\tMg==\tMTAuMA==\tZmFsc2U=\t~\nconfirmPayment\tZmFsc2U=\tMg==\n");
 eq(null, at(actual,"trace","0","exception"));
 eq("AWAITING_PAYMENT", at(actual,"trace","0","snapshot","state"));
 eq(10, at(actual,"trace","0","snapshot","stock"));
 eq("SUCCESS", at(actual,"trace","0","result","status"));
 eq(20.0, at(actual,"trace","0","result","finalPrice"));
 eq(null, at(actual,"trace","1","exception"));
 eq("ABANDONED", at(actual,"trace","1","snapshot","state"));
 eq(10, at(actual,"trace","1","snapshot","stock"));
 eq("PAYMENT_REJECTED", at(actual,"trace","1","result","status"));
 eq(0.0, at(actual,"trace","1","result","finalPrice"));
 }
 @Test void job_000118_0() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R10_ATMWithdrawal\nnew\tMTAw\tMTAw\nenterPin\tMTIzNA==\tMTIzNA==\nrequestWithdrawal\tMjA=\n");
 eq(null, at(actual,"trace","0","exception"));
 eq("PIN_VERIFIED", at(actual,"trace","0","snapshot","cardState"));
 eq(0, at(actual,"trace","0","snapshot","pinAttempts"));
 eq(100, at(actual,"trace","0","snapshot","balance"));
 eq(100, at(actual,"trace","0","snapshot","dailyLimitRemaining"));
 eq(null, at(actual,"trace","0","result","status"));
 eq(0, at(actual,"trace","0","result","dispensedAmount") == null ? 0 : at(actual,"trace","0","result","dispensedAmount"));
 eq(null, at(actual,"trace","1","exception"));
 eq("PIN_VERIFIED", at(actual,"trace","1","snapshot","cardState"));
 eq(0, at(actual,"trace","1","snapshot","pinAttempts"));
 eq(80, at(actual,"trace","1","snapshot","balance"));
 eq(80, at(actual,"trace","1","snapshot","dailyLimitRemaining"));
 eq("SUCCESS", at(actual,"trace","1","result","status"));
 eq(20, at(actual,"trace","1","result","dispensedAmount") == null ? 0 : at(actual,"trace","1","result","dispensedAmount"));
 }
 @Test void job_000118_1() throws Exception {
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
 @Test void job_000118_2() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R10_ATMWithdrawal\nnew\tNTA=\tMjAw\nenterPin\tMTIzNA==\tMTIzNA==\nrequestWithdrawal\tMTAw\n");
 eq(null, at(actual,"trace","0","exception"));
 eq("PIN_VERIFIED", at(actual,"trace","0","snapshot","cardState"));
 eq(0, at(actual,"trace","0","snapshot","pinAttempts"));
 eq(50, at(actual,"trace","0","snapshot","balance"));
 eq(200, at(actual,"trace","0","snapshot","dailyLimitRemaining"));
 eq(null, at(actual,"trace","0","result","status"));
 eq(0, at(actual,"trace","0","result","dispensedAmount") == null ? 0 : at(actual,"trace","0","result","dispensedAmount"));
 eq(null, at(actual,"trace","1","exception"));
 eq("PIN_VERIFIED", at(actual,"trace","1","snapshot","cardState"));
 eq(0, at(actual,"trace","1","snapshot","pinAttempts"));
 eq(50, at(actual,"trace","1","snapshot","balance"));
 eq(200, at(actual,"trace","1","snapshot","dailyLimitRemaining"));
 eq("INSUFFICIENT_FUNDS", at(actual,"trace","1","result","status"));
 eq(0, at(actual,"trace","1","result","dispensedAmount") == null ? 0 : at(actual,"trace","1","result","dispensedAmount"));
 }
 @Test void job_000118_3() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R10_ATMWithdrawal\nnew\tMTAw\tMTAw\nrequestWithdrawal\tMjA=\n");
 eq(null, at(actual,"trace","0","exception"));
 eq("INSERTED", at(actual,"trace","0","snapshot","cardState"));
 eq(0, at(actual,"trace","0","snapshot","pinAttempts"));
 eq(100, at(actual,"trace","0","snapshot","balance"));
 eq(100, at(actual,"trace","0","snapshot","dailyLimitRemaining"));
 eq("CARD_NOT_VERIFIED", at(actual,"trace","0","result","status"));
 eq(0, at(actual,"trace","0","result","dispensedAmount") == null ? 0 : at(actual,"trace","0","result","dispensedAmount"));
 }
 @Test void job_000119_0() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R03_PhoneValidation\nnew\nvalidatePhoneNumber\tMTIzNDU2Nzg5MA==\n");
 eq(null, at(actual,"trace","0","exception"));
 }
 @Test void job_000119_1() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R03_PhoneValidation\nnew\nvalidatePhoneNumber\tMTIzNDU2Nzg5MDE=\n");
 eq(null, at(actual,"trace","0","exception"));
 }
 @Test void job_000119_2() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R03_PhoneValidation\nnew\nvalidatePhoneNumber\tMTIzNDU2Nzg5\n");
 eq("IllegalArgumentException", at(actual,"trace","0","exception"));
 }
 @Test void job_000119_3() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R03_PhoneValidation\nnew\nvalidatePhoneNumber\tMTIzNDU2Nzg5MDEy\n");
 eq("IllegalArgumentException", at(actual,"trace","0","exception"));
 }
 @Test void job_000119_4() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R03_PhoneValidation\nnew\nvalidatePhoneNumber\tMTIzNDVhYmNkZQ==\n");
 eq("IllegalArgumentException", at(actual,"trace","0","exception"));
 }
 @Test void job_000119_5() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R03_PhoneValidation\nnew\nvalidatePhoneNumber\t\n");
 eq("IllegalArgumentException", at(actual,"trace","0","exception"));
 }
 @Test void job_000119_6() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R03_PhoneValidation\nnew\nvalidatePhoneNumber\t~\n");
 eq("IllegalArgumentException", at(actual,"trace","0","exception"));
 }
 @Test void job_000129_0() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R05_DiscountShipping\nnew\ncalculatePricing\tR09MRA==\tNTAuMA==\t~\n");
 eq(20, at(actual,"trace","0","result","discountPercentage"));
 eq("FREE", at(actual,"trace","0","result","shippingType"));
 }
 @Test void job_000129_1() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R05_DiscountShipping\nnew\ncalculatePricing\tR09MRA==\tNDkuOTk=\t~\n");
 eq(15, at(actual,"trace","0","result","discountPercentage"));
 eq("STANDARD", at(actual,"trace","0","result","shippingType"));
 }
 @Test void job_000129_2() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R05_DiscountShipping\nnew\ncalculatePricing\tU0lMVkVS\tNzUuMA==\t~\n");
 eq(10, at(actual,"trace","0","result","discountPercentage"));
 eq("FREE", at(actual,"trace","0","result","shippingType"));
 }
 @Test void job_000129_3() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R05_DiscountShipping\nnew\ncalculatePricing\tU0lMVkVS\tNTAuMA==\tU0FWRTU=\n");
 eq(5, at(actual,"trace","0","result","discountPercentage"));
 eq("STANDARD", at(actual,"trace","0","result","shippingType"));
 }
 @Test void job_000129_4() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R05_DiscountShipping\nnew\ncalculatePricing\tQlJPTlpF\tMTAwLjA=\t~\n");
 eq(0, at(actual,"trace","0","result","discountPercentage"));
 eq("FREE", at(actual,"trace","0","result","shippingType"));
 }
 @Test void job_000129_5() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R05_DiscountShipping\nnew\ncalculatePricing\tQlJPTlpF\tMTAuMA==\t~\n");
 eq(0, at(actual,"trace","0","result","discountPercentage"));
 eq("STANDARD", at(actual,"trace","0","result","shippingType"));
 }
 @Test void job_000133_0() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R06_InsurancePremium\nnew\nassessRisk\tMzA=\tMTUw\tZmFsc2U=\tdHJ1ZQ==\n");
 eq("DECLINED", at(actual,"trace","0","result","category"));
 eq(0, at(actual,"trace","0","result","surchargePercent"));
 }
 @Test void job_000133_1() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R06_InsurancePremium\nnew\nassessRisk\tMjQ=\tMjAw\tZmFsc2U=\tZmFsc2U=\n");
 eq("HIGH", at(actual,"trace","0","result","category"));
 eq(50, at(actual,"trace","0","result","surchargePercent"));
 }
 @Test void job_000133_2() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R06_InsurancePremium\nnew\nassessRisk\tMTY=\tMTk5\tZmFsc2U=\tZmFsc2U=\n");
 eq("MODERATE", at(actual,"trace","0","result","category"));
 eq(20, at(actual,"trace","0","result","surchargePercent"));
 }
 @Test void job_000133_3() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R06_InsurancePremium\nnew\nassessRisk\tMjU=\tMTAw\tdHJ1ZQ==\tZmFsc2U=\n");
 eq("MODERATE", at(actual,"trace","0","result","category"));
 eq(25, at(actual,"trace","0","result","surchargePercent"));
 }
 @Test void job_000133_4() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R06_InsurancePremium\nnew\nassessRisk\tMTAw\tNTAw\tZmFsc2U=\tZmFsc2U=\n");
 eq("STANDARD", at(actual,"trace","0","result","category"));
 eq(0, at(actual,"trace","0","result","surchargePercent"));
 }
 @Test void job_000134_0() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R10_ATMWithdrawal\nnew\tMTAw\tMTAw\nenterPin\tMTIzNA==\tMTIzNA==\nrequestWithdrawal\tMjA=\n");
 eq(null, at(actual,"trace","0","exception"));
 eq("PIN_VERIFIED", at(actual,"trace","0","snapshot","cardState"));
 eq(0, at(actual,"trace","0","snapshot","pinAttempts"));
 eq(100, at(actual,"trace","0","snapshot","balance"));
 eq(100, at(actual,"trace","0","snapshot","dailyLimitRemaining"));
 eq(null, at(actual,"trace","0","result","status"));
 eq(0, at(actual,"trace","0","result","dispensedAmount") == null ? 0 : at(actual,"trace","0","result","dispensedAmount"));
 eq(null, at(actual,"trace","1","exception"));
 eq("PIN_VERIFIED", at(actual,"trace","1","snapshot","cardState"));
 eq(0, at(actual,"trace","1","snapshot","pinAttempts"));
 eq(80, at(actual,"trace","1","snapshot","balance"));
 eq(80, at(actual,"trace","1","snapshot","dailyLimitRemaining"));
 eq("SUCCESS", at(actual,"trace","1","result","status"));
 eq(20, at(actual,"trace","1","result","dispensedAmount") == null ? 0 : at(actual,"trace","1","result","dispensedAmount"));
 }
 @Test void job_000134_1() throws Exception {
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
 @Test void job_000134_2() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R10_ATMWithdrawal\nnew\tMTAw\tMTAw\nenterPin\tMTIzNA==\tMTIzNA==\nrequestWithdrawal\tMTU=\n");
 eq(null, at(actual,"trace","0","exception"));
 eq("PIN_VERIFIED", at(actual,"trace","0","snapshot","cardState"));
 eq(0, at(actual,"trace","0","snapshot","pinAttempts"));
 eq(100, at(actual,"trace","0","snapshot","balance"));
 eq(100, at(actual,"trace","0","snapshot","dailyLimitRemaining"));
 eq(null, at(actual,"trace","0","result","status"));
 eq(0, at(actual,"trace","0","result","dispensedAmount") == null ? 0 : at(actual,"trace","0","result","dispensedAmount"));
 eq(null, at(actual,"trace","1","exception"));
 eq("PIN_VERIFIED", at(actual,"trace","1","snapshot","cardState"));
 eq(0, at(actual,"trace","1","snapshot","pinAttempts"));
 eq(100, at(actual,"trace","1","snapshot","balance"));
 eq(100, at(actual,"trace","1","snapshot","dailyLimitRemaining"));
 eq("INVALID_AMOUNT", at(actual,"trace","1","result","status"));
 eq(0, at(actual,"trace","1","result","dispensedAmount") == null ? 0 : at(actual,"trace","1","result","dispensedAmount"));
 }
 @Test void job_000153_0() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R06_InsurancePremium\nnew\nassessRisk\tMzA=\tMTAw\tZmFsc2U=\tdHJ1ZQ==\n");
 eq("DECLINED", at(actual,"trace","0","result","category"));
 eq(0, at(actual,"trace","0","result","surchargePercent"));
 }
 @Test void job_000153_1() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R06_InsurancePremium\nnew\nassessRisk\tMjQ=\tMjAw\tZmFsc2U=\tZmFsc2U=\n");
 eq("HIGH", at(actual,"trace","0","result","category"));
 eq(50, at(actual,"trace","0","result","surchargePercent"));
 }
 @Test void job_000153_2() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R06_InsurancePremium\nnew\nassessRisk\tMTY=\tMTk5\tZmFsc2U=\tZmFsc2U=\n");
 eq("MODERATE", at(actual,"trace","0","result","category"));
 eq(20, at(actual,"trace","0","result","surchargePercent"));
 }
 @Test void job_000153_3() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R06_InsurancePremium\nnew\nassessRisk\tMjU=\tMTAw\tdHJ1ZQ==\tZmFsc2U=\n");
 eq("MODERATE", at(actual,"trace","0","result","category"));
 eq(25, at(actual,"trace","0","result","surchargePercent"));
 }
 @Test void job_000153_4() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R06_InsurancePremium\nnew\nassessRisk\tMTAw\tNTAw\tZmFsc2U=\tZmFsc2U=\n");
 eq("STANDARD", at(actual,"trace","0","result","category"));
 eq(0, at(actual,"trace","0","result","surchargePercent"));
 }
 @Test void job_000156_1() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R11_EcommerceCheckout\nnew\tNDA=\npreparePayment\tNTA=\tMTAuMA==\tZmFsc2U=\t~\n");
 eq(null, at(actual,"trace","0","exception"));
 eq("CART", at(actual,"trace","0","snapshot","state"));
 eq(40, at(actual,"trace","0","snapshot","stock"));
 eq("OUT_OF_STOCK", at(actual,"trace","0","result","status"));
 eq(0.0, at(actual,"trace","0","result","finalPrice"));
 }
 @Test void job_000156_2() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R11_EcommerceCheckout\nnew\tMTA=\npreparePayment\tMA==\tMTAuMA==\tZmFsc2U=\t~\n");
 eq(null, at(actual,"trace","0","exception"));
 eq("CART", at(actual,"trace","0","snapshot","state"));
 eq(10, at(actual,"trace","0","snapshot","stock"));
 eq("INVALID_QUANTITY", at(actual,"trace","0","result","status"));
 eq(0.0, at(actual,"trace","0","result","finalPrice"));
 }
 @Test void job_000157_0() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R12_FlightReservation\nnew\tMTA=\nbook\tMg==\tRUNPTk9NWQ==\tZmFsc2U=\tMjA=\n");
 eq(null, at(actual,"trace","0","exception"));
 eq("CONFIRMED", at(actual,"trace","0","snapshot","status"));
 eq(8, at(actual,"trace","0","snapshot","availableSeats"));
 eq("SUCCESS", at(actual,"trace","0","result","outcome"));
 eq(360.0, at(actual,"trace","0","result","chargedPrice"));
 }
 @Test void job_000157_1() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R12_FlightReservation\nnew\tMg==\nbook\tNQ==\tQlVTSU5FU1M=\tdHJ1ZQ==\tMTA=\n");
 eq(null, at(actual,"trace","0","exception"));
 eq("HOLD", at(actual,"trace","0","snapshot","status"));
 eq(2, at(actual,"trace","0","snapshot","availableSeats"));
 eq("FLIGHT_FULL", at(actual,"trace","0","result","outcome"));
 eq(0.0, at(actual,"trace","0","result","chargedPrice"));
 }
 @Test void job_000157_2() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R12_FlightReservation\nnew\tNQ==\nbook\tMQ==\tRklSU1Q=\tZmFsc2U=\tMzA=\ncancel\tNw==\tMQ==\n");
 eq(null, at(actual,"trace","0","exception"));
 eq("CONFIRMED", at(actual,"trace","0","snapshot","status"));
 eq(4, at(actual,"trace","0","snapshot","availableSeats"));
 eq("SUCCESS", at(actual,"trace","0","result","outcome"));
 eq(1080.0, at(actual,"trace","0","result","chargedPrice"));
 eq(null, at(actual,"trace","1","exception"));
 eq("CANCELLED", at(actual,"trace","1","snapshot","status"));
 eq(5, at(actual,"trace","1","snapshot","availableSeats"));
 eq("CANCELLED_WITH_REFUND", at(actual,"trace","1","result","outcome"));
 eq(0.0, at(actual,"trace","1","result","chargedPrice"));
 }
 @Test void job_000157_3() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R12_FlightReservation\nnew\tMTA=\ncheckIn\n");
 eq(null, at(actual,"trace","0","exception"));
 eq("HOLD", at(actual,"trace","0","snapshot","status"));
 eq(10, at(actual,"trace","0","snapshot","availableSeats"));
 eq("INVALID_STATUS", at(actual,"trace","0","result","outcome"));
 eq(0.0, at(actual,"trace","0","result","chargedPrice"));
 }
 @Test void job_000160_0() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R04_CreditApproval\nnew\nevaluate\tNzIw\tMC4zNQ==\tMA==\n");
 eq("APPROVED_TIER_1", at(actual,"trace","0","result","decision"));
 eq(4.5, at(actual,"trace","0","result","interestRate"));
 }
 @Test void job_000160_1() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R04_CreditApproval\nnew\nevaluate\tNjUw\tMC4zNQ==\tMg==\n");
 eq("APPROVED_TIER_2", at(actual,"trace","0","result","decision"));
 eq(6.5, at(actual,"trace","0","result","interestRate"));
 }
 @Test void job_000160_2() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R04_CreditApproval\nnew\nevaluate\tNjUw\tMC40NQ==\tMw==\n");
 eq("MANUAL_REVIEW", at(actual,"trace","0","result","decision"));
 eq(0, at(actual,"trace","0","result","interestRate"));
 }
 @Test void job_000160_3() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R04_CreditApproval\nnew\nevaluate\tNjQ5\tMC4x\tNQ==\n");
 eq("REJECTED", at(actual,"trace","0","result","decision"));
 eq(0, at(actual,"trace","0","result","interestRate"));
 }
 @Test void job_000160_4() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R04_CreditApproval\nnew\nevaluate\tNzUw\tMC40Ng==\tMTA=\n");
 eq("REJECTED", at(actual,"trace","0","result","decision"));
 eq(0, at(actual,"trace","0","result","interestRate"));
 }
 @Test void job_000161_0() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R08_AccountLockout\nnew\nhandleEvent\tTE9HSU5fU1VDQ0VTUw==\n");
 eq("ACTIVE", at(actual,"trace","0","snapshot","currentState"));
 eq(0, at(actual,"trace","0","snapshot","consecutiveFailedAttempts"));
 eq(null, at(actual,"trace","0","exception"));
 }
 @Test void job_000161_1() throws Exception {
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
 @Test void job_000161_2() throws Exception {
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
 @Test void job_000161_3() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R08_AccountLockout\nnew\nhandleEvent\tUkVRVUlSRV9SRVNFVA==\nhandleEvent\tUkVTRVRfU1VDQ0VTUw==\n");
 eq("PASSWORD_RESET_REQUIRED", at(actual,"trace","0","snapshot","currentState"));
 eq(0, at(actual,"trace","0","snapshot","consecutiveFailedAttempts"));
 eq(null, at(actual,"trace","0","exception"));
 eq("ACTIVE", at(actual,"trace","1","snapshot","currentState"));
 eq(0, at(actual,"trace","1","snapshot","consecutiveFailedAttempts"));
 eq(null, at(actual,"trace","1","exception"));
 }
 @Test void job_000161_4() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R08_AccountLockout\nnew\nhandleEvent\tQURNSU5fU1VTUEVORA==\n");
 eq("SUSPENDED", at(actual,"trace","0","snapshot","currentState"));
 eq(0, at(actual,"trace","0","snapshot","consecutiveFailedAttempts"));
 eq(null, at(actual,"trace","0","exception"));
 }
 @Test void job_000162_0() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R01_Pagination\nnew\nresolvePagination\t~\t~\n");
 eq(null, at(actual,"trace","0","exception"));
 }
 @Test void job_000162_1() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R01_Pagination\nnew\nresolvePagination\tMA==\tMjA=\n");
 eq(null, at(actual,"trace","0","exception"));
 }
 @Test void job_000162_2() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R01_Pagination\nnew\nresolvePagination\tNQ==\tMQ==\n");
 eq(null, at(actual,"trace","0","exception"));
 }
 @Test void job_000162_3() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R01_Pagination\nnew\nresolvePagination\tNQ==\tMTAw\n");
 eq(null, at(actual,"trace","0","exception"));
 }
 @Test void job_000162_4() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R01_Pagination\nnew\nresolvePagination\tLTE=\tMjA=\n");
 eq("IllegalArgumentException", at(actual,"trace","0","exception"));
 }
 @Test void job_000162_5() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R01_Pagination\nnew\nresolvePagination\tMA==\tMA==\n");
 eq("IllegalArgumentException", at(actual,"trace","0","exception"));
 }
 @Test void job_000162_6() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R01_Pagination\nnew\nresolvePagination\tMA==\tMTAx\n");
 eq("IllegalArgumentException", at(actual,"trace","0","exception"));
 }
 @Test void job_000164_0() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R08_AccountLockout\nnew\nhandleEvent\tTE9HSU5fU1VDQ0VTUw==\n");
 eq("ACTIVE", at(actual,"trace","0","snapshot","currentState"));
 eq(0, at(actual,"trace","0","snapshot","consecutiveFailedAttempts"));
 eq(null, at(actual,"trace","0","exception"));
 }
 @Test void job_000164_1() throws Exception {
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
 @Test void job_000164_2() throws Exception {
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
 @Test void job_000164_3() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R08_AccountLockout\nnew\nhandleEvent\tUkVRVUlSRV9SRVNFVA==\nhandleEvent\tUkVTRVRfU1VDQ0VTUw==\n");
 eq("PASSWORD_RESET_REQUIRED", at(actual,"trace","0","snapshot","currentState"));
 eq(0, at(actual,"trace","0","snapshot","consecutiveFailedAttempts"));
 eq(null, at(actual,"trace","0","exception"));
 eq("ACTIVE", at(actual,"trace","1","snapshot","currentState"));
 eq(0, at(actual,"trace","1","snapshot","consecutiveFailedAttempts"));
 eq(null, at(actual,"trace","1","exception"));
 }
 @Test void job_000164_4() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R08_AccountLockout\nnew\nhandleEvent\tQURNSU5fU1VTUEVORA==\n");
 eq("SUSPENDED", at(actual,"trace","0","snapshot","currentState"));
 eq(0, at(actual,"trace","0","snapshot","consecutiveFailedAttempts"));
 eq(null, at(actual,"trace","0","exception"));
 }
 @Test void job_000168_0() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R09_SubscriptionLifecycle\nnew\tVFJJQUw=\nhandleEvent\tVVBHUkFERQ==\n");
 eq("ACTIVE", at(actual,"trace","0","snapshot","currentState"));
 eq(null, at(actual,"trace","0","exception"));
 }
 @Test void job_000168_1() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R09_SubscriptionLifecycle\nnew\tVFJJQUw=\nhandleEvent\tQ1lDTEVfRU5E\n");
 eq("EXPIRED", at(actual,"trace","0","snapshot","currentState"));
 eq(null, at(actual,"trace","0","exception"));
 }
 @Test void job_000168_2() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R09_SubscriptionLifecycle\nnew\tVFJJQUw=\nhandleEvent\tVVBHUkFERQ==\nhandleEvent\tUEFZTUVOVF9GQUlMUw==\nhandleEvent\tUEFZTUVOVF9SRUNPVkVSUw==\nhandleEvent\tVVNFUl9DQU5DRUw=\n");
 eq("ACTIVE", at(actual,"trace","0","snapshot","currentState"));
 eq(null, at(actual,"trace","0","exception"));
 eq("PAST_DUE", at(actual,"trace","1","snapshot","currentState"));
 eq(null, at(actual,"trace","1","exception"));
 eq("ACTIVE", at(actual,"trace","2","snapshot","currentState"));
 eq(null, at(actual,"trace","2","exception"));
 eq("CANCELED", at(actual,"trace","3","snapshot","currentState"));
 eq(null, at(actual,"trace","3","exception"));
 }
 @Test void job_000168_3() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R09_SubscriptionLifecycle\nnew\tVFJJQUw=\nhandleEvent\tVVBHUkFERQ==\nhandleEvent\tUEFZTUVOVF9GQUlMUw==\nhandleEvent\tR1JBQ0VfRVhDRUVERUQ=\n");
 eq("ACTIVE", at(actual,"trace","0","snapshot","currentState"));
 eq(null, at(actual,"trace","0","exception"));
 eq("PAST_DUE", at(actual,"trace","1","snapshot","currentState"));
 eq(null, at(actual,"trace","1","exception"));
 eq("EXPIRED", at(actual,"trace","2","snapshot","currentState"));
 eq(null, at(actual,"trace","2","exception"));
 }
 @Test void job_000168_4() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R09_SubscriptionLifecycle\nnew\tVFJJQUw=\nhandleEvent\tVVBHUkFERQ==\nhandleEvent\tVVNFUl9DQU5DRUw=\nhandleEvent\tUkVBQ1RJVkFURQ==\n");
 eq("ACTIVE", at(actual,"trace","0","snapshot","currentState"));
 eq(null, at(actual,"trace","0","exception"));
 eq("CANCELED", at(actual,"trace","1","snapshot","currentState"));
 eq(null, at(actual,"trace","1","exception"));
 eq("ACTIVE", at(actual,"trace","2","snapshot","currentState"));
 eq(null, at(actual,"trace","2","exception"));
 }
 @Test void job_000168_5() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R09_SubscriptionLifecycle\nnew\tVFJJQUw=\nhandleEvent\tVVBHUkFERQ==\nhandleEvent\tVVNFUl9DQU5DRUw=\nhandleEvent\tQ1lDTEVfRU5E\n");
 eq("ACTIVE", at(actual,"trace","0","snapshot","currentState"));
 eq(null, at(actual,"trace","0","exception"));
 eq("CANCELED", at(actual,"trace","1","snapshot","currentState"));
 eq(null, at(actual,"trace","1","exception"));
 eq("EXPIRED", at(actual,"trace","2","snapshot","currentState"));
 eq(null, at(actual,"trace","2","exception"));
 }
 @Test void job_000168_6() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R09_SubscriptionLifecycle\nnew\tVFJJQUw=\nhandleEvent\tUEFZTUVOVF9GQUlMUw==\n");
 eq("TRIAL", at(actual,"trace","0","snapshot","currentState"));
 eq("IllegalStateException", at(actual,"trace","0","exception"));
 }
 @Test void job_000174_0() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R01_Pagination\nnew\nresolvePagination\t~\t~\n");
 eq(null, at(actual,"trace","0","exception"));
 }
 @Test void job_000174_1() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R01_Pagination\nnew\nresolvePagination\tMA==\tMjA=\n");
 eq(null, at(actual,"trace","0","exception"));
 }
 @Test void job_000174_2() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R01_Pagination\nnew\nresolvePagination\tNQ==\tMQ==\n");
 eq(null, at(actual,"trace","0","exception"));
 }
 @Test void job_000174_3() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R01_Pagination\nnew\nresolvePagination\tNQ==\tMTAw\n");
 eq(null, at(actual,"trace","0","exception"));
 }
 @Test void job_000174_4() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R01_Pagination\nnew\nresolvePagination\tLTE=\tMjA=\n");
 eq("IllegalArgumentException", at(actual,"trace","0","exception"));
 }
 @Test void job_000174_5() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R01_Pagination\nnew\nresolvePagination\tMA==\tMA==\n");
 eq("IllegalArgumentException", at(actual,"trace","0","exception"));
 }
 @Test void job_000174_6() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R01_Pagination\nnew\nresolvePagination\tMA==\tMTAx\n");
 eq("IllegalArgumentException", at(actual,"trace","0","exception"));
 }
 @Test void job_000175_0() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R05_DiscountShipping\nnew\ncalculatePricing\tR09MRA==\tNTAuMA==\t~\n");
 eq(20, at(actual,"trace","0","result","discountPercentage"));
 eq("FREE", at(actual,"trace","0","result","shippingType"));
 }
 @Test void job_000175_1() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R05_DiscountShipping\nnew\ncalculatePricing\tR09MRA==\tNDkuOTk=\t~\n");
 eq(15, at(actual,"trace","0","result","discountPercentage"));
 eq("STANDARD", at(actual,"trace","0","result","shippingType"));
 }
 @Test void job_000175_2() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R05_DiscountShipping\nnew\ncalculatePricing\tU0lMVkVS\tNzUuMA==\t~\n");
 eq(10, at(actual,"trace","0","result","discountPercentage"));
 eq("FREE", at(actual,"trace","0","result","shippingType"));
 }
 @Test void job_000175_3() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R05_DiscountShipping\nnew\ncalculatePricing\tU0lMVkVS\tMTAuMA==\tU0FWRTU=\n");
 eq(5, at(actual,"trace","0","result","discountPercentage"));
 eq("STANDARD", at(actual,"trace","0","result","shippingType"));
 }
 @Test void job_000175_4() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R05_DiscountShipping\nnew\ncalculatePricing\tQlJPTlpF\tMTAwLjA=\t~\n");
 eq(0, at(actual,"trace","0","result","discountPercentage"));
 eq("FREE", at(actual,"trace","0","result","shippingType"));
 }
 @Test void job_000175_5() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R05_DiscountShipping\nnew\ncalculatePricing\tQlJPTlpF\tNTAuMA==\t~\n");
 eq(0, at(actual,"trace","0","result","discountPercentage"));
 eq("STANDARD", at(actual,"trace","0","result","shippingType"));
 }
 @Test void job_000181_0() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R07_OrderLifecycle\nnew\tQ1JFQVRFRA==\nhandleEvent\tUEFZ\n");
 eq("PAID", at(actual,"trace","0","snapshot","currentState"));
 eq(null, at(actual,"trace","0","exception"));
 }
 @Test void job_000181_1() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R07_OrderLifecycle\nnew\tQ1JFQVRFRA==\nhandleEvent\tQ0FOQ0VM\n");
 eq("CANCELLED", at(actual,"trace","0","snapshot","currentState"));
 eq(null, at(actual,"trace","0","exception"));
 }
 @Test void job_000181_2() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R07_OrderLifecycle\nnew\tQ1JFQVRFRA==\nhandleEvent\tUEFZ\nhandleEvent\tRlVMRklMTA==\n");
 eq("PAID", at(actual,"trace","0","snapshot","currentState"));
 eq(null, at(actual,"trace","0","exception"));
 eq("FULFILLED", at(actual,"trace","1","snapshot","currentState"));
 eq(null, at(actual,"trace","1","exception"));
 }
 @Test void job_000181_3() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R07_OrderLifecycle\nnew\tQ1JFQVRFRA==\nhandleEvent\tUEFZ\nhandleEvent\tQ0FOQ0VM\n");
 eq("PAID", at(actual,"trace","0","snapshot","currentState"));
 eq(null, at(actual,"trace","0","exception"));
 eq("REFUNDED", at(actual,"trace","1","snapshot","currentState"));
 eq(null, at(actual,"trace","1","exception"));
 }
 @Test void job_000181_4() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R07_OrderLifecycle\nnew\tQ1JFQVRFRA==\nhandleEvent\tRlVMRklMTA==\n");
 eq("CREATED", at(actual,"trace","0","snapshot","currentState"));
 eq("IllegalStateException", at(actual,"trace","0","exception"));
 }
 @Test void job_000181_5() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R07_OrderLifecycle\nnew\tQ1JFQVRFRA==\nhandleEvent\tQ0FOQ0VM\nhandleEvent\tUEFZ\n");
 eq("CANCELLED", at(actual,"trace","0","snapshot","currentState"));
 eq(null, at(actual,"trace","0","exception"));
 eq("CANCELLED", at(actual,"trace","1","snapshot","currentState"));
 eq("IllegalStateException", at(actual,"trace","1","exception"));
 }
 @Test void job_000186_0() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R02_PetAgeValidation\nnew\nvalidateBirthDate\tMjAyMC0wMS0wMQ==\tMjAyNC0wMS0wMQ==\n");
 eq(null, at(actual,"trace","0","exception"));
 }
 @Test void job_000186_1() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R02_PetAgeValidation\nnew\nvalidateBirthDate\tMjAyNS0wMS0wMQ==\tMjAyNC0wMS0wMQ==\n");
 eq("IllegalArgumentException", at(actual,"trace","0","exception"));
 }
 @Test void job_000186_2() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R02_PetAgeValidation\nnew\nvalidateBirthDate\tMTk5MC0wMS0wMQ==\tMjAyNC0wMS0wMQ==\n");
 eq("IllegalArgumentException", at(actual,"trace","0","exception"));
 }
 @Test void job_000186_3() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R02_PetAgeValidation\nnew\nvalidateBirthDate\tMTk5NC0wMS0wMg==\tMjAyNC0wMS0wMQ==\n");
 eq(null, at(actual,"trace","0","exception"));
 }
 @Test void job_000190_0() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R03_PhoneValidation\nnew\nvalidatePhoneNumber\tMTIzNDU2Nzg5MA==\n");
 eq(null, at(actual,"trace","0","exception"));
 }
 @Test void job_000190_1() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R03_PhoneValidation\nnew\nvalidatePhoneNumber\tMTIzNDU2Nzg5MDE=\n");
 eq(null, at(actual,"trace","0","exception"));
 }
 @Test void job_000190_2() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R03_PhoneValidation\nnew\nvalidatePhoneNumber\tMTIzNDU2Nzg5\n");
 eq("IllegalArgumentException", at(actual,"trace","0","exception"));
 }
 @Test void job_000190_3() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R03_PhoneValidation\nnew\nvalidatePhoneNumber\tMTIzNDU2Nzg5MDEy\n");
 eq("IllegalArgumentException", at(actual,"trace","0","exception"));
 }
 @Test void job_000190_4() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R03_PhoneValidation\nnew\nvalidatePhoneNumber\tMTIzNDU2Nzg5YQ==\n");
 eq("IllegalArgumentException", at(actual,"trace","0","exception"));
 }
 @Test void job_000190_5() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R03_PhoneValidation\nnew\nvalidatePhoneNumber\t\n");
 eq("IllegalArgumentException", at(actual,"trace","0","exception"));
 }
 @Test void job_000190_6() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R03_PhoneValidation\nnew\nvalidatePhoneNumber\t~\n");
 eq("IllegalArgumentException", at(actual,"trace","0","exception"));
 }
 @Test void job_000191_0() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R12_FlightReservation\nnew\tMTA=\nbook\tMg==\tRUNPTk9NWQ==\tZmFsc2U=\tMTA=\n");
 eq(null, at(actual,"trace","0","exception"));
 eq("CONFIRMED", at(actual,"trace","0","snapshot","status"));
 eq(8, at(actual,"trace","0","snapshot","availableSeats"));
 eq("SUCCESS", at(actual,"trace","0","result","outcome"));
 eq(400.0, at(actual,"trace","0","result","chargedPrice"));
 }
 @Test void job_000191_1() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R12_FlightReservation\nnew\tMg==\nbook\tNQ==\tQlVTSU5FU1M=\tZmFsc2U=\tMjA=\n");
 eq(null, at(actual,"trace","0","exception"));
 eq("HOLD", at(actual,"trace","0","snapshot","status"));
 eq(2, at(actual,"trace","0","snapshot","availableSeats"));
 eq("FLIGHT_FULL", at(actual,"trace","0","result","outcome"));
 eq(0.0, at(actual,"trace","0","result","chargedPrice"));
 }
 @Test void job_000191_3() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R12_FlightReservation\nnew\tNQ==\nbook\tMQ==\tRUNPTk9NWQ==\tZmFsc2U=\tMTA=\ncancel\tNw==\tMQ==\n");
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
 @Test void job_000191_4() throws Exception {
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
 @Test void job_000199_0() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R03_PhoneValidation\nnew\nvalidatePhoneNumber\tMTIzNDU2Nzg5MA==\n");
 eq(null, at(actual,"trace","0","exception"));
 }
 @Test void job_000199_1() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R03_PhoneValidation\nnew\nvalidatePhoneNumber\tMTIzNDU2Nzg5MDE=\n");
 eq(null, at(actual,"trace","0","exception"));
 }
 @Test void job_000199_2() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R03_PhoneValidation\nnew\nvalidatePhoneNumber\tMTIzNDU2Nzg5\n");
 eq("IllegalArgumentException", at(actual,"trace","0","exception"));
 }
 @Test void job_000199_3() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R03_PhoneValidation\nnew\nvalidatePhoneNumber\tMTIzNDU2Nzg5MDEy\n");
 eq("IllegalArgumentException", at(actual,"trace","0","exception"));
 }
 @Test void job_000199_4() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R03_PhoneValidation\nnew\nvalidatePhoneNumber\tYWJjZGVmZ2hpag==\n");
 eq("IllegalArgumentException", at(actual,"trace","0","exception"));
 }
 @Test void job_000199_5() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R03_PhoneValidation\nnew\nvalidatePhoneNumber\t\n");
 eq("IllegalArgumentException", at(actual,"trace","0","exception"));
 }
 @Test void job_000199_6() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R03_PhoneValidation\nnew\nvalidatePhoneNumber\t~\n");
 eq("IllegalArgumentException", at(actual,"trace","0","exception"));
 }
 @Test void job_000201_0() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R07_OrderLifecycle\nnew\tQ1JFQVRFRA==\nhandleEvent\tUEFZ\n");
 eq("PAID", at(actual,"trace","0","snapshot","currentState"));
 eq(null, at(actual,"trace","0","exception"));
 }
 @Test void job_000201_1() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R07_OrderLifecycle\nnew\tQ1JFQVRFRA==\nhandleEvent\tQ0FOQ0VM\n");
 eq("CANCELLED", at(actual,"trace","0","snapshot","currentState"));
 eq(null, at(actual,"trace","0","exception"));
 }
 @Test void job_000201_2() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R07_OrderLifecycle\nnew\tQ1JFQVRFRA==\nhandleEvent\tUEFZ\nhandleEvent\tRlVMRklMTA==\n");
 eq("PAID", at(actual,"trace","0","snapshot","currentState"));
 eq(null, at(actual,"trace","0","exception"));
 eq("FULFILLED", at(actual,"trace","1","snapshot","currentState"));
 eq(null, at(actual,"trace","1","exception"));
 }
 @Test void job_000201_3() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R07_OrderLifecycle\nnew\tQ1JFQVRFRA==\nhandleEvent\tUEFZ\nhandleEvent\tQ0FOQ0VM\n");
 eq("PAID", at(actual,"trace","0","snapshot","currentState"));
 eq(null, at(actual,"trace","0","exception"));
 eq("REFUNDED", at(actual,"trace","1","snapshot","currentState"));
 eq(null, at(actual,"trace","1","exception"));
 }
 @Test void job_000201_4() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R07_OrderLifecycle\nnew\tQ1JFQVRFRA==\nhandleEvent\tRlVMRklMTA==\n");
 eq("CREATED", at(actual,"trace","0","snapshot","currentState"));
 eq("IllegalStateException", at(actual,"trace","0","exception"));
 }
 @Test void job_000201_5() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R07_OrderLifecycle\nnew\tQ1JFQVRFRA==\nhandleEvent\tQ0FOQ0VM\nhandleEvent\tUEFZ\n");
 eq("CANCELLED", at(actual,"trace","0","snapshot","currentState"));
 eq(null, at(actual,"trace","0","exception"));
 eq("CANCELLED", at(actual,"trace","1","snapshot","currentState"));
 eq("IllegalStateException", at(actual,"trace","1","exception"));
 }
 @Test void job_000218_0() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R03_PhoneValidation\nnew\nvalidatePhoneNumber\tMTIzNDU2Nzg5MA==\n");
 eq(null, at(actual,"trace","0","exception"));
 }
 @Test void job_000218_1() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R03_PhoneValidation\nnew\nvalidatePhoneNumber\tMTIzNDU2Nzg5MDE=\n");
 eq(null, at(actual,"trace","0","exception"));
 }
 @Test void job_000218_2() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R03_PhoneValidation\nnew\nvalidatePhoneNumber\tMTIzNDU2Nzg5\n");
 eq("IllegalArgumentException", at(actual,"trace","0","exception"));
 }
 @Test void job_000218_3() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R03_PhoneValidation\nnew\nvalidatePhoneNumber\tMTIzNDU2Nzg5MDEy\n");
 eq("IllegalArgumentException", at(actual,"trace","0","exception"));
 }
 @Test void job_000218_4() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R03_PhoneValidation\nnew\nvalidatePhoneNumber\tMTIzNDVhYmNkZQ==\n");
 eq("IllegalArgumentException", at(actual,"trace","0","exception"));
 }
 @Test void job_000218_5() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R03_PhoneValidation\nnew\nvalidatePhoneNumber\t\n");
 eq("IllegalArgumentException", at(actual,"trace","0","exception"));
 }
 @Test void job_000218_6() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R03_PhoneValidation\nnew\nvalidatePhoneNumber\t~\n");
 eq("IllegalArgumentException", at(actual,"trace","0","exception"));
 }
 @Test void job_000219_0() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R09_SubscriptionLifecycle\nnew\tVFJJQUw=\nhandleEvent\tVVBHUkFERQ==\n");
 eq("ACTIVE", at(actual,"trace","0","snapshot","currentState"));
 eq(null, at(actual,"trace","0","exception"));
 }
 @Test void job_000219_1() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R09_SubscriptionLifecycle\nnew\tVFJJQUw=\nhandleEvent\tQ1lDTEVfRU5E\n");
 eq("EXPIRED", at(actual,"trace","0","snapshot","currentState"));
 eq(null, at(actual,"trace","0","exception"));
 }
 @Test void job_000219_2() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R09_SubscriptionLifecycle\nnew\tVFJJQUw=\nhandleEvent\tVVBHUkFERQ==\nhandleEvent\tUEFZTUVOVF9GQUlMUw==\nhandleEvent\tUEFZTUVOVF9SRUNPVkVSUw==\n");
 eq("ACTIVE", at(actual,"trace","0","snapshot","currentState"));
 eq(null, at(actual,"trace","0","exception"));
 eq("PAST_DUE", at(actual,"trace","1","snapshot","currentState"));
 eq(null, at(actual,"trace","1","exception"));
 eq("ACTIVE", at(actual,"trace","2","snapshot","currentState"));
 eq(null, at(actual,"trace","2","exception"));
 }
 @Test void job_000219_3() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R09_SubscriptionLifecycle\nnew\tVFJJQUw=\nhandleEvent\tVVBHUkFERQ==\nhandleEvent\tVVNFUl9DQU5DRUw=\nhandleEvent\tUkVBQ1RJVkFURQ==\n");
 eq("ACTIVE", at(actual,"trace","0","snapshot","currentState"));
 eq(null, at(actual,"trace","0","exception"));
 eq("CANCELED", at(actual,"trace","1","snapshot","currentState"));
 eq(null, at(actual,"trace","1","exception"));
 eq("ACTIVE", at(actual,"trace","2","snapshot","currentState"));
 eq(null, at(actual,"trace","2","exception"));
 }
 @Test void job_000219_4() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R09_SubscriptionLifecycle\nnew\tVFJJQUw=\nhandleEvent\tVVBHUkFERQ==\nhandleEvent\tUEFZTUVOVF9GQUlMUw==\nhandleEvent\tR1JBQ0VfRVhDRUVERUQ=\n");
 eq("ACTIVE", at(actual,"trace","0","snapshot","currentState"));
 eq(null, at(actual,"trace","0","exception"));
 eq("PAST_DUE", at(actual,"trace","1","snapshot","currentState"));
 eq(null, at(actual,"trace","1","exception"));
 eq("EXPIRED", at(actual,"trace","2","snapshot","currentState"));
 eq(null, at(actual,"trace","2","exception"));
 }
 @Test void job_000219_5() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R09_SubscriptionLifecycle\nnew\tVFJJQUw=\nhandleEvent\tVVBHUkFERQ==\nhandleEvent\tVVNFUl9DQU5DRUw=\nhandleEvent\tQ1lDTEVfRU5E\n");
 eq("ACTIVE", at(actual,"trace","0","snapshot","currentState"));
 eq(null, at(actual,"trace","0","exception"));
 eq("CANCELED", at(actual,"trace","1","snapshot","currentState"));
 eq(null, at(actual,"trace","1","exception"));
 eq("EXPIRED", at(actual,"trace","2","snapshot","currentState"));
 eq(null, at(actual,"trace","2","exception"));
 }
 @Test void job_000219_6() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R09_SubscriptionLifecycle\nnew\tVFJJQUw=\nhandleEvent\tUEFZTUVOVF9GQUlMUw==\n");
 eq("TRIAL", at(actual,"trace","0","snapshot","currentState"));
 eq("IllegalStateException", at(actual,"trace","0","exception"));
 }
 @Test void job_000223_0() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R04_CreditApproval\nnew\nevaluate\tNzIw\tMC4zNQ==\tMA==\n");
 eq("APPROVED_TIER_1", at(actual,"trace","0","result","decision"));
 eq(4.5, at(actual,"trace","0","result","interestRate"));
 }
 @Test void job_000223_1() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R04_CreditApproval\nnew\nevaluate\tNjUw\tMC4zNQ==\tMg==\n");
 eq("APPROVED_TIER_2", at(actual,"trace","0","result","decision"));
 eq(6.5, at(actual,"trace","0","result","interestRate"));
 }
 @Test void job_000223_2() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R04_CreditApproval\nnew\nevaluate\tNjUw\tMC40NQ==\tMw==\n");
 eq("MANUAL_REVIEW", at(actual,"trace","0","result","decision"));
 eq(0, at(actual,"trace","0","result","interestRate"));
 }
 @Test void job_000223_3() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R04_CreditApproval\nnew\nevaluate\tNjQ5\tMC4x\tNQ==\n");
 eq("REJECTED", at(actual,"trace","0","result","decision"));
 eq(0, at(actual,"trace","0","result","interestRate"));
 }
 @Test void job_000223_4() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R04_CreditApproval\nnew\nevaluate\tNzUw\tMC40Ng==\tNQ==\n");
 eq("REJECTED", at(actual,"trace","0","result","decision"));
 eq(0, at(actual,"trace","0","result","interestRate"));
 }
 @Test void job_000224_0() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R01_Pagination\nnew\nresolvePagination\t~\t~\n");
 eq(null, at(actual,"trace","0","exception"));
 }
 @Test void job_000224_1() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R01_Pagination\nnew\nresolvePagination\tMA==\tMjA=\n");
 eq(null, at(actual,"trace","0","exception"));
 }
 @Test void job_000224_2() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R01_Pagination\nnew\nresolvePagination\tMA==\tMQ==\n");
 eq(null, at(actual,"trace","0","exception"));
 }
 @Test void job_000224_3() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R01_Pagination\nnew\nresolvePagination\tMA==\tMTAw\n");
 eq(null, at(actual,"trace","0","exception"));
 }
 @Test void job_000224_4() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R01_Pagination\nnew\nresolvePagination\tLTE=\tMjA=\n");
 eq("IllegalArgumentException", at(actual,"trace","0","exception"));
 }
 @Test void job_000224_5() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R01_Pagination\nnew\nresolvePagination\tMA==\tMA==\n");
 eq("IllegalArgumentException", at(actual,"trace","0","exception"));
 }
 @Test void job_000224_6() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R01_Pagination\nnew\nresolvePagination\tMA==\tMTAx\n");
 eq("IllegalArgumentException", at(actual,"trace","0","exception"));
 }
 @Test void job_000236_0() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R10_ATMWithdrawal\nnew\tMTAw\tMTAw\nenterPin\tMTIzNA==\tMTIzNA==\nrequestWithdrawal\tMjA=\n");
 eq(null, at(actual,"trace","0","exception"));
 eq("PIN_VERIFIED", at(actual,"trace","0","snapshot","cardState"));
 eq(0, at(actual,"trace","0","snapshot","pinAttempts"));
 eq(100, at(actual,"trace","0","snapshot","balance"));
 eq(100, at(actual,"trace","0","snapshot","dailyLimitRemaining"));
 eq(null, at(actual,"trace","0","result","status"));
 eq(0, at(actual,"trace","0","result","dispensedAmount") == null ? 0 : at(actual,"trace","0","result","dispensedAmount"));
 eq(null, at(actual,"trace","1","exception"));
 eq("PIN_VERIFIED", at(actual,"trace","1","snapshot","cardState"));
 eq(0, at(actual,"trace","1","snapshot","pinAttempts"));
 eq(80, at(actual,"trace","1","snapshot","balance"));
 eq(80, at(actual,"trace","1","snapshot","dailyLimitRemaining"));
 eq("SUCCESS", at(actual,"trace","1","result","status"));
 eq(20, at(actual,"trace","1","result","dispensedAmount") == null ? 0 : at(actual,"trace","1","result","dispensedAmount"));
 }
 @Test void job_000236_1() throws Exception {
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
 @Test void job_000236_2() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R10_ATMWithdrawal\nnew\tMjA=\tMTAw\nenterPin\tMTIzNA==\tMTIzNA==\nrequestWithdrawal\tNTA=\n");
 eq(null, at(actual,"trace","0","exception"));
 eq("PIN_VERIFIED", at(actual,"trace","0","snapshot","cardState"));
 eq(0, at(actual,"trace","0","snapshot","pinAttempts"));
 eq(20, at(actual,"trace","0","snapshot","balance"));
 eq(100, at(actual,"trace","0","snapshot","dailyLimitRemaining"));
 eq(null, at(actual,"trace","0","result","status"));
 eq(0, at(actual,"trace","0","result","dispensedAmount") == null ? 0 : at(actual,"trace","0","result","dispensedAmount"));
 eq(null, at(actual,"trace","1","exception"));
 eq("PIN_VERIFIED", at(actual,"trace","1","snapshot","cardState"));
 eq(0, at(actual,"trace","1","snapshot","pinAttempts"));
 eq(20, at(actual,"trace","1","snapshot","balance"));
 eq(100, at(actual,"trace","1","snapshot","dailyLimitRemaining"));
 eq("INSUFFICIENT_FUNDS", at(actual,"trace","1","result","status"));
 eq(0, at(actual,"trace","1","result","dispensedAmount") == null ? 0 : at(actual,"trace","1","result","dispensedAmount"));
 }
}
