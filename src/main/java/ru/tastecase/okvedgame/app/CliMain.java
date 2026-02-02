package ru.tastecase.okvedgame.app;

import ru.tastecase.okvedgame.adapters.github.GithubRawOkvedCatalogProvider;
import ru.tastecase.okvedgame.adapters.parser.OkvedTreeParserJackson;
import ru.tastecase.okvedgame.infra.https.SimpleHttpClient;
import ru.tastecase.okvedgame.infra.util.PhoneNormalizer;
import ru.tastecase.okvedgame.usecase.ResolveOkvedUseCase;
import ru.tastecase.okvedgame.usecase.SuffixMatcher;

import java.net.URI;

/**
 * entrypoint
 */
public final class CliMain {
    private static final URI OKVED_URI =
            URI.create("https://raw.githubusercontent.com/bergstar/testcase/master/okved.json");

    public static void main(String[] args) {
        if (args.length == 0) {
            System.err.println("Usage:");
            System.err.println(" PowerShell: mvn --% -q exec:java -Dexec.args=\"8 (999) 123-45-67\"");
            System.err.println(" CMD: mvn -q exec:java -Dexec.args=\"8 (999) 123-45-67\"");
            System.exit(2);
        }
        try {
            String input = String.join(" ", args);

            var phone = new PhoneNormalizer().normalizeRuMobile(input);

            var provider = new GithubRawOkvedCatalogProvider(
                    OKVED_URI,
                    new SimpleHttpClient(),
                    new OkvedTreeParserJackson()
            );

            var useCase = new ResolveOkvedUseCase(provider, new SuffixMatcher());
            var match = useCase.resolve(phone);

            System.out.println("normalized=" + phone.e164());
            System.out.println("okvedCode=" + match.entry().codeOriginal());
            System.out.println("OkvedName=" + match.entry().name());
            System.out.println("matchLength=" + match.matchLength());
            System.out.println("strategy=" + match.strategy());
        } catch (Exception e) {
            System.out.println("false");
            System.err.println("error=" + e.getMessage());
            System.exit(1);
        }
    }
}
