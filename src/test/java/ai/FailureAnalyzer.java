package ai;

import com.fasterxml.jackson.databind.ObjectMapper;
import models.FailureAnalysis;
import models.TestResult;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class FailureAnalyzer {

    public static List<FailureAnalysis> analyzeRun(String runFolder) {

        List<FailureAnalysis> analyses = new ArrayList<>();
        ObjectMapper mapper = new ObjectMapper();

        File folder = new File(runFolder);

        for (File file : folder.listFiles((d, n) -> n.endsWith(".json"))) {

            try {

                TestResult result =
                        mapper.readValue(file, TestResult.class);

                if (!"FAILED".equals(result.status))
                    continue;

                String type =
                        FailureClassifier.classify(result);

                FailureAnalysis analysis =
                        new FailureAnalysis();

                analysis.testName = result.testName;
                analysis.failureType = type;
                analysis.rootCause = result.errorMessage;
                analysis.suggestedFix =
                        SuggestionEngine.suggest(type);
                analysis.confidencePercent =
                        SuggestionEngine.confidence(type);

                analyses.add(analysis);

            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        return analyses;
    }
}
