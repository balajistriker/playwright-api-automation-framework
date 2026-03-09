package utils;
//Purpose: Centralized token handling
public class TokenManager {

    private static String token;

    public static String getToken() {
        if (token == null) {
            token = "mocked-token-or-api-call";
        }
        return token;
    }
}
