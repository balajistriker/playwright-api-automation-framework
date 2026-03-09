package ai;

import models.FailureAnalysis;

import java.util.List;

public class FailureReportPrinter {

    public static void print(List<FailureAnalysis> list) {

        System.out.println("\n===== AI FAILURE ANALYSIS REPORT =====");

        for (FailureAnalysis f : list) {

            System.out.println("\nTest: " + f.testName);
            System.out.println("Type: " + f.failureType);
            System.out.println("Root Cause: " + f.rootCause);
            System.out.println("Suggested Fix: " + f.suggestedFix);
            System.out.println("Confidence: " + f.confidencePercent + "%");
        }
    }
}
