package ru.tastecase.okvedgame.domain;

public record Phone(String e164, String digits11) {
    /**
     * Phone in strict format
     * @param e164: +79XXXXXXXXX
     * @param digits11: 79XXXXXXXXX
     */

    public Phone {
        if (e164 == null || !e164.matches("\\+7\\d{10}")) {
            throw new IllegalArgumentException("Invalid E.164 RU mobile: " + e164);
        }
        if (digits11 == null || !digits11.matches("79\\d{9}")) {
            throw new IllegalArgumentException("Invalid digits11: " + digits11);
        }
    }
}
