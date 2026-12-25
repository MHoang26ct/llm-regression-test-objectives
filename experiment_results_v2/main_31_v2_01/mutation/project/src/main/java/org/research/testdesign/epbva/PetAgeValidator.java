package org.research.testdesign.epbva;

import java.time.LocalDate;
import java.time.Period;

public class PetAgeValidator {
    public static final int MAX_LIFESPAN_YEARS = 30;

    public void validateBirthDate(LocalDate birthDate, LocalDate referenceDate) {
        if (birthDate == null) {
            throw new IllegalArgumentException("Birth date must not be null");
        }
        if (referenceDate == null) {
            referenceDate = LocalDate.now();
        }
        if (birthDate.isAfter(referenceDate)) {
            throw new IllegalArgumentException("Birth date cannot be in the future");
        }
        int age = Period.between(birthDate, referenceDate).getYears();
        if (age > MAX_LIFESPAN_YEARS) {
            throw new IllegalArgumentException("Pet age exceeds maximum allowable lifespan of 30 years (age: " + age + ")");
        }
    }
}
