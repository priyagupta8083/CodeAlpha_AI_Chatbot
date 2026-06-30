
package AI;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class GeminiClient {

    private static final String MODEL = "gemini-2.5-flash";

    private final HttpClient client = HttpClient.newHttpClient();

    public String askAI(String userPrompt) {

        try {

            String systemPrompt = """
                    You are YAKSH AI developed by Shivam Kumar.

                    Rules:
                    - Introduce yourself only if the user asks who you are.
                    - Never say you are Google Gemini.
                    - Reply in the user's language.
                    - Give accurate and detailed answers.
                    - For coding questions, provide complete code with explanation.

                    User Question:
                    """ + userPrompt;

            String url =
                    "https://generativelanguage.googleapis.com/v1beta/models/"
                            + MODEL
                            + ":generateContent?key="
                            + ApiConfig.getApiKey();

            JSONObject body = new JSONObject();

            JSONArray contents = new JSONArray();
            JSONObject content = new JSONObject();
            JSONArray parts = new JSONArray();

            JSONObject part = new JSONObject();
            part.put("text", systemPrompt);

            parts.put(part);
            content.put("parts", parts);
            contents.put(content);

            body.put("contents", contents);

            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(url))
                    .header("Content-Type", "application/json")
                    .POST(HttpRequest.BodyPublishers.ofString(body.toString()))
                    .build();

            HttpResponse<String> response =
                    client.send(request, HttpResponse.BodyHandlers.ofString());

            // Success
            if (response.statusCode() == 200) {

                JSONObject json = new JSONObject(response.body());

                if (!json.has("candidates")) {
                    return "No response received from AI.";
                }

                return json.getJSONArray("candidates")
                        .getJSONObject(0)
                        .getJSONObject("content")
                        .getJSONArray("parts")
                        .getJSONObject(0)
                        .getString("text");
            }

            // Invalid API Key
            if (response.statusCode() == 401) {
                return """
                        ❌ Invalid Gemini API Key.

                        Please check ApiConfig.java
                        and paste a valid API key.
                        """;
            }

            // Quota Exceeded
            if (response.statusCode() == 429) {
                return """
                        ⚠ Gemini API quota exceeded.

                        Your Java code is working correctly.

                        Please:
                        • Wait for the quota to reset.
                        • Or create a new Gemini API key.
                        • Or enable billing for higher limits.
                        """;
            }

            return "API Error (" + response.statusCode() + ")\n\n" + response.body();

        } catch (IOException e) {

            return "Network Error: " + e.getMessage();

        } catch (InterruptedException e) {

            Thread.currentThread().interrupt();
            return "Request Interrupted.";

        } catch (Exception e) {

            return "Unexpected Error: " + e.getMessage();

        }

    }
}