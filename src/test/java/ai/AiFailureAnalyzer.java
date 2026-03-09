package ai;

import com.fasterxml.jackson.databind.ObjectMapper;
import models.TestResult;

import java.io.File;

public class AiFailureAnalyzer {

    public static void analyzeFile(String filePath) {

        try {

            ObjectMapper mapper = new ObjectMapper();

            TestResult result =
                    mapper.readValue(new File(filePath),
                            TestResult.class);

            if (!"FAILED".equals(result.status)) {
                System.out.println("Test not failed.");
                return;
            }

            String prompt =
                    AiPromptBuilder.build(result);

            String aiResponse =
                    OpenAiClient.analyze(prompt);

            System.out.println("\n===== AI ANALYSIS =====");
            System.out.println(aiResponse);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
