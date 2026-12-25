package org.research.testdesign.epbva;

import org.junit.jupiter.api.Test;
import java.time.LocalDate;
import static org.junit.jupiter.api.Assertions.*;

class PetAgeValidatorTest {
    private final PetAgeValidator validator = new PetAgeValidator();
    private final LocalDate today = LocalDate.of(2026, 11, 15);

    @Test
    void testValidBirthDate() {
        assertDoesNotThrow(() -> validator.validateBirthDate(today.minusYears(5), today));
        assertDoesNotThrow(() -> validator.validateBirthDate(today, today));
        assertDoesNotThrow(() -> validator.validateBirthDate(today.minusYears(30), today));
    }

    @Test
    void testNullBirthDate() {
        assertThrows(IllegalArgumentException.class, () -> validator.validateBirthDate(null, today));
    }

    @Test
    void testFutureBirthDate() {
        assertThrows(IllegalArgumentException.class, () -> validator.validateBirthDate(today.plusDays(1), today));
    }

    @Test
    void testAgeExceedingThirtyYears() {
        assertThrows(IllegalArgumentException.class, () -> validator.validateBirthDate(today.minusYears(31), today));
    }
}
