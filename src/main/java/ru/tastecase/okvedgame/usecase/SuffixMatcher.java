package ru.tastecase.okvedgame.usecase;

import ru.tastecase.okvedgame.domain.Match;
import ru.tastecase.okvedgame.domain.OkvedEntry;

import java.util.List;

/**
 * - normalize phone -> digits11 (11 digits)
 * - for each OKVED entry use digits-only code
 * - choose entry with maximum suffix match (phone endsWith(codeDigits))
 * - if none -> deterministic fallback
 */

public final class SuffixMatcher {
    public Match bestMatchOrFallback(String phoneDigits11, List<OkvedEntry> entries) {
        if (phoneDigits11 == null || phoneDigits11.length() != 11) {
            throw new IllegalArgumentException("expected 11 digits, got: " + phoneDigits11);
        }
        if (entries == null || entries.isEmpty()) {
            throw new IllegalArgumentException("entries is Empty");
        }
        OkvedEntry best = null;
        int bestLen = -1;

        for (OkvedEntry entry : entries) {
            String cd = entry.codeDigits();
            if (cd == null || cd.isEmpty()) {
                continue;
            }
            if (cd.length() > phoneDigits11.length()) {
                continue;
            }
            if (phoneDigits11.endsWith(cd) && cd.length() > bestLen) {
                best = entry;
                bestLen = cd.length();
            }
        }
        if (best != null) {
            return new Match(best, bestLen, "suffix-max");
        }
        int idx = Math.floorMod(phoneDigits11.hashCode(), entries.size());
        return new Match(entries.get(idx), 0, "fallback-hash");
    }
}
