import com.b4n1.web.AgentBrowser;

/** Consumer probe for the real-install smoke: compiled against the built jar. */
public final class Smoke {
    public static void main(String[] args) {
        String version = AgentBrowser.getVersion();
        if (version == null || version.isEmpty() || "unknown".equals(version)) {
            throw new IllegalStateException("the installed engine answered no version");
        }
        System.out.println("ok");
    }
}
