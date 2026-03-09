package ai;

public class RunAiAnalysis {

    public static void main(String[] args) {

        String file =
                "ai-results/run-2026-02-16-16-05-43/verifyGetUserById.json";

        AiFailureAnalyzer.analyzeFile(file);
    }
}
