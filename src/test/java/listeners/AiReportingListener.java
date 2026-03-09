package listeners;

import base.BaseAPI;
import models.ApiEvidence;
import models.TestResult;
import org.testng.ITestListener;
import org.testng.ITestResult;
import utils.ConfigReader;
import utils.JsonResultWriter;

import java.io.PrintWriter;
import java.io.StringWriter;
import java.time.Instant;

public class AiReportingListener implements ITestListener {

    @Override
    public void onTestFailure(ITestResult result) {

        TestResult tr = buildResult(result, "FAILED");
        JsonResultWriter.write(tr);
    }

    @Override
    public void onTestSuccess(ITestResult result) {

        TestResult tr = buildResult(result, "PASSED");
        JsonResultWriter.write(tr);
    }

    private TestResult buildResult(ITestResult result, String status) {

        TestResult tr = new TestResult();

        tr.testName = result.getMethod().getMethodName();
        tr.className = result.getTestClass().getName();
        tr.status = status;
        tr.environment = ConfigReader.get("env");
        tr.threadId = Thread.currentThread().getName();
        tr.timestamp = Instant.now().toString();

        ApiEvidence evidence = BaseAPI.getLastEvidence();
        tr.api = evidence;

        if (result.getThrowable() != null) {

            tr.errorType = result.getThrowable().getClass().getSimpleName();
            tr.errorMessage = result.getThrowable().getMessage();

            StringWriter sw = new StringWriter();
            result.getThrowable().printStackTrace(new PrintWriter(sw));
            tr.stackTrace = sw.toString();
        }

        return tr;
    }
}
