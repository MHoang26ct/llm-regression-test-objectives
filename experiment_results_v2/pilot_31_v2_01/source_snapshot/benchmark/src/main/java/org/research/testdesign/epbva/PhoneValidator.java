package org.research.testdesign.epbva;

public class PhoneValidator {
    public static final int MIN_LENGTH = 10;
    public static final int MAX_LENGTH = 11;

    public void validatePhoneNumber(String phoneNumber) {
        if (phoneNumber == null || phoneNumber.isBlank()) {
            throw new IllegalArgumentException("Phone number must not be null or blank");
        }
        String clean = phoneNumber.trim();
        if (!clean.matches("\\d+")) {
            throw new IllegalArgumentException("Phone number must contain only numeric digits (rejected: " + clean + ")");
        }
        if (clean.length() < MIN_LENGTH || clean.length() > MAX_LENGTH) {
            throw new IllegalArgumentException("Phone number must be between 10 and 11 digits (length: " + clean.length() + ")");
        }
    }
}
