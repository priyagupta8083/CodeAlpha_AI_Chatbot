package Chatbot;


import AI.AIService;

public class ChatBot {

    private final AIService aiService;

    public ChatBot() {

        aiService = new AIService();

    }

    /**
     * Chat with Gemini AI
     */
    public String chat(String userMessage) {

        if (userMessage == null || userMessage.trim().isEmpty()) {

            return "Please type a message.";

        }

        return aiService.getAIResponse(userMessage);

    }

    /**
     * Typing Animation Support
     */
    public String chatWithTyping(String userMessage) {

        try {

            Thread.sleep(1000);

        } catch (InterruptedException e) {

            Thread.currentThread().interrupt();

        }

        return chat(userMessage);

    }

    /**
     * Welcome Message
     */
    public String getWelcomeMessage() {

        return """
                🤖 Welcome to Nova AI Assistant!

                Powered by Google Gemini 2.5 Flash ⚡

                I can help you with:

                • Java Programming
                • Spring Boot
                • Android Development
                • DSA
                • SQL & MySQL
                • Resume Writing
                • Email Writing
                • Coding Problems
                • AI & Machine Learning
                • General Knowledge

                Ask me anything!
                """;

    }

    /**
     * Reset Conversation
     */
    public void resetConversation() {

        // Gemini API is stateless.
        // Memory can be added later.

    }

    /**
     * Export Chat
     */
    public void exportChat(String path) {

        // We will implement this later.

    }

}