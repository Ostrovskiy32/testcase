package ru.tastecase.okvedgame.infra.util;

/**
 * keep digits only
 */
public class Digits {
    private Digits() {

    }

    public static  String digitsOnly(String s) {
        return s == null ? "" : s.replaceAll("\\D+", "");
    }
}
