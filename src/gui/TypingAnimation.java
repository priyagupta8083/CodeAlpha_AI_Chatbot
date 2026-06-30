
package gui;

import javax.swing.*;
import java.awt.*;

public class TypingAnimation extends JPanel {

    private final JLabel typingLabel;
    private final Timer timer;

    private int dots = 0;

    public TypingAnimation() {

        setOpaque(false);

        setLayout(new FlowLayout(FlowLayout.LEFT));

        typingLabel = new JLabel();

        typingLabel.setFont(ThemeManager.CHAT_FONT);

        typingLabel.setForeground(Color.LIGHT_GRAY);

        add(typingLabel);

        setVisible(false);

        timer = new Timer(500, e -> {

            dots++;

            if (dots > 3) {

                dots = 0;

            }

            StringBuilder builder =
                    new StringBuilder("🤖 Nova AI is typing");

            for (int i = 0; i < dots; i++) {

                builder.append(".");

            }

            typingLabel.setText(builder.toString());

        });

    }

    /**
     * Show Typing Animation
     */
    public void startTyping() {

        dots = 0;

        setVisible(true);

        timer.start();

    }

    /**
     * Hide Typing Animation
     */
    public void stopTyping() {

        timer.stop();

        setVisible(false);

    }

    /**
     * Check Animation Running
     */
    public boolean isTyping() {

        return timer.isRunning();

    }

}