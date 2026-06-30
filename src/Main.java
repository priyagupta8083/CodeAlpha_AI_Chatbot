
import AI.AIService;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        AIService ai = new AIService();

        System.out.println("======================================");
        System.out.println("      🤖 Gopa AI CHATBOT");
        System.out.println("   Powered by Gemini 2.5 Flash");
        System.out.println("======================================");
        System.out.println("Type 'exit' to quit.\n");

        while (true) {

            System.out.print("You : ");
            String message = scanner.nextLine().trim();

            if (message.equalsIgnoreCase("exit")) {
                System.out.println("\n👋 Thank you for using YAKSH AI Chatbot!");
                break;
            }

            if (message.isEmpty()) {
                System.out.println("⚠ Please enter a message.");
                System.out.println("--------------------------------------------");
                continue;
            }

            try {
                System.out.println("\nGopa AI is typing...\n");

                String response = ai.getAIResponse(message);

                System.out.println("Gopa AI : " + response);

            } catch (Exception e) {
                System.out.println("❌ Unexpected Error: " + e.getMessage());
            }

            System.out.println("--------------------------------------------");
        }

        scanner.close();
    }
}

