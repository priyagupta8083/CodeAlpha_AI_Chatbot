
package AI;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class OpenAIClient {

    private static final String API_URL =
            "https://api.openai.com/v1/responses";

    private final HttpClient client;

    public OpenAIClient() {

        client = HttpClient.newHttpClient();

    }

    public String askAI(String prompt) {

        try {

            String json = """
                    {
                      "model": "gpt-5",
                      "input": %s
                    }
                    """.formatted(toJsonString(prompt));

            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(API_URL))
                    .header("Authorization", "Bearer " + ApiConfig.getApiKey())
                    .header("Content-Type", "application/json")
                    .POST(HttpRequest.BodyPublishers.ofString(json))
                    .build();

            HttpResponse<String> response =
                    client.send(request,
                            HttpResponse.BodyHandlers.ofString());

            if (response.statusCode() != 200) {

                return "API Error (" + response.statusCode() + "):\n"
                        + response.body();

            }

            return extractOutputText(response.body());

        } catch (IOException | InterruptedException e) {

            return "Error : " + e.getMessage();

        }

    }

    private String toJsonString(String text) {

        return "\"" +
                text.replace("\\", "\\\\")
                        .replace("\"", "\\\"")
                        .replace("\n", "\\n")
                + "\"";

    }

    /**
     * Simple parser.
     * We'll improve this later using a JSON library.
     */
    private String extractOutputText(String json) {

        String key = "\"output_text\":\"";

        int start = json.indexOf(key);

        if (start == -1) {

            return json;

        }

        start += key.length();

        int end = json.indexOf("\"", start);

        if (end == -1) {

            return json;

        }

        return json.substring(start, end)
                .replace("\\n", "\n")
                .replace("\\\"", "\"");

    }

}