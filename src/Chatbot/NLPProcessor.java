
package Chatbot;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class NLPProcessor {

    // Common English stop words
    private static final Set<String> STOP_WORDS = new HashSet<>(Arrays.asList(
            "is", "am", "are", "the", "a", "an", "please", "can",
            "could", "would", "should", "tell", "me", "about",
            "what", "who", "which", "do", "does", "did", "to",
            "of", "for", "on", "in", "at", "my", "your"
    ));

    /**
     * Process complete input
     */
    public String process(String input) {

        if (input == null) {
            return "";
        }

        input = toLower(input);
        input = removePunctuation(input);
        input = removeExtraSpaces(input);

        return input;
    }

    /**
     * Convert into lowercase
     */
    private String toLower(String input) {

        return input.toLowerCase();

    }

    /**
     * Remove punctuation
     */
    private String removePunctuation(String input) {

        return input.replaceAll("[^a-zA-Z0-9 ]", "");

    }

    /**
     * Remove extra spaces
     */
    private String removeExtraSpaces(String input) {

        return input.replaceAll("\\s+", " ").trim();

    }

    /**
     * Remove stop words
     */
    public String removeStopWords(String input) {

        StringBuilder builder = new StringBuilder();

        String[] words = process(input).split(" ");

        for (String word : words) {

            if (!STOP_WORDS.contains(word)) {

                builder.append(word).append(" ");

            }

        }

        return builder.toString().trim();

    }

    /**
     * Tokenize sentence
     */
    public String[] tokenize(String input) {

        return process(input).split(" ");

    }

    /**
     * Check greeting
     */
    public boolean isGreeting(String input) {

        input = process(input);

        return input.matches(".*\\b(hi|hello|hey|good morning|good evening|good afternoon)\\b.*");

    }

    /**
     * Check goodbye
     */
    public boolean isGoodBye(String input) {

        input = process(input);

        return input.matches(".*\\b(bye|goodbye|see you|exit|quit)\\b.*");

    }

    /**
     * Detect thanks
     */
    public boolean isThanks(String input) {

        input = process(input);

        return input.matches(".*\\b(thanks|thank you|thx)\\b.*");

    }

}