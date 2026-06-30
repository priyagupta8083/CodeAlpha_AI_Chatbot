
package gui;

import java.awt.Color;
import java.awt.Font;

public class ThemeManager {

    //==========================
    // Window Colors
    //==========================

    public static final Color BACKGROUND =
            new Color(18, 18, 18);

    public static final Color SIDEBAR =
            new Color(28, 28, 28);

    public static final Color CHAT_BACKGROUND =
            new Color(35, 35, 35);

    //==========================
    // Message Bubble Colors
    //==========================

    public static final Color USER_BUBBLE =
            new Color(0, 132, 255);

    public static final Color BOT_BUBBLE =
            new Color(58, 58, 58);

    //==========================
    // Text Colors
    //==========================

    public static final Color TEXT =
            Color.WHITE;

    public static final Color SECONDARY_TEXT =
            new Color(180,180,180);

    //==========================
    // Input Area
    //==========================

    public static final Color INPUT_BACKGROUND =
            new Color(45,45,45);

    public static final Color INPUT_BORDER =
            new Color(70,70,70);

    //==========================
    // Buttons
    //==========================

    public static final Color BUTTON =
            new Color(25,118,210);

    public static final Color BUTTON_HOVER =
            new Color(33,150,243);

    public static final Color BUTTON_PRESSED =
            new Color(13,71,161);

    //==========================
    // Success / Error
    //==========================

    public static final Color SUCCESS =
            new Color(76,175,80);

    public static final Color ERROR =
            new Color(244,67,54);

    public static final Color WARNING =
            new Color(255,193,7);

    //==========================
    // Fonts
    //==========================

    public static final Font TITLE_FONT =
            new Font("Segoe UI", Font.BOLD, 22);

    public static final Font CHAT_FONT =
            new Font("Segoe UI", Font.PLAIN, 16);

    public static final Font BUTTON_FONT =
            new Font("Segoe UI", Font.BOLD, 15);

    public static final Font INPUT_FONT =
            new Font("Segoe UI", Font.PLAIN, 15);

    public static final Font SMALL_FONT =
            new Font("Segoe UI", Font.PLAIN, 12);

    //==========================
    // Bubble Radius
    //==========================

    public static final int ARC = 22;

    //==========================
    // Padding
    //==========================

    public static final int PADDING = 12;

    //==========================
    // Avatar Size
    //==========================

    public static final int AVATAR_SIZE = 40;

    //==========================
    // Animation Speed
    //==========================

    public static final int TYPING_DELAY = 700;

    //==========================
    // Window Size
    //==========================

    public static final int WIDTH = 1000;

    public static final int HEIGHT = 700;

    private ThemeManager() {

    }

}