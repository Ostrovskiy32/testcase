package ru.tastecase.okvedgame.adapters.parser;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import ru.tastecase.okvedgame.domain.OkvedEntry;

import java.util.ArrayList;
import java.util.List;

import static ru.tastecase.okvedgame.infra.util.Digits.digitsOnly;

/**
 * Parses okved.json hierarchical tree and flattens into list of match candidates.
 * Expected schema:
 * root: array
 * node: { "code": "...", "name": "...", optional "items": [node...] }
 * Entries with codeDigits empty (like "Раздел A") are ignored as candidates.
 */
public final class OkvedTreeParserJackson {

    private final ObjectMapper objectMapper = new ObjectMapper();

    public List<OkvedEntry> parseAndFlatten(String json) {
        try {
            JsonNode root = objectMapper.readTree(json);
            if (!root.isArray()) {
                throw new IllegalStateException("okved.json root must be an array");
            }
            List<OkvedEntry> out = new ArrayList<>();
            for (JsonNode jsonNode : root) {
                walk(jsonNode, out);
            }
            if (out.isEmpty()) {
                throw new IllegalStateException("no entries parsed");
            }
            return out;
        } catch (Exception e) {
            throw new IllegalStateException("parse error: " + e.getMessage(), e);
        }
    }

    private static void  walk(JsonNode node, List<OkvedEntry> out) {
        if (node == null || !node.isObject()) {
            return;
        }
        String code = text(node, "code");
        String name = text(node, "name");

        if (code != null && name != null) {
            String codeDigits = digitsOnly(code);
            if (!codeDigits.isEmpty()) {
                out.add(new OkvedEntry(code, codeDigits, name));
            }
        }

        JsonNode items = node.get("items");
        if (items != null && items.isArray()) {
            for (JsonNode item : items) {
                walk(item, out);
            }
        }
    }

    private static String text(JsonNode node, String code) {
        JsonNode v = node.get(code);
        if (v == null || !v.isValueNode()) {
            return null;
        }
        String str = v.asText();
        return (str == null || str.isBlank()) ? null : str;
    }
}
