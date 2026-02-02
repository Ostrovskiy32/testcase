package ru.tastecase.okvedgame.adapters.github;

import ru.tastecase.okvedgame.adapters.parser.OkvedTreeParserJackson;
import ru.tastecase.okvedgame.domain.OkvedEntry;
import ru.tastecase.okvedgame.infra.https.SimpleHttpClient;
import ru.tastecase.okvedgame.ports.OkvedCatalogProvider;

import java.net.URI;
import java.util.List;

/**
 * Loads okved.json from GitHub via HTTPS raw URL.
 */
public final class GithubRawOkvedCatalogProvider implements OkvedCatalogProvider {

    private final URI uri;
    private final SimpleHttpClient http;
    private final OkvedTreeParserJackson parser;

    public GithubRawOkvedCatalogProvider(URI uri, SimpleHttpClient http, OkvedTreeParserJackson parser) {
        this.uri = uri;
        this.http = http;
        this.parser = parser;
    }

    @Override
    public List<OkvedEntry> loadCatalog() {
        String json = http.get(uri);
        return parser.parseAndFlatten(json);
    }
}
