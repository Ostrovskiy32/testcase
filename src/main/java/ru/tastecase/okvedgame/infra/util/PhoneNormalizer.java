package ru.tastecase.okvedgame.infra.util;

import ru.tastecase.okvedgame.domain.Phone;

/**
 * Normalizes input to RU mobile in strict E.164 format: +79XXXXXXXXX
 *
 * <p>Accepted input examples:
 * <ul>
 *   <li>8 999 123 45 67 -> +79991234567</li>
 *   <li>+7(999)123-45-67 -> +79991234567</li>
 *   <li>9991234567 -> +79991234567</li>
 * </ul>
 */
public final class PhoneNormalizer {

    public Phone normalizeRuMobile(String input) {
        String rawDigits = Digits.digitsOnly(input);
        if (rawDigits.isEmpty()) {
            throw new IllegalArgumentException("no digits found");
        }

        String digits11 = toRuDigits11(rawDigits);          // 7XXXXXXXXXX
        validateRuMobile(digits11);                         // must start with 79
        String e164 = "+" + digits11;                       // +7XXXXXXXXXX, but due to validation it is +79XXXXXXXXX

        return new Phone(e164, digits11);
    }

    /**
     * Converts any supported RU mobile representations to 11 digits in form 7XXXXXXXXXX.
     */
    private static String toRuDigits11(String rawDigits) {
        if (rawDigits.length() == 11 && rawDigits.charAt(0) == '8') {
            return "7" + rawDigits.substring(1);
        }
        if (rawDigits.length() == 11 && rawDigits.charAt(0) == '7') {
            return rawDigits;
        }
        if (rawDigits.length() == 10 && rawDigits.charAt(0) == '9') {
            return "7" + rawDigits;
        }
        throw new IllegalArgumentException(
                "cannot normalize to RU 11-digit format (got " + rawDigits.length() + " digits)"
        );
    }

    /**
     * RU mobile numbers must start with 79XXXXXXXXX after normalization to 11 digits.
     */
    private static void validateRuMobile(String digits11) {
        if (!digits11.startsWith("79")) {
            throw new IllegalArgumentException(
                    "not a RU mobile (expected 79XXX, got " + digits11.substring(0, 2) + "XXX)"
            );
        }
    }
}
