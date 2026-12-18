import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.Set;

public class AppConfigSystem {

    static class AppConfig {
        private static final String APP_NAME;
        private static final String CURRENT_VERSION;
        private static final int MAX_SESSIONS;
        private static final Set<String> SUPPORTED_VERSIONS;

        // Executed once automatically when AppConfig is loaded by the JVM
        static {
            APP_NAME = "PulseDesk Suite";
            CURRENT_VERSION = "2.4.0";
            MAX_SESSIONS = 500;

            Set<String> versions = new LinkedHashSet<>(
                Arrays.asList("1.0.0", "1.5.2", "2.0.0", "2.4.0")
            );
            SUPPORTED_VERSIONS = Collections.unmodifiableSet(versions);
        }

        // Prevent instantiation since configuration is global and class-scoped
        private AppConfig() {
            throw new AssertionError("AppConfig cannot be instantiated");
        }

        public static String getAppName() {
            return APP_NAME;
        }

        public static String getCurrentVersion() {
            return CURRENT_VERSION;
        }

        public static int getMaxSessions() {
            return MAX_SESSIONS;
        }

        public static boolean isVersionSupported(String version) {
            if (version == null) {
                return false;
            }
            return SUPPORTED_VERSIONS.contains(version.trim());
        }

        public static void displayConfig() {
            System.out.println("=== Application Configuration ===");
            System.out.println("Application Name        : " + APP_NAME);
            System.out.println("Current Version         : " + CURRENT_VERSION);
            System.out.println("Max Allowed Sessions    : " + MAX_SESSIONS);
            System.out.println("Supported Versions      : " + SUPPORTED_VERSIONS);
        }
    }

    public static void main(String[] args) {
        // Triggered on first access; static block runs once for the entire JVM lifecycle
        AppConfig.displayConfig();

        System.out.println();
        String[] candidateVersions = {"1.0.0", "2.4.0", "3.0.0"};
        for (String ver : candidateVersions) {
            boolean supported = AppConfig.isVersionSupported(ver);
            System.out.println("Supports version " + ver + " ? " + supported);
        }

        System.out.println();
        // Can be requested again at any point during execution
        AppConfig.displayConfig();
    }
}