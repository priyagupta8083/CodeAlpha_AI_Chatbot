
package AI;

public class AIService {

    private final GeminiClient geminiClient;

    public AIService() {

        geminiClient = new GeminiClient();

    }

    /**
     * Get AI Response
     */
    public String getAIResponse(String userMessage) {

        if (userMessage == null || userMessage.trim().isEmpty()) {

            return "Please enter a message.";

        }

        return geminiClient.askAI(userMessage);

    }

}