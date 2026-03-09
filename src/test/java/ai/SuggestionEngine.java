package ai;

public class SuggestionEngine {

    public static String suggest(String type) {

        switch (type) {

            case "ASSERTION_FAILURE":
                return "Verify expected values. API contract may have changed.";

            case "NULL_POINTER":
                return "Check for missing data or uninitialized objects.";

            case "TIMEOUT":
                return "Service may be slow or unavailable. Check network or increase timeout.";

            case "SERVER_ERROR":
                return "Backend service failure. Verify logs of dependent services.";

            case "NOT_FOUND":
                return "Resource may not exist. Check test data setup.";

            case "AUTHORIZATION_ERROR":
                return "Token may be expired or invalid.";

            case "RATE_LIMIT":
                return "Too many requests. Add retry or throttle.";

            default:
                return "Manual investigation required.";
        }
    }

    public static int confidence(String type) {

        switch (type) {
            case "SERVER_ERROR":
            case "AUTHORIZATION_ERROR":
                return 90;

            case "ASSERTION_FAILURE":
                return 80;

            default:
                return 60;
        }
    }
}
