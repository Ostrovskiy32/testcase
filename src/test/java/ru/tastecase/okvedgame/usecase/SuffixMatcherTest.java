package ru.tastecase.okvedgame.usecase;

import ru.tastecase.okvedgame.domain.OkvedEntry;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class SuffixMatcherTest {

    @Test
    void bestSuffixWins() {
        var entries = List.of(
                new OkvedEntry("01.11", "0111", "A"),
                new OkvedEntry("11.15", "1115", "B"),
                new OkvedEntry("15", "15", "C")
        );

        var m = new SuffixMatcher().bestMatchOrFallback("79990111115", entries);

        assertEquals("1115", m.entry().codeDigits());
        assertEquals(4, m.matchLength());
        assertEquals("suffix-max", m.strategy());
    }

    @Test
    void fallbackWhenNoMatch() {
        var entries = List.of(
                new OkvedEntry("01.11", "0111", "A"),
                new OkvedEntry("11.15", "1115", "B")
        );

        var m = new SuffixMatcher().bestMatchOrFallback("79990000000", entries);

        assertEquals(0, m.matchLength());
        assertEquals("fallback-hash", m.strategy());
        assertNotNull(m.entry());
    }
}
