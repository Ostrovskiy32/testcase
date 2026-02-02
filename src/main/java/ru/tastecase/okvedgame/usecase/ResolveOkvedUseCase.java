package ru.tastecase.okvedgame.usecase;

import ru.tastecase.okvedgame.domain.Match;
import ru.tastecase.okvedgame.domain.OkvedEntry;
import ru.tastecase.okvedgame.domain.Phone;
import ru.tastecase.okvedgame.ports.OkvedCatalogProvider;

import java.util.ArrayList;
import java.util.Comparator;

/**
 * load catalog -> apply matching to phone.
 */
public final class ResolveOkvedUseCase {
    private final OkvedCatalogProvider provider;
    private final SuffixMatcher matcher;

    public ResolveOkvedUseCase(OkvedCatalogProvider provider, SuffixMatcher matcher) {
        this.provider = provider;
        this.matcher = matcher;
    }
    public Match resolve(Phone phone) {
        var catalog = new ArrayList<>(provider.loadCatalog());
        catalog.sort(
                Comparator.comparing(OkvedEntry::codeDigits)
                .thenComparing(OkvedEntry::codeOriginal)
        );
        return matcher.bestMatchOrFallback(phone.digits11(), catalog);
    }
}
