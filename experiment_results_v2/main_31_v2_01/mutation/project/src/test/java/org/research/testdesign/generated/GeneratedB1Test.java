package org.research.testdesign.generated;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import org.research.testdesign.bridge.StructuredTestBridge;
import java.util.*;
public class GeneratedB1Test {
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
 @Test void job_000002_0() throws Exception {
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
 @Test void job_000002_1() throws Exception {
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
 @Test void job_000002_2() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R08_AccountLockout\nnew\nhandleEvent\tUkVRVUlSRV9SRVNFVA==\nhandleEvent\tUkVTRVRfU1VDQ0VTUw==\n");
 eq("PASSWORD_RESET_REQUIRED", at(actual,"trace","0","snapshot","currentState"));
 eq(0, at(actual,"trace","0","snapshot","consecutiveFailedAttempts"));
 eq(null, at(actual,"trace","0","exception"));
 eq("ACTIVE", at(actual,"trace","1","snapshot","currentState"));
 eq(0, at(actual,"trace","1","snapshot","consecutiveFailedAttempts"));
 eq(null, at(actual,"trace","1","exception"));
 }
 @Test void job_000002_3() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R08_AccountLockout\nnew\nhandleEvent\tQURNSU5fU1VTUEVORA==\n");
 eq("SUSPENDED", at(actual,"trace","0","snapshot","currentState"));
 eq(0, at(actual,"trace","0","snapshot","consecutiveFailedAttempts"));
 eq(null, at(actual,"trace","0","exception"));
 }
 @Test void job_000015_0() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R02_PetAgeValidation\nnew\nvalidateBirthDate\tMjAyNC0wMS0wMQ==\tMjAyNC0wMS0wMQ==\n");
 eq(null, at(actual,"trace","0","exception"));
 }
 @Test void job_000015_1() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R02_PetAgeValidation\nnew\nvalidateBirthDate\tMTk5NC0wMS0wMQ==\tMjAyNC0wMS0wMQ==\n");
 eq(null, at(actual,"trace","0","exception"));
 }
 @Test void job_000015_2() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R02_PetAgeValidation\nnew\nvalidateBirthDate\tMjAyNC0wMS0wMg==\tMjAyNC0wMS0wMQ==\n");
 eq("IllegalArgumentException", at(actual,"trace","0","exception"));
 }
 @Test void job_000015_4() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R02_PetAgeValidation\nnew\nvalidateBirthDate\t~\tMjAyNC0wMS0wMQ==\n");
 eq("IllegalArgumentException", at(actual,"trace","0","exception"));
 }
 @Test void job_000017_0() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R11_EcommerceCheckout\nnew\tMTA=\npreparePayment\tMQ==\tMTAuMA==\tZmFsc2U=\t~\n");
 eq(null, at(actual,"trace","0","exception"));
 eq("AWAITING_PAYMENT", at(actual,"trace","0","snapshot","state"));
 eq(10, at(actual,"trace","0","snapshot","stock"));
 eq("SUCCESS", at(actual,"trace","0","result","status"));
 eq(10.0, at(actual,"trace","0","result","finalPrice"));
 }
 @Test void job_000017_1() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R11_EcommerceCheckout\nnew\tNjA=\npreparePayment\tNTA=\tMTAuMA==\tZmFsc2U=\t~\n");
 eq(null, at(actual,"trace","0","exception"));
 eq("AWAITING_PAYMENT", at(actual,"trace","0","snapshot","state"));
 eq(60, at(actual,"trace","0","snapshot","stock"));
 eq("SUCCESS", at(actual,"trace","0","result","status"));
 eq(475.0, at(actual,"trace","0","result","finalPrice"));
 }
 @Test void job_000017_2() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R11_EcommerceCheckout\nnew\tNQ==\npreparePayment\tMTA=\tMTAuMA==\tZmFsc2U=\t~\n");
 eq(null, at(actual,"trace","0","exception"));
 eq("CART", at(actual,"trace","0","snapshot","state"));
 eq(5, at(actual,"trace","0","snapshot","stock"));
 eq("OUT_OF_STOCK", at(actual,"trace","0","result","status"));
 eq(0.0, at(actual,"trace","0","result","finalPrice"));
 }
 @Test void job_000017_3() throws Exception {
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
 @Test void job_000028_0() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R07_OrderLifecycle\nnew\tQ1JFQVRFRA==\nhandleEvent\tUEFZ\nhandleEvent\tRlVMRklMTA==\n");
 eq("PAID", at(actual,"trace","0","snapshot","currentState"));
 eq(null, at(actual,"trace","0","exception"));
 eq("FULFILLED", at(actual,"trace","1","snapshot","currentState"));
 eq(null, at(actual,"trace","1","exception"));
 }
 @Test void job_000028_1() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R07_OrderLifecycle\nnew\tQ1JFQVRFRA==\nhandleEvent\tQ0FOQ0VM\n");
 eq("CANCELLED", at(actual,"trace","0","snapshot","currentState"));
 eq(null, at(actual,"trace","0","exception"));
 }
 @Test void job_000028_2() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R07_OrderLifecycle\nnew\tQ1JFQVRFRA==\nhandleEvent\tUEFZ\nhandleEvent\tQ0FOQ0VM\n");
 eq("PAID", at(actual,"trace","0","snapshot","currentState"));
 eq(null, at(actual,"trace","0","exception"));
 eq("REFUNDED", at(actual,"trace","1","snapshot","currentState"));
 eq(null, at(actual,"trace","1","exception"));
 }
 @Test void job_000028_3() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R07_OrderLifecycle\nnew\tQ1JFQVRFRA==\nhandleEvent\tRlVMRklMTA==\n");
 eq("CREATED", at(actual,"trace","0","snapshot","currentState"));
 eq("IllegalStateException", at(actual,"trace","0","exception"));
 }
 @Test void job_000028_4() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R07_OrderLifecycle\nnew\tQ1JFQVRFRA==\nhandleEvent\tQ0FOQ0VM\nhandleEvent\tUEFZ\n");
 eq("CANCELLED", at(actual,"trace","0","snapshot","currentState"));
 eq(null, at(actual,"trace","0","exception"));
 eq("CANCELLED", at(actual,"trace","1","snapshot","currentState"));
 eq("IllegalStateException", at(actual,"trace","1","exception"));
 }
 @Test void job_000029_2() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R12_FlightReservation\nnew\tNQ==\nbook\tMQ==\tQlVTSU5FU1M=\tZmFsc2U=\tMA==\ncheckIn\n");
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
 @Test void job_000029_3() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R12_FlightReservation\nnew\tMTA=\nbook\tMg==\tRklSU1Q=\tZmFsc2U=\tMA==\ncancel\tNw==\tMg==\n");
 eq(null, at(actual,"trace","0","exception"));
 eq("CONFIRMED", at(actual,"trace","0","snapshot","status"));
 eq(8, at(actual,"trace","0","snapshot","availableSeats"));
 eq("SUCCESS", at(actual,"trace","0","result","outcome"));
 eq(2400.0, at(actual,"trace","0","result","chargedPrice"));
 eq(null, at(actual,"trace","1","exception"));
 eq("CANCELLED", at(actual,"trace","1","snapshot","status"));
 eq(10, at(actual,"trace","1","snapshot","availableSeats"));
 eq("CANCELLED_WITH_REFUND", at(actual,"trace","1","result","outcome"));
 eq(0.0, at(actual,"trace","1","result","chargedPrice"));
 }
 @Test void job_000029_4() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R12_FlightReservation\nnew\tNQ==\nbook\tMQ==\tRUNPTk9NWQ==\tZmFsc2U=\tMA==\ncancel\tNg==\tMQ==\n");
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
 @Test void job_000034_0() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R09_SubscriptionLifecycle\nnew\tVFJJQUw=\nhandleEvent\tVVBHUkFERQ==\n");
 eq("ACTIVE", at(actual,"trace","0","snapshot","currentState"));
 eq(null, at(actual,"trace","0","exception"));
 }
 @Test void job_000034_1() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R09_SubscriptionLifecycle\nnew\tVFJJQUw=\nhandleEvent\tQ1lDTEVfRU5E\n");
 eq("EXPIRED", at(actual,"trace","0","snapshot","currentState"));
 eq(null, at(actual,"trace","0","exception"));
 }
 @Test void job_000034_2() throws Exception {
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
 @Test void job_000034_3() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R09_SubscriptionLifecycle\nnew\tVFJJQUw=\nhandleEvent\tVVBHUkFERQ==\nhandleEvent\tUEFZTUVOVF9GQUlMUw==\nhandleEvent\tR1JBQ0VfRVhDRUVERUQ=\n");
 eq("ACTIVE", at(actual,"trace","0","snapshot","currentState"));
 eq(null, at(actual,"trace","0","exception"));
 eq("PAST_DUE", at(actual,"trace","1","snapshot","currentState"));
 eq(null, at(actual,"trace","1","exception"));
 eq("EXPIRED", at(actual,"trace","2","snapshot","currentState"));
 eq(null, at(actual,"trace","2","exception"));
 }
 @Test void job_000034_4() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R09_SubscriptionLifecycle\nnew\tVFJJQUw=\nhandleEvent\tVVBHUkFERQ==\nhandleEvent\tVVNFUl9DQU5DRUw=\nhandleEvent\tUkVBQ1RJVkFURQ==\n");
 eq("ACTIVE", at(actual,"trace","0","snapshot","currentState"));
 eq(null, at(actual,"trace","0","exception"));
 eq("CANCELED", at(actual,"trace","1","snapshot","currentState"));
 eq(null, at(actual,"trace","1","exception"));
 eq("ACTIVE", at(actual,"trace","2","snapshot","currentState"));
 eq(null, at(actual,"trace","2","exception"));
 }
 @Test void job_000034_5() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R09_SubscriptionLifecycle\nnew\tVFJJQUw=\nhandleEvent\tUEFZTUVOVF9GQUlMUw==\n");
 eq("TRIAL", at(actual,"trace","0","snapshot","currentState"));
 eq("IllegalStateException", at(actual,"trace","0","exception"));
 }
 @Test void job_000036_0() throws Exception {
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
 @Test void job_000036_1() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R10_ATMWithdrawal\nnew\tMTA=\tMTAwMA==\nenterPin\tMTIzNA==\tMTIzNA==\nrequestWithdrawal\tNTAw\n");
 eq(null, at(actual,"trace","0","exception"));
 eq("PIN_VERIFIED", at(actual,"trace","0","snapshot","cardState"));
 eq(0, at(actual,"trace","0","snapshot","pinAttempts"));
 eq(10, at(actual,"trace","0","snapshot","balance"));
 eq(1000, at(actual,"trace","0","snapshot","dailyLimitRemaining"));
 eq(null, at(actual,"trace","0","result","status"));
 eq(0, at(actual,"trace","0","result","dispensedAmount") == null ? 0 : at(actual,"trace","0","result","dispensedAmount"));
 eq(null, at(actual,"trace","1","exception"));
 eq("PIN_VERIFIED", at(actual,"trace","1","snapshot","cardState"));
 eq(0, at(actual,"trace","1","snapshot","pinAttempts"));
 eq(10, at(actual,"trace","1","snapshot","balance"));
 eq(1000, at(actual,"trace","1","snapshot","dailyLimitRemaining"));
 eq("INSUFFICIENT_FUNDS", at(actual,"trace","1","result","status"));
 eq(0, at(actual,"trace","1","result","dispensedAmount") == null ? 0 : at(actual,"trace","1","result","dispensedAmount"));
 }
 @Test void job_000036_2() throws Exception {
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
 @Test void job_000041_0() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R03_PhoneValidation\nnew\nvalidatePhoneNumber\tMTIzNDU2Nzg5\n");
 eq("IllegalArgumentException", at(actual,"trace","0","exception"));
 }
 @Test void job_000041_1() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R03_PhoneValidation\nnew\nvalidatePhoneNumber\tMTIzNDU2Nzg5MA==\n");
 eq(null, at(actual,"trace","0","exception"));
 }
 @Test void job_000041_2() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R03_PhoneValidation\nnew\nvalidatePhoneNumber\tMTIzNDU2Nzg5MDE=\n");
 eq(null, at(actual,"trace","0","exception"));
 }
 @Test void job_000041_3() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R03_PhoneValidation\nnew\nvalidatePhoneNumber\tMTIzNDU2Nzg5MDEy\n");
 eq("IllegalArgumentException", at(actual,"trace","0","exception"));
 }
 @Test void job_000041_4() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R03_PhoneValidation\nnew\nvalidatePhoneNumber\tMTIzNDU2Nzg5YQ==\n");
 eq("IllegalArgumentException", at(actual,"trace","0","exception"));
 }
 @Test void job_000041_5() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R03_PhoneValidation\nnew\nvalidatePhoneNumber\t\n");
 eq("IllegalArgumentException", at(actual,"trace","0","exception"));
 }
 @Test void job_000041_6() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R03_PhoneValidation\nnew\nvalidatePhoneNumber\t~\n");
 eq("IllegalArgumentException", at(actual,"trace","0","exception"));
 }
 @Test void job_000053_0() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R03_PhoneValidation\nnew\nvalidatePhoneNumber\t~\n");
 eq("IllegalArgumentException", at(actual,"trace","0","exception"));
 }
 @Test void job_000053_1() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R03_PhoneValidation\nnew\nvalidatePhoneNumber\t\n");
 eq("IllegalArgumentException", at(actual,"trace","0","exception"));
 }
 @Test void job_000053_2() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R03_PhoneValidation\nnew\nvalidatePhoneNumber\tMTIzNDU2Nzg5\n");
 eq("IllegalArgumentException", at(actual,"trace","0","exception"));
 }
 @Test void job_000053_3() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R03_PhoneValidation\nnew\nvalidatePhoneNumber\tMTIzNDU2Nzg5MA==\n");
 eq(null, at(actual,"trace","0","exception"));
 }
 @Test void job_000053_4() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R03_PhoneValidation\nnew\nvalidatePhoneNumber\tMTIzNDU2Nzg5MDE=\n");
 eq(null, at(actual,"trace","0","exception"));
 }
 @Test void job_000053_5() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R03_PhoneValidation\nnew\nvalidatePhoneNumber\tMTIzNDU2Nzg5MDEy\n");
 eq("IllegalArgumentException", at(actual,"trace","0","exception"));
 }
 @Test void job_000053_6() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R03_PhoneValidation\nnew\nvalidatePhoneNumber\tMTIzNDVhNzg5MA==\n");
 eq("IllegalArgumentException", at(actual,"trace","0","exception"));
 }
 @Test void job_000059_0() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R05_DiscountShipping\nnew\ncalculatePricing\tR09MRA==\tNTA=\t~\n");
 eq(20, at(actual,"trace","0","result","discountPercentage"));
 eq("FREE", at(actual,"trace","0","result","shippingType"));
 }
 @Test void job_000059_1() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R05_DiscountShipping\nnew\ncalculatePricing\tR09MRA==\tNDkuOTk=\t~\n");
 eq(15, at(actual,"trace","0","result","discountPercentage"));
 eq("STANDARD", at(actual,"trace","0","result","shippingType"));
 }
 @Test void job_000059_2() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R05_DiscountShipping\nnew\ncalculatePricing\tU0lMVkVS\tNzU=\t~\n");
 eq(10, at(actual,"trace","0","result","discountPercentage"));
 eq("FREE", at(actual,"trace","0","result","shippingType"));
 }
 @Test void job_000059_3() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R05_DiscountShipping\nnew\ncalculatePricing\tU0lMVkVS\tNTA=\tU0FWRTU=\n");
 eq(5, at(actual,"trace","0","result","discountPercentage"));
 eq("STANDARD", at(actual,"trace","0","result","shippingType"));
 }
 @Test void job_000059_4() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R05_DiscountShipping\nnew\ncalculatePricing\tQlJPTlpF\tMTAw\t~\n");
 eq(0, at(actual,"trace","0","result","discountPercentage"));
 eq("FREE", at(actual,"trace","0","result","shippingType"));
 }
 @Test void job_000059_5() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R05_DiscountShipping\nnew\ncalculatePricing\tQlJPTlpF\tMjA=\t~\n");
 eq(0, at(actual,"trace","0","result","discountPercentage"));
 eq("STANDARD", at(actual,"trace","0","result","shippingType"));
 }
 @Test void job_000061_0() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R02_PetAgeValidation\nnew\nvalidateBirthDate\tMjAyMy0wMS0wMQ==\tMjAyNC0wMS0wMQ==\n");
 eq(null, at(actual,"trace","0","exception"));
 }
 @Test void job_000061_1() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R02_PetAgeValidation\nnew\nvalidateBirthDate\tMjAyNS0wMS0wMQ==\tMjAyNC0wMS0wMQ==\n");
 eq("IllegalArgumentException", at(actual,"trace","0","exception"));
 }
 @Test void job_000061_2() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R02_PetAgeValidation\nnew\nvalidateBirthDate\tMTk5NC0wMS0wMQ==\tMjAyNC0wMS0wMQ==\n");
 eq(null, at(actual,"trace","0","exception"));
 }
 @Test void job_000061_4() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R02_PetAgeValidation\nnew\nvalidateBirthDate\t~\tMjAyNC0wMS0wMQ==\n");
 eq("IllegalArgumentException", at(actual,"trace","0","exception"));
 }
 @Test void job_000064_0() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R04_CreditApproval\nnew\nevaluate\tNzUw\tMC4z\tMQ==\n");
 eq("APPROVED_TIER_1", at(actual,"trace","0","result","decision"));
 eq(4.5, at(actual,"trace","0","result","interestRate"));
 }
 @Test void job_000064_1() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R04_CreditApproval\nnew\nevaluate\tNzAw\tMC4z\tNQ==\n");
 eq("APPROVED_TIER_2", at(actual,"trace","0","result","decision"));
 eq(6.5, at(actual,"trace","0","result","interestRate"));
 }
 @Test void job_000064_2() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R04_CreditApproval\nnew\nevaluate\tNjgw\tMC40\tNA==\n");
 eq("MANUAL_REVIEW", at(actual,"trace","0","result","decision"));
 eq(0, at(actual,"trace","0","result","interestRate"));
 }
 @Test void job_000064_3() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R04_CreditApproval\nnew\nevaluate\tNjAw\tMC4y\tMTA=\n");
 eq("REJECTED", at(actual,"trace","0","result","decision"));
 eq(0, at(actual,"trace","0","result","interestRate"));
 }
 @Test void job_000064_4() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R04_CreditApproval\nnew\nevaluate\tNzUw\tMC41\tNQ==\n");
 eq("REJECTED", at(actual,"trace","0","result","decision"));
 eq(0, at(actual,"trace","0","result","interestRate"));
 }
 @Test void job_000068_0() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R09_SubscriptionLifecycle\nnew\tVFJJQUw=\nhandleEvent\tVVBHUkFERQ==\n");
 eq("ACTIVE", at(actual,"trace","0","snapshot","currentState"));
 eq(null, at(actual,"trace","0","exception"));
 }
 @Test void job_000068_1() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R09_SubscriptionLifecycle\nnew\tVFJJQUw=\nhandleEvent\tQ1lDTEVfRU5E\n");
 eq("EXPIRED", at(actual,"trace","0","snapshot","currentState"));
 eq(null, at(actual,"trace","0","exception"));
 }
 @Test void job_000068_2() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R09_SubscriptionLifecycle\nnew\tVFJJQUw=\nhandleEvent\tVVBHUkFERQ==\nhandleEvent\tUEFZTUVOVF9GQUlMUw==\nhandleEvent\tUEFZTUVOVF9SRUNPVkVSUw==\n");
 eq("ACTIVE", at(actual,"trace","0","snapshot","currentState"));
 eq(null, at(actual,"trace","0","exception"));
 eq("PAST_DUE", at(actual,"trace","1","snapshot","currentState"));
 eq(null, at(actual,"trace","1","exception"));
 eq("ACTIVE", at(actual,"trace","2","snapshot","currentState"));
 eq(null, at(actual,"trace","2","exception"));
 }
 @Test void job_000068_3() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R09_SubscriptionLifecycle\nnew\tVFJJQUw=\nhandleEvent\tVVBHUkFERQ==\nhandleEvent\tVVNFUl9DQU5DRUw=\nhandleEvent\tUkVBQ1RJVkFURQ==\n");
 eq("ACTIVE", at(actual,"trace","0","snapshot","currentState"));
 eq(null, at(actual,"trace","0","exception"));
 eq("CANCELED", at(actual,"trace","1","snapshot","currentState"));
 eq(null, at(actual,"trace","1","exception"));
 eq("ACTIVE", at(actual,"trace","2","snapshot","currentState"));
 eq(null, at(actual,"trace","2","exception"));
 }
 @Test void job_000068_4() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R09_SubscriptionLifecycle\nnew\tVFJJQUw=\nhandleEvent\tVVBHUkFERQ==\nhandleEvent\tUEFZTUVOVF9GQUlMUw==\nhandleEvent\tR1JBQ0VfRVhDRUVERUQ=\n");
 eq("ACTIVE", at(actual,"trace","0","snapshot","currentState"));
 eq(null, at(actual,"trace","0","exception"));
 eq("PAST_DUE", at(actual,"trace","1","snapshot","currentState"));
 eq(null, at(actual,"trace","1","exception"));
 eq("EXPIRED", at(actual,"trace","2","snapshot","currentState"));
 eq(null, at(actual,"trace","2","exception"));
 }
 @Test void job_000068_5() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R09_SubscriptionLifecycle\nnew\tVFJJQUw=\nhandleEvent\tUEFZTUVOVF9GQUlMUw==\n");
 eq("TRIAL", at(actual,"trace","0","snapshot","currentState"));
 eq("IllegalStateException", at(actual,"trace","0","exception"));
 }
 @Test void job_000070_0() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R07_OrderLifecycle\nnew\tQ1JFQVRFRA==\nhandleEvent\tUEFZ\nhandleEvent\tRlVMRklMTA==\n");
 eq("PAID", at(actual,"trace","0","snapshot","currentState"));
 eq(null, at(actual,"trace","0","exception"));
 eq("FULFILLED", at(actual,"trace","1","snapshot","currentState"));
 eq(null, at(actual,"trace","1","exception"));
 }
 @Test void job_000070_1() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R07_OrderLifecycle\nnew\tQ1JFQVRFRA==\nhandleEvent\tQ0FOQ0VM\n");
 eq("CANCELLED", at(actual,"trace","0","snapshot","currentState"));
 eq(null, at(actual,"trace","0","exception"));
 }
 @Test void job_000070_2() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R07_OrderLifecycle\nnew\tQ1JFQVRFRA==\nhandleEvent\tUEFZ\nhandleEvent\tQ0FOQ0VM\n");
 eq("PAID", at(actual,"trace","0","snapshot","currentState"));
 eq(null, at(actual,"trace","0","exception"));
 eq("REFUNDED", at(actual,"trace","1","snapshot","currentState"));
 eq(null, at(actual,"trace","1","exception"));
 }
 @Test void job_000070_3() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R07_OrderLifecycle\nnew\tQ1JFQVRFRA==\nhandleEvent\tRlVMRklMTA==\n");
 eq("CREATED", at(actual,"trace","0","snapshot","currentState"));
 eq("IllegalStateException", at(actual,"trace","0","exception"));
 }
 @Test void job_000070_4() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R07_OrderLifecycle\nnew\tQ1JFQVRFRA==\nhandleEvent\tQ0FOQ0VM\nhandleEvent\tUEFZ\n");
 eq("CANCELLED", at(actual,"trace","0","snapshot","currentState"));
 eq(null, at(actual,"trace","0","exception"));
 eq("CANCELLED", at(actual,"trace","1","snapshot","currentState"));
 eq("IllegalStateException", at(actual,"trace","1","exception"));
 }
 @Test void job_000073_0() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R03_PhoneValidation\nnew\nvalidatePhoneNumber\tMTIzNDU2Nzg5\n");
 eq("IllegalArgumentException", at(actual,"trace","0","exception"));
 }
 @Test void job_000073_1() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R03_PhoneValidation\nnew\nvalidatePhoneNumber\tMTIzNDU2Nzg5MA==\n");
 eq(null, at(actual,"trace","0","exception"));
 }
 @Test void job_000073_2() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R03_PhoneValidation\nnew\nvalidatePhoneNumber\tMTIzNDU2Nzg5MDE=\n");
 eq(null, at(actual,"trace","0","exception"));
 }
 @Test void job_000073_3() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R03_PhoneValidation\nnew\nvalidatePhoneNumber\tMTIzNDU2Nzg5MDEy\n");
 eq("IllegalArgumentException", at(actual,"trace","0","exception"));
 }
 @Test void job_000073_4() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R03_PhoneValidation\nnew\nvalidatePhoneNumber\tYWJjZGVmZ2hpag==\n");
 eq("IllegalArgumentException", at(actual,"trace","0","exception"));
 }
 @Test void job_000073_5() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R03_PhoneValidation\nnew\nvalidatePhoneNumber\t\n");
 eq("IllegalArgumentException", at(actual,"trace","0","exception"));
 }
 @Test void job_000073_6() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R03_PhoneValidation\nnew\nvalidatePhoneNumber\t~\n");
 eq("IllegalArgumentException", at(actual,"trace","0","exception"));
 }
 @Test void job_000074_0() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R05_DiscountShipping\nnew\ncalculatePricing\tR09MRA==\tNTA=\t~\n");
 eq(20, at(actual,"trace","0","result","discountPercentage"));
 eq("FREE", at(actual,"trace","0","result","shippingType"));
 }
 @Test void job_000074_1() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R05_DiscountShipping\nnew\ncalculatePricing\tR09MRA==\tNDkuOTk=\t~\n");
 eq(15, at(actual,"trace","0","result","discountPercentage"));
 eq("STANDARD", at(actual,"trace","0","result","shippingType"));
 }
 @Test void job_000074_2() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R05_DiscountShipping\nnew\ncalculatePricing\tU0lMVkVS\tNzU=\t~\n");
 eq(10, at(actual,"trace","0","result","discountPercentage"));
 eq("FREE", at(actual,"trace","0","result","shippingType"));
 }
 @Test void job_000074_3() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R05_DiscountShipping\nnew\ncalculatePricing\tU0lMVkVS\tMTA=\tU0FWRTU=\n");
 eq(5, at(actual,"trace","0","result","discountPercentage"));
 eq("STANDARD", at(actual,"trace","0","result","shippingType"));
 }
 @Test void job_000074_4() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R05_DiscountShipping\nnew\ncalculatePricing\tQlJPTlpF\tMTAw\t~\n");
 eq(0, at(actual,"trace","0","result","discountPercentage"));
 eq("FREE", at(actual,"trace","0","result","shippingType"));
 }
 @Test void job_000074_5() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R05_DiscountShipping\nnew\ncalculatePricing\tQlJPTlpF\tNQ==\t~\n");
 eq(0, at(actual,"trace","0","result","discountPercentage"));
 eq("STANDARD", at(actual,"trace","0","result","shippingType"));
 }
 @Test void job_000078_0() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R05_DiscountShipping\nnew\ncalculatePricing\tR09MRA==\tNTA=\t~\n");
 eq(20, at(actual,"trace","0","result","discountPercentage"));
 eq("FREE", at(actual,"trace","0","result","shippingType"));
 }
 @Test void job_000078_1() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R05_DiscountShipping\nnew\ncalculatePricing\tR09MRA==\tNDkuOTk=\t~\n");
 eq(15, at(actual,"trace","0","result","discountPercentage"));
 eq("STANDARD", at(actual,"trace","0","result","shippingType"));
 }
 @Test void job_000078_2() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R05_DiscountShipping\nnew\ncalculatePricing\tU0lMVkVS\tNzU=\t~\n");
 eq(10, at(actual,"trace","0","result","discountPercentage"));
 eq("FREE", at(actual,"trace","0","result","shippingType"));
 }
 @Test void job_000078_3() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R05_DiscountShipping\nnew\ncalculatePricing\tU0lMVkVS\tNTA=\tU0FWRTU=\n");
 eq(5, at(actual,"trace","0","result","discountPercentage"));
 eq("STANDARD", at(actual,"trace","0","result","shippingType"));
 }
 @Test void job_000078_4() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R05_DiscountShipping\nnew\ncalculatePricing\tQlJPTlpF\tMTAw\t~\n");
 eq(0, at(actual,"trace","0","result","discountPercentage"));
 eq("FREE", at(actual,"trace","0","result","shippingType"));
 }
 @Test void job_000078_5() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R05_DiscountShipping\nnew\ncalculatePricing\tQlJPTlpF\tMTA=\t~\n");
 eq(0, at(actual,"trace","0","result","discountPercentage"));
 eq("STANDARD", at(actual,"trace","0","result","shippingType"));
 }
 @Test void job_000083_0() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R01_Pagination\nnew\nresolvePagination\tMA==\tMjA=\n");
 eq(null, at(actual,"trace","0","exception"));
 }
 @Test void job_000083_1() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R01_Pagination\nnew\nresolvePagination\tLTE=\tMjA=\n");
 eq("IllegalArgumentException", at(actual,"trace","0","exception"));
 }
 @Test void job_000083_2() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R01_Pagination\nnew\nresolvePagination\tMA==\tMA==\n");
 eq("IllegalArgumentException", at(actual,"trace","0","exception"));
 }
 @Test void job_000083_3() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R01_Pagination\nnew\nresolvePagination\tMA==\tMTAx\n");
 eq("IllegalArgumentException", at(actual,"trace","0","exception"));
 }
 @Test void job_000083_4() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R01_Pagination\nnew\nresolvePagination\tMA==\tMQ==\n");
 eq(null, at(actual,"trace","0","exception"));
 }
 @Test void job_000083_5() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R01_Pagination\nnew\nresolvePagination\tMA==\tMTAw\n");
 eq(null, at(actual,"trace","0","exception"));
 }
 @Test void job_000083_6() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R01_Pagination\nnew\nresolvePagination\t~\t~\n");
 eq(null, at(actual,"trace","0","exception"));
 }
 @Test void job_000087_0() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R05_DiscountShipping\nnew\ncalculatePricing\tR09MRA==\tNTAuMA==\t~\n");
 eq(20, at(actual,"trace","0","result","discountPercentage"));
 eq("FREE", at(actual,"trace","0","result","shippingType"));
 }
 @Test void job_000087_1() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R05_DiscountShipping\nnew\ncalculatePricing\tR09MRA==\tNDkuOTk=\t~\n");
 eq(15, at(actual,"trace","0","result","discountPercentage"));
 eq("STANDARD", at(actual,"trace","0","result","shippingType"));
 }
 @Test void job_000087_2() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R05_DiscountShipping\nnew\ncalculatePricing\tU0lMVkVS\tNzUuMA==\t~\n");
 eq(10, at(actual,"trace","0","result","discountPercentage"));
 eq("FREE", at(actual,"trace","0","result","shippingType"));
 }
 @Test void job_000087_3() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R05_DiscountShipping\nnew\ncalculatePricing\tU0lMVkVS\tMTAuMA==\tU0FWRTU=\n");
 eq(5, at(actual,"trace","0","result","discountPercentage"));
 eq("STANDARD", at(actual,"trace","0","result","shippingType"));
 }
 @Test void job_000087_4() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R05_DiscountShipping\nnew\ncalculatePricing\tQlJPTlpF\tMTAwLjA=\t~\n");
 eq(0, at(actual,"trace","0","result","discountPercentage"));
 eq("FREE", at(actual,"trace","0","result","shippingType"));
 }
 @Test void job_000087_5() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R05_DiscountShipping\nnew\ncalculatePricing\tQlJPTlpF\tNTAuMA==\t~\n");
 eq(0, at(actual,"trace","0","result","discountPercentage"));
 eq("STANDARD", at(actual,"trace","0","result","shippingType"));
 }
 @Test void job_000091_0() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R01_Pagination\nnew\nresolvePagination\tMA==\tMQ==\n");
 eq(null, at(actual,"trace","0","exception"));
 }
 @Test void job_000091_1() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R01_Pagination\nnew\nresolvePagination\tMA==\tMTAw\n");
 eq(null, at(actual,"trace","0","exception"));
 }
 @Test void job_000091_2() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R01_Pagination\nnew\nresolvePagination\tLTE=\tMjA=\n");
 eq("IllegalArgumentException", at(actual,"trace","0","exception"));
 }
 @Test void job_000091_3() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R01_Pagination\nnew\nresolvePagination\tMA==\tMA==\n");
 eq("IllegalArgumentException", at(actual,"trace","0","exception"));
 }
 @Test void job_000091_4() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R01_Pagination\nnew\nresolvePagination\tMA==\tMTAx\n");
 eq("IllegalArgumentException", at(actual,"trace","0","exception"));
 }
 @Test void job_000097_0() throws Exception {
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
 @Test void job_000097_1() throws Exception {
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
 @Test void job_000097_2() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R08_AccountLockout\nnew\nhandleEvent\tUkVRVUlSRV9SRVNFVA==\nhandleEvent\tUkVTRVRfU1VDQ0VTUw==\n");
 eq("PASSWORD_RESET_REQUIRED", at(actual,"trace","0","snapshot","currentState"));
 eq(0, at(actual,"trace","0","snapshot","consecutiveFailedAttempts"));
 eq(null, at(actual,"trace","0","exception"));
 eq("ACTIVE", at(actual,"trace","1","snapshot","currentState"));
 eq(0, at(actual,"trace","1","snapshot","consecutiveFailedAttempts"));
 eq(null, at(actual,"trace","1","exception"));
 }
 @Test void job_000102_0() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R11_EcommerceCheckout\nnew\tMTA=\npreparePayment\tMQ==\tMTAuMA==\tZmFsc2U=\t~\n");
 eq(null, at(actual,"trace","0","exception"));
 eq("AWAITING_PAYMENT", at(actual,"trace","0","snapshot","state"));
 eq(10, at(actual,"trace","0","snapshot","stock"));
 eq("SUCCESS", at(actual,"trace","0","result","status"));
 eq(10.0, at(actual,"trace","0","result","finalPrice"));
 }
 @Test void job_000102_1() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R11_EcommerceCheckout\nnew\tNTA=\npreparePayment\tNTA=\tMS4w\tZmFsc2U=\t~\n");
 eq(null, at(actual,"trace","0","exception"));
 eq("AWAITING_PAYMENT", at(actual,"trace","0","snapshot","state"));
 eq(50, at(actual,"trace","0","snapshot","stock"));
 eq("SUCCESS", at(actual,"trace","0","result","status"));
 eq(50.0, at(actual,"trace","0","result","finalPrice"));
 }
 @Test void job_000102_2() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R11_EcommerceCheckout\nnew\tNQ==\npreparePayment\tMTA=\tMTAuMA==\tZmFsc2U=\t~\n");
 eq(null, at(actual,"trace","0","exception"));
 eq("CART", at(actual,"trace","0","snapshot","state"));
 eq(5, at(actual,"trace","0","snapshot","stock"));
 eq("OUT_OF_STOCK", at(actual,"trace","0","result","status"));
 eq(0.0, at(actual,"trace","0","result","finalPrice"));
 }
 @Test void job_000102_3() throws Exception {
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
 @Test void job_000102_4() throws Exception {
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
 @Test void job_000103_0() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R06_InsurancePremium\nnew\nassessRisk\tMzA=\tMTAw\tZmFsc2U=\tdHJ1ZQ==\n");
 eq("DECLINED", at(actual,"trace","0","result","category"));
 eq(0, at(actual,"trace","0","result","surchargePercent"));
 }
 @Test void job_000103_1() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R06_InsurancePremium\nnew\nassessRisk\tMjA=\tMjUw\tZmFsc2U=\tZmFsc2U=\n");
 eq("HIGH", at(actual,"trace","0","result","category"));
 eq(50, at(actual,"trace","0","result","surchargePercent"));
 }
 @Test void job_000103_2() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R06_InsurancePremium\nnew\nassessRisk\tMjQ=\tMTUw\tZmFsc2U=\tZmFsc2U=\n");
 eq("MODERATE", at(actual,"trace","0","result","category"));
 eq(20, at(actual,"trace","0","result","surchargePercent"));
 }
 @Test void job_000103_3() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R06_InsurancePremium\nnew\nassessRisk\tNDA=\tMTUw\tdHJ1ZQ==\tZmFsc2U=\n");
 eq("MODERATE", at(actual,"trace","0","result","category"));
 eq(25, at(actual,"trace","0","result","surchargePercent"));
 }
 @Test void job_000103_4() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R06_InsurancePremium\nnew\nassessRisk\tNTA=\tMTUw\tZmFsc2U=\tZmFsc2U=\n");
 eq("STANDARD", at(actual,"trace","0","result","category"));
 eq(0, at(actual,"trace","0","result","surchargePercent"));
 }
 @Test void job_000104_0() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R11_EcommerceCheckout\nnew\tMTA=\npreparePayment\tMQ==\tMTAuMA==\tZmFsc2U=\t~\n");
 eq(null, at(actual,"trace","0","exception"));
 eq("AWAITING_PAYMENT", at(actual,"trace","0","snapshot","state"));
 eq(10, at(actual,"trace","0","snapshot","stock"));
 eq("SUCCESS", at(actual,"trace","0","result","status"));
 eq(10.0, at(actual,"trace","0","result","finalPrice"));
 }
 @Test void job_000104_1() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R11_EcommerceCheckout\nnew\tMTA=\npreparePayment\tMA==\tMTAuMA==\tZmFsc2U=\t~\n");
 eq(null, at(actual,"trace","0","exception"));
 eq("CART", at(actual,"trace","0","snapshot","state"));
 eq(10, at(actual,"trace","0","snapshot","stock"));
 eq("INVALID_QUANTITY", at(actual,"trace","0","result","status"));
 eq(0.0, at(actual,"trace","0","result","finalPrice"));
 }
 @Test void job_000104_2() throws Exception {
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
 @Test void job_000117_0() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R04_CreditApproval\nnew\nevaluate\tNzUw\tMC4z\tNQ==\n");
 eq("APPROVED_TIER_1", at(actual,"trace","0","result","decision"));
 eq(4.5, at(actual,"trace","0","result","interestRate"));
 }
 @Test void job_000117_1() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R04_CreditApproval\nnew\nevaluate\tNzAw\tMC4z\tMw==\n");
 eq("APPROVED_TIER_2", at(actual,"trace","0","result","decision"));
 eq(6.5, at(actual,"trace","0","result","interestRate"));
 }
 @Test void job_000117_2() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R04_CreditApproval\nnew\nevaluate\tNzAw\tMC40\tNA==\n");
 eq("MANUAL_REVIEW", at(actual,"trace","0","result","decision"));
 eq(0, at(actual,"trace","0","result","interestRate"));
 }
 @Test void job_000117_3() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R04_CreditApproval\nnew\nevaluate\tNjAw\tMC4y\tMTA=\n");
 eq("REJECTED", at(actual,"trace","0","result","decision"));
 eq(0, at(actual,"trace","0","result","interestRate"));
 }
 @Test void job_000117_4() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R04_CreditApproval\nnew\nevaluate\tNzUw\tMC41\tNQ==\n");
 eq("REJECTED", at(actual,"trace","0","result","decision"));
 eq(0, at(actual,"trace","0","result","interestRate"));
 }
 @Test void job_000123_0() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R02_PetAgeValidation\nnew\nvalidateBirthDate\tMjAyNC0wMS0wMQ==\tMjAyNC0wMS0wMg==\n");
 eq(null, at(actual,"trace","0","exception"));
 }
 @Test void job_000123_1() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R02_PetAgeValidation\nnew\nvalidateBirthDate\tMjAyNC0wMS0wMw==\tMjAyNC0wMS0wMg==\n");
 eq("IllegalArgumentException", at(actual,"trace","0","exception"));
 }
 @Test void job_000123_2() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R02_PetAgeValidation\nnew\nvalidateBirthDate\tMTk5NC0wMS0wMg==\tMjAyNC0wMS0wMg==\n");
 eq(null, at(actual,"trace","0","exception"));
 }
 @Test void job_000123_4() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R02_PetAgeValidation\nnew\nvalidateBirthDate\t~\tMjAyNC0wMS0wMg==\n");
 eq("IllegalArgumentException", at(actual,"trace","0","exception"));
 }
 @Test void job_000124_1() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R12_FlightReservation\nnew\tNA==\nbook\tNQ==\tRklSU1Q=\tZmFsc2U=\tMA==\n");
 eq(null, at(actual,"trace","0","exception"));
 eq("HOLD", at(actual,"trace","0","snapshot","status"));
 eq(4, at(actual,"trace","0","snapshot","availableSeats"));
 eq("FLIGHT_FULL", at(actual,"trace","0","result","outcome"));
 eq(0.0, at(actual,"trace","0","result","chargedPrice"));
 }
 @Test void job_000124_2() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R12_FlightReservation\nnew\tMTA=\nbook\tMQ==\tQlVTSU5FU1M=\tZmFsc2U=\tMA==\ncancel\tNw==\tMQ==\n");
 eq(null, at(actual,"trace","0","exception"));
 eq("CONFIRMED", at(actual,"trace","0","snapshot","status"));
 eq(9, at(actual,"trace","0","snapshot","availableSeats"));
 eq("SUCCESS", at(actual,"trace","0","result","outcome"));
 eq(600.0, at(actual,"trace","0","result","chargedPrice"));
 eq(null, at(actual,"trace","1","exception"));
 eq("CANCELLED", at(actual,"trace","1","snapshot","status"));
 eq(10, at(actual,"trace","1","snapshot","availableSeats"));
 eq("CANCELLED_WITH_REFUND", at(actual,"trace","1","result","outcome"));
 eq(0.0, at(actual,"trace","1","result","chargedPrice"));
 }
 @Test void job_000124_3() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R12_FlightReservation\nnew\tMTA=\ncheckIn\n");
 eq(null, at(actual,"trace","0","exception"));
 eq("HOLD", at(actual,"trace","0","snapshot","status"));
 eq(10, at(actual,"trace","0","snapshot","availableSeats"));
 eq("INVALID_STATUS", at(actual,"trace","0","result","outcome"));
 eq(0.0, at(actual,"trace","0","result","chargedPrice"));
 }
 @Test void job_000128_0() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R05_DiscountShipping\nnew\ncalculatePricing\tR09MRA==\tNTA=\t~\n");
 eq(20, at(actual,"trace","0","result","discountPercentage"));
 eq("FREE", at(actual,"trace","0","result","shippingType"));
 }
 @Test void job_000128_1() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R05_DiscountShipping\nnew\ncalculatePricing\tR09MRA==\tNDkuOTk=\t~\n");
 eq(15, at(actual,"trace","0","result","discountPercentage"));
 eq("STANDARD", at(actual,"trace","0","result","shippingType"));
 }
 @Test void job_000128_2() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R05_DiscountShipping\nnew\ncalculatePricing\tU0lMVkVS\tNzU=\t~\n");
 eq(10, at(actual,"trace","0","result","discountPercentage"));
 eq("FREE", at(actual,"trace","0","result","shippingType"));
 }
 @Test void job_000128_3() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R05_DiscountShipping\nnew\ncalculatePricing\tU0lMVkVS\tMjA=\tU0FWRTU=\n");
 eq(5, at(actual,"trace","0","result","discountPercentage"));
 eq("STANDARD", at(actual,"trace","0","result","shippingType"));
 }
 @Test void job_000128_4() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R05_DiscountShipping\nnew\ncalculatePricing\tQlJPTlpF\tMTAw\t~\n");
 eq(0, at(actual,"trace","0","result","discountPercentage"));
 eq("FREE", at(actual,"trace","0","result","shippingType"));
 }
 @Test void job_000128_5() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R05_DiscountShipping\nnew\ncalculatePricing\tQlJPTlpF\tNTA=\t~\n");
 eq(0, at(actual,"trace","0","result","discountPercentage"));
 eq("STANDARD", at(actual,"trace","0","result","shippingType"));
 }
 @Test void job_000131_0() throws Exception {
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
 @Test void job_000131_1() throws Exception {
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
 @Test void job_000131_2() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R08_AccountLockout\nnew\nhandleEvent\tUkVRVUlSRV9SRVNFVA==\nhandleEvent\tUkVTRVRfU1VDQ0VTUw==\n");
 eq("PASSWORD_RESET_REQUIRED", at(actual,"trace","0","snapshot","currentState"));
 eq(0, at(actual,"trace","0","snapshot","consecutiveFailedAttempts"));
 eq(null, at(actual,"trace","0","exception"));
 eq("ACTIVE", at(actual,"trace","1","snapshot","currentState"));
 eq(0, at(actual,"trace","1","snapshot","consecutiveFailedAttempts"));
 eq(null, at(actual,"trace","1","exception"));
 }
 @Test void job_000136_0() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R07_OrderLifecycle\nnew\tQ1JFQVRFRA==\nhandleEvent\tUEFZ\n");
 eq("PAID", at(actual,"trace","0","snapshot","currentState"));
 eq(null, at(actual,"trace","0","exception"));
 }
 @Test void job_000136_1() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R07_OrderLifecycle\nnew\tQ1JFQVRFRA==\nhandleEvent\tQ0FOQ0VM\n");
 eq("CANCELLED", at(actual,"trace","0","snapshot","currentState"));
 eq(null, at(actual,"trace","0","exception"));
 }
 @Test void job_000136_2() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R07_OrderLifecycle\nnew\tQ1JFQVRFRA==\nhandleEvent\tUEFZ\nhandleEvent\tRlVMRklMTA==\n");
 eq("PAID", at(actual,"trace","0","snapshot","currentState"));
 eq(null, at(actual,"trace","0","exception"));
 eq("FULFILLED", at(actual,"trace","1","snapshot","currentState"));
 eq(null, at(actual,"trace","1","exception"));
 }
 @Test void job_000136_3() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R07_OrderLifecycle\nnew\tQ1JFQVRFRA==\nhandleEvent\tUEFZ\nhandleEvent\tQ0FOQ0VM\n");
 eq("PAID", at(actual,"trace","0","snapshot","currentState"));
 eq(null, at(actual,"trace","0","exception"));
 eq("REFUNDED", at(actual,"trace","1","snapshot","currentState"));
 eq(null, at(actual,"trace","1","exception"));
 }
 @Test void job_000136_4() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R07_OrderLifecycle\nnew\tQ1JFQVRFRA==\nhandleEvent\tRlVMRklMTA==\n");
 eq("CREATED", at(actual,"trace","0","snapshot","currentState"));
 eq("IllegalStateException", at(actual,"trace","0","exception"));
 }
 @Test void job_000136_5() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R07_OrderLifecycle\nnew\tQ1JFQVRFRA==\nhandleEvent\tQ0FOQ0VM\nhandleEvent\tUEFZ\n");
 eq("CANCELLED", at(actual,"trace","0","snapshot","currentState"));
 eq(null, at(actual,"trace","0","exception"));
 eq("CANCELLED", at(actual,"trace","1","snapshot","currentState"));
 eq("IllegalStateException", at(actual,"trace","1","exception"));
 }
 @Test void job_000140_0() throws Exception {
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
 @Test void job_000140_1() throws Exception {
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
 @Test void job_000140_2() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R10_ATMWithdrawal\nnew\tMTAw\tMTAw\nenterPin\tMTIzNA==\tMTIzNA==\nrequestWithdrawal\tMTA=\n");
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
 @Test void job_000140_3() throws Exception {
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
 @Test void job_000144_0() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R07_OrderLifecycle\nnew\tQ1JFQVRFRA==\nhandleEvent\tUEFZ\nhandleEvent\tRlVMRklMTA==\n");
 eq("PAID", at(actual,"trace","0","snapshot","currentState"));
 eq(null, at(actual,"trace","0","exception"));
 eq("FULFILLED", at(actual,"trace","1","snapshot","currentState"));
 eq(null, at(actual,"trace","1","exception"));
 }
 @Test void job_000144_1() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R07_OrderLifecycle\nnew\tQ1JFQVRFRA==\nhandleEvent\tQ0FOQ0VM\n");
 eq("CANCELLED", at(actual,"trace","0","snapshot","currentState"));
 eq(null, at(actual,"trace","0","exception"));
 }
 @Test void job_000144_2() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R07_OrderLifecycle\nnew\tQ1JFQVRFRA==\nhandleEvent\tUEFZ\nhandleEvent\tQ0FOQ0VM\n");
 eq("PAID", at(actual,"trace","0","snapshot","currentState"));
 eq(null, at(actual,"trace","0","exception"));
 eq("REFUNDED", at(actual,"trace","1","snapshot","currentState"));
 eq(null, at(actual,"trace","1","exception"));
 }
 @Test void job_000144_3() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R07_OrderLifecycle\nnew\tQ1JFQVRFRA==\nhandleEvent\tRlVMRklMTA==\n");
 eq("CREATED", at(actual,"trace","0","snapshot","currentState"));
 eq("IllegalStateException", at(actual,"trace","0","exception"));
 }
 @Test void job_000144_4() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R07_OrderLifecycle\nnew\tQ1JFQVRFRA==\nhandleEvent\tQ0FOQ0VM\nhandleEvent\tUEFZ\n");
 eq("CANCELLED", at(actual,"trace","0","snapshot","currentState"));
 eq(null, at(actual,"trace","0","exception"));
 eq("CANCELLED", at(actual,"trace","1","snapshot","currentState"));
 eq("IllegalStateException", at(actual,"trace","1","exception"));
 }
 @Test void job_000146_0() throws Exception {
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
 @Test void job_000146_1() throws Exception {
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
 @Test void job_000146_2() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R08_AccountLockout\nnew\nhandleEvent\tUkVRVUlSRV9SRVNFVA==\nhandleEvent\tUkVTRVRfU1VDQ0VTUw==\n");
 eq("PASSWORD_RESET_REQUIRED", at(actual,"trace","0","snapshot","currentState"));
 eq(0, at(actual,"trace","0","snapshot","consecutiveFailedAttempts"));
 eq(null, at(actual,"trace","0","exception"));
 eq("ACTIVE", at(actual,"trace","1","snapshot","currentState"));
 eq(0, at(actual,"trace","1","snapshot","consecutiveFailedAttempts"));
 eq(null, at(actual,"trace","1","exception"));
 }
 @Test void job_000146_3() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R08_AccountLockout\nnew\nhandleEvent\tQURNSU5fU1VTUEVORA==\n");
 eq("SUSPENDED", at(actual,"trace","0","snapshot","currentState"));
 eq(0, at(actual,"trace","0","snapshot","consecutiveFailedAttempts"));
 eq(null, at(actual,"trace","0","exception"));
 }
 @Test void job_000154_0() throws Exception {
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
 @Test void job_000154_1() throws Exception {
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
 @Test void job_000154_2() throws Exception {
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
 @Test void job_000158_0() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R11_EcommerceCheckout\nnew\tMTA=\npreparePayment\tMQ==\tMTAuMA==\tZmFsc2U=\t~\n");
 eq(null, at(actual,"trace","0","exception"));
 eq("AWAITING_PAYMENT", at(actual,"trace","0","snapshot","state"));
 eq(10, at(actual,"trace","0","snapshot","stock"));
 eq("SUCCESS", at(actual,"trace","0","result","status"));
 eq(10.0, at(actual,"trace","0","result","finalPrice"));
 }
 @Test void job_000158_1() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R11_EcommerceCheckout\nnew\tMTA=\npreparePayment\tMA==\tMTAuMA==\tZmFsc2U=\t~\n");
 eq(null, at(actual,"trace","0","exception"));
 eq("CART", at(actual,"trace","0","snapshot","state"));
 eq(10, at(actual,"trace","0","snapshot","stock"));
 eq("INVALID_QUANTITY", at(actual,"trace","0","result","status"));
 eq(0.0, at(actual,"trace","0","result","finalPrice"));
 }
 @Test void job_000158_2() throws Exception {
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
 @Test void job_000158_3() throws Exception {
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
 @Test void job_000163_0() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R04_CreditApproval\nnew\nevaluate\tNzUw\tMC4z\tNQ==\n");
 eq("APPROVED_TIER_1", at(actual,"trace","0","result","decision"));
 eq(4.5, at(actual,"trace","0","result","interestRate"));
 }
 @Test void job_000163_1() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R04_CreditApproval\nnew\nevaluate\tNjgw\tMC4z\tMw==\n");
 eq("APPROVED_TIER_2", at(actual,"trace","0","result","decision"));
 eq(6.5, at(actual,"trace","0","result","interestRate"));
 }
 @Test void job_000163_2() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R04_CreditApproval\nnew\nevaluate\tNzAw\tMC40\tNA==\n");
 eq("MANUAL_REVIEW", at(actual,"trace","0","result","decision"));
 eq(0, at(actual,"trace","0","result","interestRate"));
 }
 @Test void job_000163_3() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R04_CreditApproval\nnew\nevaluate\tNjAw\tMC4y\tMTA=\n");
 eq("REJECTED", at(actual,"trace","0","result","decision"));
 eq(0, at(actual,"trace","0","result","interestRate"));
 }
 @Test void job_000163_4() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R04_CreditApproval\nnew\nevaluate\tNzUw\tMC41\tNQ==\n");
 eq("REJECTED", at(actual,"trace","0","result","decision"));
 eq(0, at(actual,"trace","0","result","interestRate"));
 }
 @Test void job_000166_0() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R01_Pagination\nnew\nresolvePagination\t~\t~\n");
 eq(null, at(actual,"trace","0","exception"));
 }
 @Test void job_000166_1() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R01_Pagination\nnew\nresolvePagination\tMA==\tMjA=\n");
 eq(null, at(actual,"trace","0","exception"));
 }
 @Test void job_000166_2() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R01_Pagination\nnew\nresolvePagination\tMA==\tMQ==\n");
 eq(null, at(actual,"trace","0","exception"));
 }
 @Test void job_000166_3() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R01_Pagination\nnew\nresolvePagination\tMA==\tMTAw\n");
 eq(null, at(actual,"trace","0","exception"));
 }
 @Test void job_000166_4() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R01_Pagination\nnew\nresolvePagination\tLTE=\tMjA=\n");
 eq("IllegalArgumentException", at(actual,"trace","0","exception"));
 }
 @Test void job_000166_5() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R01_Pagination\nnew\nresolvePagination\tMA==\tMA==\n");
 eq("IllegalArgumentException", at(actual,"trace","0","exception"));
 }
 @Test void job_000166_6() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R01_Pagination\nnew\nresolvePagination\tMA==\tMTAx\n");
 eq("IllegalArgumentException", at(actual,"trace","0","exception"));
 }
 @Test void job_000169_0() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R06_InsurancePremium\nnew\nassessRisk\tMzA=\tMTAw\tZmFsc2U=\tdHJ1ZQ==\n");
 eq("DECLINED", at(actual,"trace","0","result","category"));
 eq(0, at(actual,"trace","0","result","surchargePercent"));
 }
 @Test void job_000169_1() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R06_InsurancePremium\nnew\nassessRisk\tMjA=\tMjUw\tZmFsc2U=\tZmFsc2U=\n");
 eq("HIGH", at(actual,"trace","0","result","category"));
 eq(50, at(actual,"trace","0","result","surchargePercent"));
 }
 @Test void job_000169_2() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R06_InsurancePremium\nnew\nassessRisk\tMjA=\tMTUw\tZmFsc2U=\tZmFsc2U=\n");
 eq("MODERATE", at(actual,"trace","0","result","category"));
 eq(20, at(actual,"trace","0","result","surchargePercent"));
 }
 @Test void job_000169_3() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R06_InsurancePremium\nnew\nassessRisk\tNDA=\tMTUw\tdHJ1ZQ==\tZmFsc2U=\n");
 eq("MODERATE", at(actual,"trace","0","result","category"));
 eq(25, at(actual,"trace","0","result","surchargePercent"));
 }
 @Test void job_000169_4() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R06_InsurancePremium\nnew\nassessRisk\tNDA=\tMTUw\tZmFsc2U=\tZmFsc2U=\n");
 eq("STANDARD", at(actual,"trace","0","result","category"));
 eq(0, at(actual,"trace","0","result","surchargePercent"));
 }
 @Test void job_000170_0() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R03_PhoneValidation\nnew\nvalidatePhoneNumber\tMTIzNDU2Nzg5\n");
 eq("IllegalArgumentException", at(actual,"trace","0","exception"));
 }
 @Test void job_000170_1() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R03_PhoneValidation\nnew\nvalidatePhoneNumber\tMTIzNDU2Nzg5MA==\n");
 eq(null, at(actual,"trace","0","exception"));
 }
 @Test void job_000170_2() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R03_PhoneValidation\nnew\nvalidatePhoneNumber\tMTIzNDU2Nzg5MDE=\n");
 eq(null, at(actual,"trace","0","exception"));
 }
 @Test void job_000170_3() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R03_PhoneValidation\nnew\nvalidatePhoneNumber\tMTIzNDU2Nzg5MDEy\n");
 eq("IllegalArgumentException", at(actual,"trace","0","exception"));
 }
 @Test void job_000170_4() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R03_PhoneValidation\nnew\nvalidatePhoneNumber\tMTIzNDU2Nzg5YQ==\n");
 eq("IllegalArgumentException", at(actual,"trace","0","exception"));
 }
 @Test void job_000170_5() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R03_PhoneValidation\nnew\nvalidatePhoneNumber\t\n");
 eq("IllegalArgumentException", at(actual,"trace","0","exception"));
 }
 @Test void job_000170_6() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R03_PhoneValidation\nnew\nvalidatePhoneNumber\t~\n");
 eq("IllegalArgumentException", at(actual,"trace","0","exception"));
 }
 @Test void job_000173_0() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R02_PetAgeValidation\nnew\nvalidateBirthDate\tMjAyMy0wMS0wMQ==\tMjAyMy0wMS0wMQ==\n");
 eq(null, at(actual,"trace","0","exception"));
 }
 @Test void job_000173_1() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R02_PetAgeValidation\nnew\nvalidateBirthDate\tMjAyMy0wMS0wMg==\tMjAyMy0wMS0wMQ==\n");
 eq("IllegalArgumentException", at(actual,"trace","0","exception"));
 }
 @Test void job_000173_2() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R02_PetAgeValidation\nnew\nvalidateBirthDate\tMTk5My0wMS0wMQ==\tMjAyMy0wMS0wMQ==\n");
 eq(null, at(actual,"trace","0","exception"));
 }
 @Test void job_000173_4() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R02_PetAgeValidation\nnew\nvalidateBirthDate\t~\tMjAyMy0wMS0wMQ==\n");
 eq("IllegalArgumentException", at(actual,"trace","0","exception"));
 }
 @Test void job_000178_0() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R09_SubscriptionLifecycle\nnew\tVFJJQUw=\nhandleEvent\tVVBHUkFERQ==\n");
 eq("ACTIVE", at(actual,"trace","0","snapshot","currentState"));
 eq(null, at(actual,"trace","0","exception"));
 }
 @Test void job_000178_1() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R09_SubscriptionLifecycle\nnew\tVFJJQUw=\nhandleEvent\tQ1lDTEVfRU5E\n");
 eq("EXPIRED", at(actual,"trace","0","snapshot","currentState"));
 eq(null, at(actual,"trace","0","exception"));
 }
 @Test void job_000178_3() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R09_SubscriptionLifecycle\nnew\tVFJJQUw=\nhandleEvent\tVVBHUkFERQ==\nhandleEvent\tUEFZTUVOVF9GQUlMUw==\nhandleEvent\tUEFZTUVOVF9SRUNPVkVSUw==\nhandleEvent\tUEFZTUVOVF9GQUlMUw==\nhandleEvent\tR1JBQ0VfRVhDRUVERUQ=\n");
 eq("ACTIVE", at(actual,"trace","0","snapshot","currentState"));
 eq(null, at(actual,"trace","0","exception"));
 eq("PAST_DUE", at(actual,"trace","1","snapshot","currentState"));
 eq(null, at(actual,"trace","1","exception"));
 eq("ACTIVE", at(actual,"trace","2","snapshot","currentState"));
 eq(null, at(actual,"trace","2","exception"));
 eq("PAST_DUE", at(actual,"trace","3","snapshot","currentState"));
 eq(null, at(actual,"trace","3","exception"));
 eq("EXPIRED", at(actual,"trace","4","snapshot","currentState"));
 eq(null, at(actual,"trace","4","exception"));
 }
 @Test void job_000178_4() throws Exception {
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
 @Test void job_000180_0() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R04_CreditApproval\nnew\nevaluate\tNzUw\tMC4yNQ==\tNQ==\n");
 eq("APPROVED_TIER_1", at(actual,"trace","0","result","decision"));
 eq(4.5, at(actual,"trace","0","result","interestRate"));
 }
 @Test void job_000180_1() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R04_CreditApproval\nnew\nevaluate\tNzAw\tMC4z\tMw==\n");
 eq("APPROVED_TIER_2", at(actual,"trace","0","result","decision"));
 eq(6.5, at(actual,"trace","0","result","interestRate"));
 }
 @Test void job_000180_2() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R04_CreditApproval\nnew\nevaluate\tNjgw\tMC40\tNA==\n");
 eq("MANUAL_REVIEW", at(actual,"trace","0","result","decision"));
 eq(0, at(actual,"trace","0","result","interestRate"));
 }
 @Test void job_000180_3() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R04_CreditApproval\nnew\nevaluate\tNjAw\tMC4y\tMTA=\n");
 eq("REJECTED", at(actual,"trace","0","result","decision"));
 eq(0, at(actual,"trace","0","result","interestRate"));
 }
 @Test void job_000180_4() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R04_CreditApproval\nnew\nevaluate\tNzUw\tMC41\tMQ==\n");
 eq("REJECTED", at(actual,"trace","0","result","decision"));
 eq(0, at(actual,"trace","0","result","interestRate"));
 }
 @Test void job_000182_0() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R11_EcommerceCheckout\nnew\tMTA=\npreparePayment\tMQ==\tMTAuMA==\tZmFsc2U=\t~\n");
 eq(null, at(actual,"trace","0","exception"));
 eq("AWAITING_PAYMENT", at(actual,"trace","0","snapshot","state"));
 eq(10, at(actual,"trace","0","snapshot","stock"));
 eq("SUCCESS", at(actual,"trace","0","result","status"));
 eq(10.0, at(actual,"trace","0","result","finalPrice"));
 }
 @Test void job_000182_1() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R11_EcommerceCheckout\nnew\tMTA=\npreparePayment\tMA==\tMTAuMA==\tZmFsc2U=\t~\n");
 eq(null, at(actual,"trace","0","exception"));
 eq("CART", at(actual,"trace","0","snapshot","state"));
 eq(10, at(actual,"trace","0","snapshot","stock"));
 eq("INVALID_QUANTITY", at(actual,"trace","0","result","status"));
 eq(0.0, at(actual,"trace","0","result","finalPrice"));
 }
 @Test void job_000182_2() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R11_EcommerceCheckout\nnew\tNDk=\npreparePayment\tNTA=\tMTAuMA==\tZmFsc2U=\t~\n");
 eq(null, at(actual,"trace","0","exception"));
 eq("CART", at(actual,"trace","0","snapshot","state"));
 eq(49, at(actual,"trace","0","snapshot","stock"));
 eq("OUT_OF_STOCK", at(actual,"trace","0","result","status"));
 eq(0.0, at(actual,"trace","0","result","finalPrice"));
 }
 @Test void job_000183_0() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R12_FlightReservation\nnew\tNQ==\nbook\tMQ==\tRUNPTk9NWQ==\tZmFsc2U=\tMTA=\n");
 eq(null, at(actual,"trace","0","exception"));
 eq("CONFIRMED", at(actual,"trace","0","snapshot","status"));
 eq(4, at(actual,"trace","0","snapshot","availableSeats"));
 eq("SUCCESS", at(actual,"trace","0","result","outcome"));
 eq(200.0, at(actual,"trace","0","result","chargedPrice"));
 }
 @Test void job_000183_1() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R12_FlightReservation\nnew\tNQ==\nbook\tNg==\tRUNPTk9NWQ==\tZmFsc2U=\tMTA=\n");
 eq(null, at(actual,"trace","0","exception"));
 eq("HOLD", at(actual,"trace","0","snapshot","status"));
 eq(5, at(actual,"trace","0","snapshot","availableSeats"));
 eq("FLIGHT_FULL", at(actual,"trace","0","result","outcome"));
 eq(0.0, at(actual,"trace","0","result","chargedPrice"));
 }
 @Test void job_000185_0() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R06_InsurancePremium\nnew\nassessRisk\tMzA=\tMTAw\tZmFsc2U=\tdHJ1ZQ==\n");
 eq("DECLINED", at(actual,"trace","0","result","category"));
 eq(0, at(actual,"trace","0","result","surchargePercent"));
 }
 @Test void job_000185_1() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R06_InsurancePremium\nnew\nassessRisk\tMjA=\tMjUw\tZmFsc2U=\tZmFsc2U=\n");
 eq("HIGH", at(actual,"trace","0","result","category"));
 eq(50, at(actual,"trace","0","result","surchargePercent"));
 }
 @Test void job_000185_2() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R06_InsurancePremium\nnew\nassessRisk\tMjA=\tMTUw\tZmFsc2U=\tZmFsc2U=\n");
 eq("MODERATE", at(actual,"trace","0","result","category"));
 eq(20, at(actual,"trace","0","result","surchargePercent"));
 }
 @Test void job_000185_3() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R06_InsurancePremium\nnew\nassessRisk\tNDA=\tMTUw\tdHJ1ZQ==\tZmFsc2U=\n");
 eq("MODERATE", at(actual,"trace","0","result","category"));
 eq(25, at(actual,"trace","0","result","surchargePercent"));
 }
 @Test void job_000185_4() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R06_InsurancePremium\nnew\nassessRisk\tNDA=\tMTUw\tZmFsc2U=\tZmFsc2U=\n");
 eq("STANDARD", at(actual,"trace","0","result","category"));
 eq(0, at(actual,"trace","0","result","surchargePercent"));
 }
 @Test void job_000202_0() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R03_PhoneValidation\nnew\nvalidatePhoneNumber\tMTIzNDU2Nzg5\n");
 eq("IllegalArgumentException", at(actual,"trace","0","exception"));
 }
 @Test void job_000202_1() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R03_PhoneValidation\nnew\nvalidatePhoneNumber\tMTIzNDU2Nzg5MA==\n");
 eq(null, at(actual,"trace","0","exception"));
 }
 @Test void job_000202_2() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R03_PhoneValidation\nnew\nvalidatePhoneNumber\tMTIzNDU2Nzg5MDE=\n");
 eq(null, at(actual,"trace","0","exception"));
 }
 @Test void job_000202_3() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R03_PhoneValidation\nnew\nvalidatePhoneNumber\tMTIzNDU2Nzg5MDEy\n");
 eq("IllegalArgumentException", at(actual,"trace","0","exception"));
 }
 @Test void job_000202_4() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R03_PhoneValidation\nnew\nvalidatePhoneNumber\t~\n");
 eq("IllegalArgumentException", at(actual,"trace","0","exception"));
 }
 @Test void job_000202_5() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R03_PhoneValidation\nnew\nvalidatePhoneNumber\tYWJjZGVmZ2hpag==\n");
 eq("IllegalArgumentException", at(actual,"trace","0","exception"));
 }
 @Test void job_000204_0() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R01_Pagination\nnew\nresolvePagination\tMA==\tMQ==\n");
 eq(null, at(actual,"trace","0","exception"));
 }
 @Test void job_000204_1() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R01_Pagination\nnew\nresolvePagination\tMA==\tMTAw\n");
 eq(null, at(actual,"trace","0","exception"));
 }
 @Test void job_000204_2() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R01_Pagination\nnew\nresolvePagination\tLTE=\tMjA=\n");
 eq("IllegalArgumentException", at(actual,"trace","0","exception"));
 }
 @Test void job_000204_3() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R01_Pagination\nnew\nresolvePagination\tMA==\tMA==\n");
 eq("IllegalArgumentException", at(actual,"trace","0","exception"));
 }
 @Test void job_000204_4() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R01_Pagination\nnew\nresolvePagination\tMA==\tMTAx\n");
 eq("IllegalArgumentException", at(actual,"trace","0","exception"));
 }
 @Test void job_000207_0() throws Exception {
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
 @Test void job_000207_1() throws Exception {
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
 @Test void job_000207_2() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R08_AccountLockout\nnew\nhandleEvent\tUkVRVUlSRV9SRVNFVA==\nhandleEvent\tUkVTRVRfU1VDQ0VTUw==\n");
 eq("PASSWORD_RESET_REQUIRED", at(actual,"trace","0","snapshot","currentState"));
 eq(0, at(actual,"trace","0","snapshot","consecutiveFailedAttempts"));
 eq(null, at(actual,"trace","0","exception"));
 eq("ACTIVE", at(actual,"trace","1","snapshot","currentState"));
 eq(0, at(actual,"trace","1","snapshot","consecutiveFailedAttempts"));
 eq(null, at(actual,"trace","1","exception"));
 }
 @Test void job_000212_0() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R07_OrderLifecycle\nnew\tQ1JFQVRFRA==\nhandleEvent\tUEFZ\nhandleEvent\tRlVMRklMTA==\n");
 eq("PAID", at(actual,"trace","0","snapshot","currentState"));
 eq(null, at(actual,"trace","0","exception"));
 eq("FULFILLED", at(actual,"trace","1","snapshot","currentState"));
 eq(null, at(actual,"trace","1","exception"));
 }
 @Test void job_000212_1() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R07_OrderLifecycle\nnew\tQ1JFQVRFRA==\nhandleEvent\tQ0FOQ0VM\n");
 eq("CANCELLED", at(actual,"trace","0","snapshot","currentState"));
 eq(null, at(actual,"trace","0","exception"));
 }
 @Test void job_000212_2() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R07_OrderLifecycle\nnew\tQ1JFQVRFRA==\nhandleEvent\tUEFZ\nhandleEvent\tQ0FOQ0VM\n");
 eq("PAID", at(actual,"trace","0","snapshot","currentState"));
 eq(null, at(actual,"trace","0","exception"));
 eq("REFUNDED", at(actual,"trace","1","snapshot","currentState"));
 eq(null, at(actual,"trace","1","exception"));
 }
 @Test void job_000212_3() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R07_OrderLifecycle\nnew\tQ1JFQVRFRA==\nhandleEvent\tRlVMRklMTA==\n");
 eq("CREATED", at(actual,"trace","0","snapshot","currentState"));
 eq("IllegalStateException", at(actual,"trace","0","exception"));
 }
 @Test void job_000212_4() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R07_OrderLifecycle\nnew\tQ1JFQVRFRA==\nhandleEvent\tQ0FOQ0VM\nhandleEvent\tUEFZ\n");
 eq("CANCELLED", at(actual,"trace","0","snapshot","currentState"));
 eq(null, at(actual,"trace","0","exception"));
 eq("CANCELLED", at(actual,"trace","1","snapshot","currentState"));
 eq("IllegalStateException", at(actual,"trace","1","exception"));
 }
 @Test void job_000214_0() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R12_FlightReservation\nnew\tMTA=\nbook\tMQ==\tRUNPTk9NWQ==\tZmFsc2U=\tMA==\n");
 eq(null, at(actual,"trace","0","exception"));
 eq("CONFIRMED", at(actual,"trace","0","snapshot","status"));
 eq(9, at(actual,"trace","0","snapshot","availableSeats"));
 eq("SUCCESS", at(actual,"trace","0","result","outcome"));
 eq(200.0, at(actual,"trace","0","result","chargedPrice"));
 }
 @Test void job_000214_1() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R12_FlightReservation\nnew\tMTA=\nbook\tOQ==\tRUNPTk9NWQ==\tZmFsc2U=\tMA==\n");
 eq(null, at(actual,"trace","0","exception"));
 eq("CONFIRMED", at(actual,"trace","0","snapshot","status"));
 eq(1, at(actual,"trace","0","snapshot","availableSeats"));
 eq("SUCCESS", at(actual,"trace","0","result","outcome"));
 eq(1800.0, at(actual,"trace","0","result","chargedPrice"));
 }
 @Test void job_000214_2() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R12_FlightReservation\nnew\tNA==\nbook\tNQ==\tRUNPTk9NWQ==\tZmFsc2U=\tMA==\n");
 eq(null, at(actual,"trace","0","exception"));
 eq("HOLD", at(actual,"trace","0","snapshot","status"));
 eq(4, at(actual,"trace","0","snapshot","availableSeats"));
 eq("FLIGHT_FULL", at(actual,"trace","0","result","outcome"));
 eq(0.0, at(actual,"trace","0","result","chargedPrice"));
 }
 @Test void job_000214_3() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R12_FlightReservation\nnew\tMTA=\nbook\tMQ==\tRUNPTk9NWQ==\tZmFsc2U=\tMA==\ncancel\tNw==\tMQ==\n");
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
 @Test void job_000214_4() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R12_FlightReservation\nnew\tMTA=\nbook\tMQ==\tRUNPTk9NWQ==\tZmFsc2U=\tMA==\ncancel\tNg==\tMQ==\n");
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
 @Test void job_000217_0() throws Exception {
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
 @Test void job_000217_1() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R10_ATMWithdrawal\nnew\tNjAw\tNjAw\nenterPin\tMTIzNA==\tMTIzNA==\nrequestWithdrawal\tNTAw\n");
 eq(null, at(actual,"trace","0","exception"));
 eq("PIN_VERIFIED", at(actual,"trace","0","snapshot","cardState"));
 eq(0, at(actual,"trace","0","snapshot","pinAttempts"));
 eq(600, at(actual,"trace","0","snapshot","balance"));
 eq(600, at(actual,"trace","0","snapshot","dailyLimitRemaining"));
 eq(null, at(actual,"trace","0","result","status"));
 eq(0, at(actual,"trace","0","result","dispensedAmount") == null ? 0 : at(actual,"trace","0","result","dispensedAmount"));
 eq(null, at(actual,"trace","1","exception"));
 eq("PIN_VERIFIED", at(actual,"trace","1","snapshot","cardState"));
 eq(0, at(actual,"trace","1","snapshot","pinAttempts"));
 eq(100, at(actual,"trace","1","snapshot","balance"));
 eq(100, at(actual,"trace","1","snapshot","dailyLimitRemaining"));
 eq("SUCCESS", at(actual,"trace","1","result","status"));
 eq(500, at(actual,"trace","1","result","dispensedAmount") == null ? 0 : at(actual,"trace","1","result","dispensedAmount"));
 }
 @Test void job_000217_2() throws Exception {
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
 @Test void job_000217_3() throws Exception {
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
 @Test void job_000220_0() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R09_SubscriptionLifecycle\nnew\tVFJJQUw=\nhandleEvent\tVVBHUkFERQ==\n");
 eq("ACTIVE", at(actual,"trace","0","snapshot","currentState"));
 eq(null, at(actual,"trace","0","exception"));
 }
 @Test void job_000220_1() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R09_SubscriptionLifecycle\nnew\tVFJJQUw=\nhandleEvent\tVVBHUkFERQ==\nhandleEvent\tUEFZTUVOVF9GQUlMUw==\nhandleEvent\tUEFZTUVOVF9SRUNPVkVSUw==\n");
 eq("ACTIVE", at(actual,"trace","0","snapshot","currentState"));
 eq(null, at(actual,"trace","0","exception"));
 eq("PAST_DUE", at(actual,"trace","1","snapshot","currentState"));
 eq(null, at(actual,"trace","1","exception"));
 eq("ACTIVE", at(actual,"trace","2","snapshot","currentState"));
 eq(null, at(actual,"trace","2","exception"));
 }
 @Test void job_000220_2() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R09_SubscriptionLifecycle\nnew\tVFJJQUw=\nhandleEvent\tVVBHUkFERQ==\nhandleEvent\tVVNFUl9DQU5DRUw=\nhandleEvent\tUkVBQ1RJVkFURQ==\n");
 eq("ACTIVE", at(actual,"trace","0","snapshot","currentState"));
 eq(null, at(actual,"trace","0","exception"));
 eq("CANCELED", at(actual,"trace","1","snapshot","currentState"));
 eq(null, at(actual,"trace","1","exception"));
 eq("ACTIVE", at(actual,"trace","2","snapshot","currentState"));
 eq(null, at(actual,"trace","2","exception"));
 }
 @Test void job_000220_3() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R09_SubscriptionLifecycle\nnew\tVFJJQUw=\nhandleEvent\tQ1lDTEVfRU5E\n");
 eq("EXPIRED", at(actual,"trace","0","snapshot","currentState"));
 eq(null, at(actual,"trace","0","exception"));
 }
 @Test void job_000220_4() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R09_SubscriptionLifecycle\nnew\tVFJJQUw=\nhandleEvent\tUEFZTUVOVF9GQUlMUw==\n");
 eq("TRIAL", at(actual,"trace","0","snapshot","currentState"));
 eq("IllegalStateException", at(actual,"trace","0","exception"));
 }
 @Test void job_000227_0() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R06_InsurancePremium\nnew\nassessRisk\tMzA=\tMTAw\tZmFsc2U=\tdHJ1ZQ==\n");
 eq("DECLINED", at(actual,"trace","0","result","category"));
 eq(0, at(actual,"trace","0","result","surchargePercent"));
 }
 @Test void job_000227_1() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R06_InsurancePremium\nnew\nassessRisk\tMjA=\tMjUw\tZmFsc2U=\tZmFsc2U=\n");
 eq("HIGH", at(actual,"trace","0","result","category"));
 eq(50, at(actual,"trace","0","result","surchargePercent"));
 }
 @Test void job_000227_2() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R06_InsurancePremium\nnew\nassessRisk\tMjA=\tMTUw\tZmFsc2U=\tZmFsc2U=\n");
 eq("MODERATE", at(actual,"trace","0","result","category"));
 eq(20, at(actual,"trace","0","result","surchargePercent"));
 }
 @Test void job_000227_3() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R06_InsurancePremium\nnew\nassessRisk\tNDA=\tMTUw\tdHJ1ZQ==\tZmFsc2U=\n");
 eq("MODERATE", at(actual,"trace","0","result","category"));
 eq(25, at(actual,"trace","0","result","surchargePercent"));
 }
 @Test void job_000227_4() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R06_InsurancePremium\nnew\nassessRisk\tNDA=\tMTUw\tZmFsc2U=\tZmFsc2U=\n");
 eq("STANDARD", at(actual,"trace","0","result","category"));
 eq(0, at(actual,"trace","0","result","surchargePercent"));
 }
 @Test void job_000228_0() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R09_SubscriptionLifecycle\nnew\tVFJJQUw=\nhandleEvent\tVVBHUkFERQ==\nhandleEvent\tUEFZTUVOVF9GQUlMUw==\nhandleEvent\tUEFZTUVOVF9SRUNPVkVSUw==\n");
 eq("ACTIVE", at(actual,"trace","0","snapshot","currentState"));
 eq(null, at(actual,"trace","0","exception"));
 eq("PAST_DUE", at(actual,"trace","1","snapshot","currentState"));
 eq(null, at(actual,"trace","1","exception"));
 eq("ACTIVE", at(actual,"trace","2","snapshot","currentState"));
 eq(null, at(actual,"trace","2","exception"));
 }
 @Test void job_000228_2() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R09_SubscriptionLifecycle\nnew\tVFJJQUw=\nhandleEvent\tVVBHUkFERQ==\nhandleEvent\tVVNFUl9DQU5DRUw=\nhandleEvent\tUkVBQ1RJVkFURQ==\n");
 eq("ACTIVE", at(actual,"trace","0","snapshot","currentState"));
 eq(null, at(actual,"trace","0","exception"));
 eq("CANCELED", at(actual,"trace","1","snapshot","currentState"));
 eq(null, at(actual,"trace","1","exception"));
 eq("ACTIVE", at(actual,"trace","2","snapshot","currentState"));
 eq(null, at(actual,"trace","2","exception"));
 }
 @Test void job_000228_3() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R09_SubscriptionLifecycle\nnew\tVFJJQUw=\nhandleEvent\tVVBHUkFERQ==\nhandleEvent\tUEFZTUVOVF9GQUlMUw==\nhandleEvent\tR1JBQ0VfRVhDRUVERUQ=\n");
 eq("ACTIVE", at(actual,"trace","0","snapshot","currentState"));
 eq(null, at(actual,"trace","0","exception"));
 eq("PAST_DUE", at(actual,"trace","1","snapshot","currentState"));
 eq(null, at(actual,"trace","1","exception"));
 eq("EXPIRED", at(actual,"trace","2","snapshot","currentState"));
 eq(null, at(actual,"trace","2","exception"));
 }
 @Test void job_000230_0() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R04_CreditApproval\nnew\nevaluate\tNzUw\tMC4z\tNQ==\n");
 eq("APPROVED_TIER_1", at(actual,"trace","0","result","decision"));
 eq(4.5, at(actual,"trace","0","result","interestRate"));
 }
 @Test void job_000230_1() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R04_CreditApproval\nnew\nevaluate\tNzAw\tMC4z\tMw==\n");
 eq("APPROVED_TIER_2", at(actual,"trace","0","result","decision"));
 eq(6.5, at(actual,"trace","0","result","interestRate"));
 }
 @Test void job_000230_2() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R04_CreditApproval\nnew\nevaluate\tNzAw\tMC40\tNA==\n");
 eq("MANUAL_REVIEW", at(actual,"trace","0","result","decision"));
 eq(0, at(actual,"trace","0","result","interestRate"));
 }
 @Test void job_000230_3() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R04_CreditApproval\nnew\nevaluate\tNjAw\tMC4y\tMTA=\n");
 eq("REJECTED", at(actual,"trace","0","result","decision"));
 eq(0, at(actual,"trace","0","result","interestRate"));
 }
 @Test void job_000230_4() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R04_CreditApproval\nnew\nevaluate\tNzUw\tMC41\tMTA=\n");
 eq("REJECTED", at(actual,"trace","0","result","decision"));
 eq(0, at(actual,"trace","0","result","interestRate"));
 }
 @Test void job_000231_0() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R01_Pagination\nnew\nresolvePagination\tMA==\tMjA=\n");
 eq(null, at(actual,"trace","0","exception"));
 }
 @Test void job_000231_1() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R01_Pagination\nnew\nresolvePagination\tLTE=\tMjA=\n");
 eq("IllegalArgumentException", at(actual,"trace","0","exception"));
 }
 @Test void job_000231_2() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R01_Pagination\nnew\nresolvePagination\tMA==\tMQ==\n");
 eq(null, at(actual,"trace","0","exception"));
 }
 @Test void job_000231_3() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R01_Pagination\nnew\nresolvePagination\tMA==\tMA==\n");
 eq("IllegalArgumentException", at(actual,"trace","0","exception"));
 }
 @Test void job_000231_4() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R01_Pagination\nnew\nresolvePagination\tMA==\tMTAw\n");
 eq(null, at(actual,"trace","0","exception"));
 }
 @Test void job_000231_5() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R01_Pagination\nnew\nresolvePagination\tMA==\tMTAx\n");
 eq("IllegalArgumentException", at(actual,"trace","0","exception"));
 }
 @Test void job_000235_0() throws Exception {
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
 @Test void job_000235_1() throws Exception {
 Object actual = StructuredTestBridge.runProtocol("R10_ATMWithdrawal\nnew\tNjAw\tNjAw\nenterPin\tMTIzNA==\tMTIzNA==\nrequestWithdrawal\tNTAw\n");
 eq(null, at(actual,"trace","0","exception"));
 eq("PIN_VERIFIED", at(actual,"trace","0","snapshot","cardState"));
 eq(0, at(actual,"trace","0","snapshot","pinAttempts"));
 eq(600, at(actual,"trace","0","snapshot","balance"));
 eq(600, at(actual,"trace","0","snapshot","dailyLimitRemaining"));
 eq(null, at(actual,"trace","0","result","status"));
 eq(0, at(actual,"trace","0","result","dispensedAmount") == null ? 0 : at(actual,"trace","0","result","dispensedAmount"));
 eq(null, at(actual,"trace","1","exception"));
 eq("PIN_VERIFIED", at(actual,"trace","1","snapshot","cardState"));
 eq(0, at(actual,"trace","1","snapshot","pinAttempts"));
 eq(100, at(actual,"trace","1","snapshot","balance"));
 eq(100, at(actual,"trace","1","snapshot","dailyLimitRemaining"));
 eq("SUCCESS", at(actual,"trace","1","result","status"));
 eq(500, at(actual,"trace","1","result","dispensedAmount") == null ? 0 : at(actual,"trace","1","result","dispensedAmount"));
 }
 @Test void job_000235_2() throws Exception {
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
}
