package ru.tastecase.okvedgame.domain;

/**
 * OKVED entry used suffix matching
 * @param codeOriginal: "01.11.15"
 * @param codeDigits: "011115"
 * @param name: name
 */
public record OkvedEntry(String codeOriginal, String codeDigits, String name) {
}
