
package util;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;

public final class Constants {

    private Constants() {
    }

    // ==========================
    // Application Details
    // ==========================

    public static final String APP_NAME = "AI Assistant";
    public static final String APP_VERSION = "1.0";
    public static final String WINDOW_TITLE = APP_NAME + " - CodeAlpha";
    public static final String BOT_NAME = "Nova AI";

    // ==========================
    // Window Size
    // ==========================

    public static final int WINDOW_WIDTH = 900;
    public static final int WINDOW_HEIGHT = 650;

    public static final Dimension WINDOW_SIZE =
            new Dimension(WINDOW_WIDTH, WINDOW_HEIGHT);

    // ==========================
    // Fonts
    // ==========================

    public static final Font TITLE_FONT =
            new Font("Segoe UI", Font.BOLD, 24);

    public static final Font CHAT_FONT =
            new Font("Segoe UI", Font.PLAIN, 16);

    public static final Font INPUT_FONT =
            new Font("Segoe UI", Font.PLAIN, 15);

    public static final Font BUTTON_FONT =
            new Font("Segoe UI", Font.BOLD, 15);

    // ==========================
    // Dark Theme Colors
    // ==========================

    public static final Color BACKGROUND =
            new Color(24, 24, 24);

    public static final Color PANEL =
            new Color(34, 34, 34);

    public static final Color USER_BUBBLE =
            new Color(0, 120, 215);

    public static final Color BOT_BUBBLE =
            new Color(55, 55, 55);

    public static final Color BUTTON_COLOR =
            new Color(25, 118, 210);

    public static final Color BUTTON_HOVER =
            new Color(30, 136, 229);

    public static final Color TEXT_COLOR =
            Color.WHITE;

    public static final Color INPUT_BACKGROUND =
            new Color(45, 45, 45);

    public static final Color BORDER_COLOR =
            new Color(70, 70, 70);

    // ==========================
    // Paths
    // ==========================

    public static final String HISTORY_FILE =
            "data/history.txt";

    public static final String FAQ_FILE =
            "data/faq.json";

    public static final String LOGO =
            "resources/logo.png";

    public static final String BOT_AVATAR =
            "resources/avatar.png";

    // ==========================
    // Default Messages
    // ==========================

    public static final String WELCOME_MESSAGE =
            "👋 Hello! I am Nova AI.\nHow can I help you today?";

    public static final String UNKNOWN_RESPONSE =
            "Sorry, I couldn't understand your question.";

    public static final String TYPING =
            "Typing...";

    public static final String GOODBYE =
            "Good Bye! Have a wonderful day 😊";
}