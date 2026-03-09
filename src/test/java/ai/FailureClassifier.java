package ai;

import models.TestResult;

public class FailureClassifier {

    public static String classify(TestResult result) {

        if (result.errorType == null)
            return "UNKNOWN";

        String error = result.errorType.toLowerCase();

        if (error.contains("assert"))
            return "ASSERTION_FAILURE";

        if (error.contains("nullpointer"))
            return "NULL_POINTER";

        if (error.contains("timeout"))
            return "TIMEOUT";

        if (result.api != null) {

            int status = result.api.responseStatus;

            if (status >= 500)
                return "SERVER_ERROR";

            if (status == 404)
                return "NOT_FOUND";

            if (status == 401 || status == 403)
                return "AUTHORIZATION_ERROR";

            if (status == 429)
                return "RATE_LIMIT";
        }

        return "OTHER";
    }
}
