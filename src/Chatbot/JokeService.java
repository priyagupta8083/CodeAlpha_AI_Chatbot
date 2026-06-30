
package Chatbot;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class JokeService {

    private final List<String> jokes;
    private final Random random;

    public JokeService() {

        jokes = new ArrayList<>();
        random = new Random();

        loadJokes();

    }

    /**
     * Load jokes
     */
    private void loadJokes() {

        jokes.add("Why do Java developers wear glasses? Because they don't C#.");
        jokes.add("Why was the computer cold? Because it forgot to close Windows.");
        jokes.add("Why do programmers prefer dark mode? Because light attracts bugs.");
        jokes.add("Why did the developer go broke? Because he used up all his cache.");
        jokes.add("Debugging is like being a detective in a crime movie where you are also the murderer.");
        jokes.add("Why don't robots panic? Because they always keep their processors cool.");
        jokes.add("Programmer: A machine that turns coffee into code.");
        jokes.add("Why did the keyboard break up with the mouse? There was no click anymore.");
        jokes.add("A SQL query walks into a bar, walks up to two tables and asks: 'Can I join you?'");
        jokes.add("There are only 10 types of people in the world: those who understand binary and those who don't.");
        jokes.add("Why did the programmer quit his job? Because he didn't get arrays.");
        jokes.add("How many programmers does it take to change a light bulb? None. It's a hardware problem.");
        jokes.add("Why was Java unhappy? Because it had too many exceptions.");
        jokes.add("Why did the function return early? Because it had a date.");
        jokes.add("What's a programmer's favorite place? The Foo Bar.");
        jokes.add("Why do programmers hate nature? Too many bugs.");
        jokes.add("What is a computer's favorite snack? Microchips.");
        jokes.add("Knock Knock!\nWho's there?\nJava.\nJava who?\nJava nice day!");
        jokes.add("Why did the AI go to school? To improve its neural network.");
        jokes.add("Never trust atoms... they make up everything!");

    }

    /**
     * Random joke
     */
    public String getRandomJoke() {

        return jokes.get(random.nextInt(jokes.size()));

    }

    /**
     * Number of jokes
     */
    public int totalJokes() {

        return jokes.size();

    }

}