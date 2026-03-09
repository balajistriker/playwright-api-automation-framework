package ai;

import models.TestResult;

public class AiPromptBuilder {

    public static String build(TestResult r) {

        return """
        You are an expert QA engineer and backend specialist.

        Analyze this failed API test and provide:

        1. Root cause
        2. Possible system issue
        3. Suggested fix
        4. Confidence (0–100)
        5. Whether this looks flaky

        Test Details:
        Test Name: %s
        Error: %s
        Status: %d
        Endpoint: %s
        Response Time: %d ms
        Response Body: %s
        """.formatted(
                r.testName,
                r.errorMessage,
                r.api != null ? r.api.responseStatus : 0,
                r.api != null ? r.api.endpoint : "N/A",
                r.api != null ? r.api.responseTimeMs : 0,
                r.api != null ? r.api.responseBody : "N/A"
        );
    }
}
