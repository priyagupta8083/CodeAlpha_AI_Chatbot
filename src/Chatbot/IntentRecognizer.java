package Chatbot;

import java.util.regex.Pattern;

public class IntentRecognizer {

    private final NLPProcessor nlpProcessor;

    public IntentRecognizer() {
        nlpProcessor = new NLPProcessor();
    }

    public Intent recognizeIntent(String input) {

        input = nlpProcessor.process(input);

        // Empty Input
        if (input.isBlank()) {
            return Intent.EMPTY;
        }

        // Greeting
        if (Pattern.matches(".*\\b(hello|hi|hey|good morning|good evening|good afternoon)\\b.*", input)) {
            return Intent.GREETING;
        }

        // Goodbye
        if (Pattern.matches(".*\\b(bye|goodbye|see you|exit|quit)\\b.*", input)) {
            return Intent.GOODBYE;
        }

        // Thanks
        if (Pattern.matches(".*\\b(thanks|thank you|thx)\\b.*", input)) {
            return Intent.THANKS;
        }

        // Ask Time
        if (input.contains("time")) {
            return Intent.ASK_TIME;
        }

        // Ask Date
        if (input.contains("date") || input.contains("today")) {
            return Intent.ASK_DATE;
        }

        // Java
        if (input.contains("java")) {
            return Intent.ASK_JAVA;
        }

        // AI
        if (input.contains("artificial intelligence") || input.contains("ai")) {
            return Intent.ASK_AI;
        }

        // OOP
        if (input.contains("oop") ||
                input.contains("inheritance") ||
                input.contains("polymorphism") ||
                input.contains("encapsulation") ||
                input.contains("abstraction")) {

            return Intent.ASK_OOP;
        }

        // Spring Boot
        if (input.contains("spring")) {
            return Intent.ASK_SPRING;
        }

        // MySQL
        if (input.contains("mysql") || input.contains("database")) {
            return Intent.ASK_DATABASE;
        }

        // Joke
        if (input.contains("joke")) {
            return Intent.JOKE;
        }

        // Motivation
        if (input.contains("motivate") ||
                input.contains("motivation") ||
                input.contains("quote")) {

            return Intent.MOTIVATION;
        }

        // Save Name
        if (input.startsWith("my name is")) {
            return Intent.SAVE_NAME;
        }

        // Ask Name
        if (input.contains("who am i")) {
            return Intent.WHO_AM_I;
        }

        // Calculator
        if (input.matches(".*\\d+\\s*[+\\-*/]\\s*\\d+.*")) {
            return Intent.CALCULATOR;
        }

        // Help
        if (input.contains("help")) {
            return Intent.HELP;
        }

        return Intent.UNKNOWN;
    }

    public enum Intent {

        EMPTY,

        GREETING,

        GOODBYE,

        THANKS,

        ASK_TIME,

        ASK_DATE,

        ASK_JAVA,

        ASK_AI,

        ASK_OOP,

        ASK_SPRING,

        ASK_DATABASE,

        CALCULATOR,

        SAVE_NAME,

        WHO_AM_I,

        JOKE,

        MOTIVATION,

        HELP,

        UNKNOWN

    }

}