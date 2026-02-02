package ru.tastecase.okvedgame.infra.util;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class PhoneNormalizerTest {

    @Test
    void normalize_from8() {
        var p = new PhoneNormalizer().normalizeRuMobile("8 (999) 123-45-67");
        assertEquals("+79991234567", p.e164());
        assertEquals("79991234567", p.digits11());
    }

    @Test
    void normalize_fromPlus7() {
        var p = new PhoneNormalizer().normalizeRuMobile("+7 999 123 45 67");
        assertEquals("+79991234567", p.e164());
    }

    @Test
    void normalize_from10digits() {
        var p = new PhoneNormalizer().normalizeRuMobile("9991234567");
        assertEquals("+79991234567", p.e164());
    }

    @Test
    void reject_notMobile() {
        assertThrows(IllegalArgumentException.class,
                () -> new PhoneNormalizer().normalizeRuMobile("+7 812 000 00 00"));
    }
}
