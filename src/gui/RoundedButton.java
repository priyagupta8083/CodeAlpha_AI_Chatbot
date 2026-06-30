

package gui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class RoundedButton extends JButton {

    private Color currentColor;
    private boolean pressed = false;

    public RoundedButton(String text) {

        super(text);

        setFont(ThemeManager.BUTTON_FONT);
        setForeground(Color.WHITE);

        currentColor = ThemeManager.BUTTON;

        setFocusPainted(false);
        setBorderPainted(false);
        setContentAreaFilled(false);
        setCursor(new Cursor(Cursor.HAND_CURSOR));

        setPreferredSize(new Dimension(120, 45));

        addMouseListener(new MouseAdapter() {

            @Override
            public void mouseEntered(MouseEvent e) {

                if (!pressed)
                    currentColor = ThemeManager.BUTTON_HOVER;

                repaint();

            }

            @Override
            public void mouseExited(MouseEvent e) {

                if (!pressed)
                    currentColor = ThemeManager.BUTTON;

                repaint();

            }

            @Override
            public void mousePressed(MouseEvent e) {

                pressed = true;
                currentColor = ThemeManager.BUTTON_PRESSED;

                repaint();

            }

            @Override
            public void mouseReleased(MouseEvent e) {

                pressed = false;
                currentColor = ThemeManager.BUTTON_HOVER;

                repaint();

            }

        });

    }

    @Override
    protected void paintComponent(Graphics g) {

        Graphics2D g2 =
                (Graphics2D) g.create();

        g2.setRenderingHint(
                RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON);

        // Shadow
        g2.setColor(new Color(0, 0, 0, 60));

        g2.fillRoundRect(
                3,
                4,
                getWidth() - 6,
                getHeight() - 4,
                ThemeManager.ARC,
                ThemeManager.ARC);

        // Button
        g2.setColor(currentColor);

        g2.fillRoundRect(
                0,
                0,
                getWidth() - 3,
                getHeight() - 5,
                ThemeManager.ARC,
                ThemeManager.ARC);

        FontMetrics fm =
                g2.getFontMetrics();

        int x =
                (getWidth() - fm.stringWidth(getText())) / 2;

        int y =
                (getHeight() + fm.getAscent()) / 2 - 4;

        g2.setColor(Color.WHITE);

        g2.setFont(getFont());

        g2.drawString(getText(), x, y);

        g2.dispose();

    }

}