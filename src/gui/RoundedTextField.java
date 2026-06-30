
package gui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;

public class RoundedTextField extends JTextField {

    private String placeholder;
    private boolean focused = false;

    public RoundedTextField(String placeholder) {

        this.placeholder = placeholder;

        setFont(ThemeManager.INPUT_FONT);
        setForeground(ThemeManager.TEXT);

        setBackground(ThemeManager.INPUT_BACKGROUND);

        setCaretColor(Color.WHITE);

        setOpaque(false);

        setBorder(BorderFactory.createEmptyBorder(
                10,
                15,
                10,
                15));

        addFocusListener(new FocusAdapter() {

            @Override
            public void focusGained(FocusEvent e) {

                focused = true;
                repaint();

            }

            @Override
            public void focusLost(FocusEvent e) {

                focused = false;
                repaint();

            }

        });

    }

    @Override
    protected void paintComponent(Graphics g) {

        Graphics2D g2 = (Graphics2D) g.create();

        g2.setRenderingHint(
                RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON);

        // Background

        g2.setColor(ThemeManager.INPUT_BACKGROUND);

        g2.fillRoundRect(
                0,
                0,
                getWidth(),
                getHeight(),
                ThemeManager.ARC,
                ThemeManager.ARC);

        super.paintComponent(g2);

        // Placeholder

        if (getText().isEmpty() && !focused) {

            g2.setColor(Color.GRAY);

            g2.setFont(getFont());

            FontMetrics fm = g2.getFontMetrics();

            int y =
                    (getHeight() - fm.getHeight()) / 2
                            + fm.getAscent();

            g2.drawString(
                    placeholder,
                    15,
                    y);

        }

        g2.dispose();

    }

    @Override
    protected void paintBorder(Graphics g) {

        Graphics2D g2 = (Graphics2D) g.create();

        g2.setRenderingHint(
                RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON);

        if (focused) {

            g2.setColor(ThemeManager.BUTTON);

        } else {

            g2.setColor(ThemeManager.INPUT_BORDER);

        }

        g2.setStroke(new BasicStroke(2));

        g2.drawRoundRect(
                1,
                1,
                getWidth() - 3,
                getHeight() - 3,
                ThemeManager.ARC,
                ThemeManager.ARC);

        g2.dispose();

    }

}