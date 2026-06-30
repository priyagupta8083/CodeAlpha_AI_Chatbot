
package Chatbot;

import util.Constants;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.*;

public class FAQ {

    private final Map<String, List<String>> faqMap = new HashMap<>();
    private final Random random = new Random();

    public FAQ() {
        loadFAQs();
    }

    /**
     * Load FAQ from faq.json
     */
    private void loadFAQs() {

        try {

            String json =
                    new String(Files.readAllBytes(Paths.get(Constants.FAQ_FILE)));

            json = json.replace("{", "")
                    .replace("}", "")
                    .replace("[", "")
                    .replace("]", "")
                    .replace("\"", "");

            String[] entries = json.split(",");

            for (String entry : entries) {

                if (!entry.contains(":"))
                    continue;

                String[] parts = entry.split(":", 2);

                String question = parts[0].trim().toLowerCase();

                String answer = parts[1].trim();

                faqMap.putIfAbsent(question, new ArrayList<>());

                faqMap.get(question).add(answer);

            }

        } catch (IOException e) {

            loadDefaultFAQs();

        }

    }

    /**
     * Default FAQ if json not found
     */
    private void loadDefaultFAQs() {

        add("hello",
                "Hello 👋",
                "Hi 😊",
                "Hey! Nice to meet you.");

        add("hi",
                "Hello 👋",
                "Hi there!",
                "Hey!");

        add("bye",
                "Good Bye 👋",
                "Have a nice day 😊",
                "See you soon!");

        add("who are you",
                "I am Nova AI Assistant.",
                "I am your personal Java AI chatbot.");

        add("java",
                "Java is an Object Oriented Programming Language.",
                "Java is platform independent.",
                "Java follows Write Once Run Anywhere.");

        add("ai",
                "Artificial Intelligence enables machines to think like humans.");

        add("oop",
                "OOP stands for Object Oriented Programming.");

        add("spring boot",
                "Spring Boot simplifies Java backend development.");

        add("mysql",
                "MySQL is a relational database.");

        add("thank you",
                "You're welcome 😊",
                "Happy to help.",
                "Anytime!");

    }

    /**
     * Add multiple answers
     */
    private void add(String key, String... responses) {

        faqMap.put(key.toLowerCase(),
                Arrays.asList(responses));

    }

    /**
     * Exact Match
     */
    public String getResponse(String question) {

        List<String> responses =
                faqMap.get(question.toLowerCase());

        if (responses == null)
            return null;

        return responses.get(
                random.nextInt(responses.size())
        );

    }

    /**
     * Keyword Match
     */
    public String search(String input) {

        input = input.toLowerCase();

        for (String key : faqMap.keySet()) {

            if (input.contains(key)) {

                return getResponse(key);

            }

        }

        return null;

    }

    /**
     * Get All FAQ
     */
    public Map<String, List<String>> getFaqMap() {

        return faqMap;

    }

}