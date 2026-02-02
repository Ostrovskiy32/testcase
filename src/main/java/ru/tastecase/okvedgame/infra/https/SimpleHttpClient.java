package ru.tastecase.okvedgame.infra.https;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;

/**
 * HTTPS client with redirects
 */
public final class SimpleHttpClient {
    private final HttpClient client = HttpClient.newBuilder()
            .followRedirects(HttpClient.Redirect.NORMAL)
            .connectTimeout(Duration.ofSeconds(10))
            .build();

    public String get(URI uri) {
        try {
            HttpRequest request = HttpRequest.newBuilder(uri)
                    .timeout(Duration.ofSeconds(20))
                    .header("Accept", "application/json")
                    .header("User-Agent", "okved-phone-game/1.0")
                    .GET()
                    .build();

            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

            if (response.statusCode() != 200) {
                throw new IllegalStateException("HTTP " + response.statusCode() + " for " + uri);
            }

            String body = response.body();
            if (body == null || body.isBlank()) {
                throw new IllegalStateException("empty response for " + uri);
            }

            String trimmed = body.stripLeading();
            if (!trimmed.startsWith("[")) {
                throw new IllegalStateException("unexpected content (expected JSON array) for " + uri);
            }

            return body;
        } catch (Exception e) {
            throw new IllegalStateException("HTTP GET failed: " + e.getMessage(), e);
        }
    }
}

