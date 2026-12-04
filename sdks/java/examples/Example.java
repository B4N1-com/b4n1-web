import com.b4n1.web.AgentBrowser;
import com.b4n1.web.BrowserMode;
import com.b4n1.web.BrowserOptions;
import com.b4n1.web.Page;

/**
 * The b4n1-web JVM example: fetch one page in light mode and read its markdown.
 * The URL arrives as args[0] (the harness serves a local page), so the example
 * runs with no internet. It exits non-zero when the page content is not there.
 */
public final class Example {
    private static final String MARKER = "B4N1WEB_EXAMPLE_MARKER";

    private Example() {
    }

    public static void main(String[] args) {
        String url = args.length > 0 ? args[0] : "https://example.com";
        BrowserOptions options = new BrowserOptions();
        options.setMode(BrowserMode.LIGHT);
        options.setTimeout(15);

        try (AgentBrowser browser = new AgentBrowser(options)) {
            Page page = browser.goto_(url);
            System.out.println("b4n1-web java example: " + page.getUrl());
            if (!page.getMarkdown().contains(MARKER)) {
                System.err.println("marker missing from the page");
                System.exit(1);
            }
            System.out.println("b4n1-web java example ok");
        } catch (Exception error) {
            System.err.println("b4n1-web java example failed: " + error.getMessage());
            System.exit(1);
        }
    }
}
