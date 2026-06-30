
package Chatbot;

import util.Constants;
import util.FileUtil;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ChatHistory {

    private static final DateTimeFormatter FORMATTER =
            DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");

    public ChatHistory() {

        FileUtil.createFileIfNotExists(Constants.HISTORY_FILE);

    }

    /**
     * Save User Message
     */
    public void saveUserMessage(String message) {

        save("USER", message);

    }

    /**
     * Save Bot Message
     */
    public void saveBotMessage(String message) {

        save("BOT", message);

    }

    /**
     * Save System Message
     */
    public void saveSystemMessage(String message) {

        save("SYSTEM", message);

    }

    /**
     * Save Message
     */
    private void save(String sender, String message) {

        String time = LocalDateTime.now().format(FORMATTER);

        String line =
                "[" + time + "] "
                        + sender
                        + " : "
                        + message;

        FileUtil.append(Constants.HISTORY_FILE, line);

    }

    /**
     * Read Complete History
     */
    public String getHistory() {

        return FileUtil.read(Constants.HISTORY_FILE);

    }

    /**
     * Clear History
     */
    public void clearHistory() {

        FileUtil.clear(Constants.HISTORY_FILE);

    }

    /**
     * Export Chat
     */
    public void exportHistory(String path) {

        String history = getHistory();

        FileUtil.write(path, history);

    }

    /**
     * Total Messages
     */
    public int totalMessages() {

        String history = getHistory();

        if (history.isBlank()) {

            return 0;

        }

        return history.split("\n").length;

    }

    /**
     * Check Empty
     */
    public boolean isEmpty() {

        return totalMessages() == 0;

    }

    public void saveSystemMessage(String you, String message) {
    }
}