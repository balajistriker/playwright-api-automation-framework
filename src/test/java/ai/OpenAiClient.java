package ai;

import com.fasterxml.jackson.databind.ObjectMapper;
import utils.ConfigReader;

import java.net.URI;
import java.net.http.*;
import java.util.*;

public class OpenAiClient {

    private static final String API_KEY =
            ConfigReader.get("OPENAI_API_KEY");

    public static String analyze(String prompt)
            throws Exception {

        ObjectMapper mapper = new ObjectMapper();

        // Build request as Java Map (safe)
        Map<String, Object> body = new HashMap<>();

        body.put("model", "gpt-5.2");

        List<Map<String, String>> messages = new ArrayList<>();

        Map<String, String> msg = new HashMap<>();
        msg.put("role", "user");
        msg.put("content", prompt);

        messages.add(msg);

        body.put("messages", messages);

        String requestBody = mapper.writeValueAsString(body);

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create("https://api.openai.com/v1/chat/completions"))
                .header("Authorization", "Bearer " + API_KEY)
                .header("Content-Type", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString(requestBody))
                .build();

        HttpClient client = HttpClient.newHttpClient();

        HttpResponse<String> response =
                client.send(request, HttpResponse.BodyHandlers.ofString());

        return response.body();
    }
}
