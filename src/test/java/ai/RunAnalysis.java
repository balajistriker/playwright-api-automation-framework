package ai;

import models.FailureAnalysis;
import java.util.List;

public class RunAnalysis {

    public static void main(String[] args) {

        String runFolder = "ai-results/run-2026-02-16-16-05-43";

        List<FailureAnalysis> analyses =
                FailureAnalyzer.analyzeRun(runFolder);

        FailureReportPrinter.print(analyses);
    }
}
