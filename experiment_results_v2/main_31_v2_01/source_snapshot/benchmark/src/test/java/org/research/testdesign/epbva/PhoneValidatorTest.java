package org.research.testdesign.epbva;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PhoneValidatorTest {
    private final PhoneValidator validator = new PhoneValidator();

    @Test
    void testValidPhoneNumbers() {
        assertDoesNotThrow(() -> validator.validatePhoneNumber("0987654321")); // 10 digits
        assertDoesNotThrow(() -> validator.validatePhoneNumber("09876543210")); // 11 digits
    }

    @Test
    void testInvalidNullOrBlank() {
        assertThrows(IllegalArgumentException.class, () -> validator.validatePhoneNumber(null));
        assertThrows(IllegalArgumentException.class, () -> validator.validatePhoneNumber("   "));
    }

    @Test
    void testInvalidNonDigits() {
        assertThrows(IllegalArgumentException.class, () -> validator.validatePhoneNumber("098765432A"));
    }

    @Test
    void testInvalidLength() {
        assertThrows(IllegalArgumentException.class, () -> validator.validatePhoneNumber("123456789")); // 9 digits
        assertThrows(IllegalArgumentException.class, () -> validator.validatePhoneNumber("123456789012")); // 12 digits
    }
}
