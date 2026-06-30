
package Chatbot;

import Chatbot.IntentRecognizer.Intent;
import ai.ConversationMemory;

public class ResponseManager {

    private final FAQ faq;
    private final Calculator calculator;
    private final DateTimeService dateTimeService;
    private final JokeService jokeService;
    private final QuoteService quoteService;
    private final ConversationMemory memory;

    public ResponseManager() {

        faq = new FAQ();
        calculator = new Calculator();
        dateTimeService = new DateTimeService();
        jokeService = new JokeService();
        quoteService = new QuoteService();
        memory = new ConversationMemory();

    }

    public String generateResponse(Intent intent, String input) {

        switch (intent) {

            case EMPTY:
                return "Please type something.";

            case GREETING:
                return randomGreeting();

            case GOODBYE:
                return "Good Bye 👋 Have a wonderful day.";

            case THANKS:
                return "You're Welcome 😊";

            case ASK_TIME:
                return "Current Time : " + dateTimeService.getCurrentTime();

            case ASK_DATE:
                return "Today's Date : " + dateTimeService.getCurrentDate();

            case ASK_JAVA:

                return faq.search("java");

            case ASK_AI:

                return faq.search("ai");

            case ASK_OOP:

                return faq.search("oop");

            case ASK_SPRING:

                return faq.search("spring boot");

            case ASK_DATABASE:

                return faq.search("mysql");

            case CALCULATOR:

                return calculator.calculate(input);

            case JOKE:

                return jokeService.getRandomJoke();

            case MOTIVATION:

                return quoteService.getRandomQuote();

            case SAVE_NAME:

                return saveUserName(input);

            case WHO_AM_I:

                return getUserName();

            case HELP:

                return helpMessage();

            case UNKNOWN:

                String response = faq.search(input);

                if (response != null) {

                    return response;

                }

                return randomUnknown();

            default:

                return "Something went wrong.";

        }

    }

    // ------------------------------

    private String randomGreeting() {

        String greetings[] = {

                "Hello 👋",

                "Hi 😊",

                "Hey there!",

                "Nice to meet you.",

                "Welcome back."

        };

        int index = (int) (Math.random() * greetings.length);

        return greetings[index];

    }

    // ------------------------------

    private String randomUnknown() {

        String replies[] = {

                "Sorry, I didn't understand that.",

                "Could you rephrase your question?",

                "I'm still learning 😊",

                "Please ask another question.",

                "I don't have an answer for that yet."

        };

        int index = (int) (Math.random() * replies.length);

        return replies[index];

    }

    // ------------------------------

    private String helpMessage() {

        return """
                I can help you with:

                • Java
                • AI
                • OOP
                • Spring Boot
                • MySQL
                • Date
                • Time
                • Calculator
                • Motivation
                • Jokes
                • Save Your Name
                """;

    }

    // ------------------------------

    private String saveUserName(String input) {

        String name = input.replace("my name is", "").trim();

        if (name.isEmpty()) {

            return "Please tell me your name.";

        }

        memory.setUserName(name);

        return "Nice to meet you " + name + " 😊";

    }

    // ------------------------------

    private String getUserName() {

        if (memory.getUserName() == null) {

            return "I don't know your name yet.";

        }

        return "Your name is " + memory.getUserName() + " 😊";

    }

}