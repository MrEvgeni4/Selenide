package tests;

public final class TestCredentials {

    private TestCredentials() {
    }

    public static String login() {
        return required("login", "app.login", "APP_LOGIN");
    }

    public static String password() {
        return required("password", "app.password", "APP_PASSWORD");
    }

    private static String required(String humanName, String sysProp, String envVar) {
        String value = firstNonBlank(System.getProperty(sysProp), System.getenv(envVar));
        if (value == null) {
            throw new IllegalStateException(
                    "Not specified " + humanName + ". " +
                            "Pass it on -D" + sysProp + "=... or set an environment variable. " + envVar + ".");
        }
        return value;
    }

    private static String firstNonBlank(String... values) {
        if (values == null) {
            return null;
        }
        for (String v : values) {
            if (v != null && !v.trim().isEmpty()) {
                return v;
            }
        }
        return null;
    }
}
