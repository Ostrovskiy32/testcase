package ru.tastecase.okvedgame.domain;
/**
 * Matching result: chosen OKVED + match length + strategy.
 */
public record Match(OkvedEntry entry, int matchLength, String strategy) {
}
