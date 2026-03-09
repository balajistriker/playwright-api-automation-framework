package base;

import com.microsoft.playwright.*;
import com.microsoft.playwright.APIRequest;
import com.microsoft.playwright.options.RequestOptions;
import com.sun.jdi.request.InvalidRequestStateException;
import models.ApiEvidence;
import utils.*;

import java.util.HashMap;
import java.util.Map;
import org.apache.logging.log4j.Logger;

import static java.lang.Thread.sleep;

//Purpose: Create and manage Playwright API session
public class BaseAPI {

    protected static Playwright playwright;
    protected static  ThreadLocal<APIRequestContext> requestThreadLocal = new ThreadLocal<>();
    protected static final Logger logger = LogManagerUtil.getLogger(BaseAPI.class);
    private static ThreadLocal<models.ApiEvidence> evidenceThreadLocal =
            new ThreadLocal<>();

    public static ApiEvidence getLastEvidence() {
        return evidenceThreadLocal.get();
    }
//Why static block?
//→ One API context reused across tests (faster execution)
protected static APIResponse executeRequest(String method,String endPoint,String requestBody,String schemaPath) throws InterruptedException {
    int retryCount = Integer.parseInt(ConfigReader.get("retryCount"));
    int retryDelay = Integer.parseInt(ConfigReader.get("retryDelay"));
    APIResponse response = null;
    for (int attempt = 0; attempt <= retryCount; attempt++) {
        long startTime = System.currentTimeMillis();
        logger.info("========== API REQUEST ==========");
        logger.info("Method : {}", method);
        logger.info("EndPoint: {}", endPoint);
        if (requestBody != null) {
            logger.info("RequestBody : {}", requestBody);
        }
        logger.info("=================================");
        try {
            switch (method.toUpperCase()) {
                case "GET":
                    response = getRequest().get(endPoint);
                    break;
                case "POST":
                    response = getRequest().post(endPoint, RequestOptions.create().setData(requestBody));
                    break;
                case "PUT":
                    response = getRequest().put(endPoint, RequestOptions.create().setData(requestBody));
                    break;
                case "DELETE":
                    response = getRequest().delete(endPoint);
                    break;
                default:
                    throw new RuntimeException("Unsupported HTTP method: " + method);

            }
        } catch (Exception e) {
            logger.error("Request execution failed: {}", e.getMessage());

            if (attempt == retryCount) {
                throw e;
            }

            Thread.sleep(retryDelay);
            continue;

        }
        long endTime = System.currentTimeMillis();
        long responseTime = endTime - startTime;

        logger.info("========== API RESPONSE ==========");
        logger.info("Status Code : {}", response.status());
        logger.info("Response Time: {} ms", responseTime);
        logger.info("Response Body: {}", response.text());
        logger.info("==================================");
        if (schemaPath != null && response.status() >= 200 && response.status() < 300) {

            logger.info("Validating response against schema: {}", schemaPath);

            SchemaValidatorUtil.validateSchema(
                    response.text(),
                    schemaPath
            );

            logger.info("Schema validation successful.");
        }

        if (shouldRetry(response.status()) && attempt < retryCount) {

            logger.warn("Retrying due to status code: {}", response.status());
            sleep(retryDelay);
            continue;
        }
        ApiEvidence evidence = new ApiEvidence();
        evidence.method = method;
        evidence.endpoint = endPoint;
        evidence.requestBody = requestBody;
        evidence.responseStatus = response.status();
        evidence.responseTimeMs = responseTime;
        evidence.responseBody = response.text();
        evidence.retryAttempts = attempt + 1;
        evidenceThreadLocal.set(evidence);
        return response;
    }
    return response;
}
//static {
//    initialize();
//}
private static boolean shouldRetry(int statusCode) {

    return statusCode == 500 ||
            statusCode == 502 ||
            statusCode == 503 ||
            statusCode == 504 ||
            statusCode == 429;
}
static{
    LogConfigBuilder.configureLogging();
}

    public static void initialize(){

    logger.info("Initializing Playwright API context...");
        playwright = Playwright.create();
        Map<String,String> headers = new HashMap<>();
        headers.put("Content-Type", "application/json");
        APIRequestContext request = playwright.request().newContext(new APIRequest.NewContextOptions().setBaseURL(ConfigReader.get("basUrl")).setExtraHTTPHeaders(headers).setTimeout(Integer.parseInt(ConfigReader.get("timeout"))));
        requestThreadLocal.set(request);
        logger.info("API context initialized successfully.");
    }
    public static APIRequestContext getRequest(){
    if(requestThreadLocal.get()==null){
     initialize();
    }
    return  requestThreadLocal.get();
    }
    public static void tearDown(){
    APIRequestContext context = requestThreadLocal.get();
    if(context!=null){
        context.dispose();
        requestThreadLocal.remove();
    }
    if(playwright!=null){
        playwright.close();
          }
    }
}
