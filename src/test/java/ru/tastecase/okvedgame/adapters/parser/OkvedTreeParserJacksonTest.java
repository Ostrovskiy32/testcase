package ru.tastecase.okvedgame.adapters.parser;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class OkvedTreeParserJacksonTest {

    @Test
    void parsesTreeAndFlattens() {
        String json = """
        [
          {"code":"Раздел A","name":"Agriculture","items":[
            {"code":"01.11.15","name":"Wheat"},
            {"code":"01.12","name":"Rice"}
          ]},
          {"code":"62.01","name":"Software development"}
        ]
        """;

        var entries = new OkvedTreeParserJackson().parseAndFlatten(json);

        // "Раздел A" -> digits empty -> should NOT be included
        assertTrue(entries.stream().noneMatch(e -> e.codeOriginal().equals("Раздел A")));

        assertTrue(entries.stream().anyMatch(e -> e.codeOriginal().equals("01.11.15") && e.codeDigits().equals("011115")));
        assertTrue(entries.stream().anyMatch(e -> e.codeOriginal().equals("62.01") && e.codeDigits().equals("6201")));
    }
}
