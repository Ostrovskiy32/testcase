package ru.tastecase.okvedgame.ports;

import ru.tastecase.okvedgame.domain.OkvedEntry;

import java.util.List;

/**
 * Port: provides OKVED catalog (source could be GitHub HTTPS, local file, cache, etc.).
 */

public interface OkvedCatalogProvider {
    List<OkvedEntry> loadCatalog();
}
