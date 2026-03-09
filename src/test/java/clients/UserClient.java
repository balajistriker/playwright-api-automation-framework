package clients;

import base.BaseAPI;
import com.microsoft.playwright.APIResponse;
import com.microsoft.playwright.options.RequestOptions;
import utils.LogManagerUtil;
import org.apache.logging.log4j.Logger;

// Purpose: API operations only (NO assertions)
public class UserClient extends BaseAPI {
     private static final String USERS_ENDPOINT ="/users";
     private static final Logger logger = LogManagerUtil.getLogger(UserClient.class);
    public static APIResponse getUsers() throws InterruptedException {
        return executeRequest("GET",USERS_ENDPOINT,null,null);
    }
    public static APIResponse getUserById(int userId) throws InterruptedException {
        return executeRequest("GET",USERS_ENDPOINT+"/"+userId,null,"schema/user-schema.json");
    }
    public static APIResponse createUser(String requestBody) throws InterruptedException {
        return executeRequest("POST",USERS_ENDPOINT,requestBody,"schema/user-schema.json");
    }

    public static APIResponse updateUser(int userId, String requestBody) throws InterruptedException {
        return executeRequest("PUT",
                USERS_ENDPOINT + "/" + userId,requestBody,"schema/user-schema.json");
    }
    public static APIResponse deleteUser(int userId) throws InterruptedException {
        return executeRequest("DELETE",USERS_ENDPOINT + "/" + userId,null,null);
    }
}
