
package Chatbot;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class QuoteService {

    private final List<String> quotes;
    private final Random random;

    public QuoteService() {

        quotes = new ArrayList<>();
        random = new Random();

        loadQuotes();

    }

    /**
     * Load Quotes
     */
    private void loadQuotes() {

        // Success Quotes
        quotes.add("Success doesn't come from what you do occasionally. It comes from what you do consistently.");
        quotes.add("Dream big. Start small. Act now.");
        quotes.add("Every expert was once a beginner.");
        quotes.add("The future depends on what you do today.");
        quotes.add("Small progress is still progress.");
        quotes.add("Discipline beats motivation.");
        quotes.add("Never stop learning because life never stops teaching.");
        quotes.add("Hard work always pays off.");
        quotes.add("Don't watch the clock; do what it does. Keep going.");
        quotes.add("Success is the sum of small efforts repeated every day.");

        // Programming Quotes
        quotes.add("First, solve the problem. Then, write the code.");
        quotes.add("Programs must be written for people to read.");
        quotes.add("Code is like humor. When you have to explain it, it's bad.");
        quotes.add("Experience is the name everyone gives to their mistakes.");
        quotes.add("Talk is cheap. Show me the code.");
        quotes.add("Clean code always wins.");
        quotes.add("Programming isn't about what you know. It's about what you can figure out.");
        quotes.add("Debugging is twice as hard as writing the code.");
        quotes.add("Good software is built one bug fix at a time.");
        quotes.add("Code never lies, comments sometimes do.");

        // AI Quotes
        quotes.add("Artificial Intelligence is the new electricity.");
        quotes.add("AI is not replacing humans; it is empowering them.");
        quotes.add("Machine learning begins with data.");
        quotes.add("Technology is best when it brings people together.");
        quotes.add("The future belongs to those who learn AI.");

        // Career Quotes
        quotes.add("Your career is built one skill at a time.");
        quotes.add("Keep learning. Keep growing.");
        quotes.add("Invest in yourself.");
        quotes.add("Consistency creates success.");
        quotes.add("Never give up on your dreams.");

    }

    /**
     * Random Quote
     */
    public String getRandomQuote() {

        return quotes.get(random.nextInt(quotes.size()));

    }

    /**
     * Total Quotes
     */
    public int totalQuotes() {

        return quotes.size();

    }

}