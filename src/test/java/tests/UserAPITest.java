package tests;

import base.BaseAPI;

import clients.UserClient;
import org.testng.Assert;
import org.testng.annotations.*;
import com.microsoft.playwright.APIResponse;
import utils.SchemaValidator;
import utils.SchemaValidatorUtil;
@Listeners(listeners.AiReportingListener.class)
public class UserAPITest{
    @BeforeSuite
    public void setup() {
        BaseAPI.initialize();
    }

    @Test
    public void verifyGetUsers() throws InterruptedException {
        APIResponse response = UserClient.getUsers();
        Assert.assertEquals(response.status(),404);
        String responseBody = response.text();
        Assert.assertTrue(responseBody.contains("data"));
    }
    @Test
    public void verifyGetUserById() throws InterruptedException {
        APIResponse response=UserClient.getUserById(2);
        Assert.assertEquals(response.status(),404);
        String responseBody = response.text();
        Assert.assertTrue(responseBody.contains("janet"));
        SchemaValidatorUtil.validateSchema(
                response.text(),
                "schema/user-schema.json"
        );
    }

    @Test
    public void verifyCreateUser() throws InterruptedException {

        String requestBody = """
            {
                "name": "Balaji",
                "job": "QA Engineer"
            }
            """;

        APIResponse response = UserClient.createUser(requestBody);

        // Validate status code
        Assert.assertEquals(response.status(), 201);

        // Validate response body
        String responseBody = response.text();
        Assert.assertTrue(responseBody.contains("Balaji"));
        Assert.assertTrue(responseBody.contains("QA Engineer"));

        // Schema validation
        SchemaValidatorUtil.validateSchema(
                response.text(),
                "schema/create-user-schema.json"
        );
    }
    @AfterSuite
    public void tearDownSuite(){
        BaseAPI.tearDown();
    }
}
