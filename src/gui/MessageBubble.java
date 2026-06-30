
package gui;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class MessageBubble extends JPanel {

    private final boolean userMessage;

    public MessageBubble(String message, boolean userMessage) {

        this.userMessage = userMessage;

        setLayout(new BorderLayout());

        setOpaque(false);

        JPanel wrapper = new JPanel(
                new FlowLayout(
                        userMessage ? FlowLayout.RIGHT : FlowLayout.LEFT));

        wrapper.setOpaque(false);

        Bubble bubble = new Bubble(message, userMessage);

        wrapper.add(bubble);

        add(wrapper, BorderLayout.CENTER);

    }

    /**
     * Custom Bubble Panel
     */
    class Bubble extends JPanel {

        private final String message;
        private final boolean user;

        Bubble(String message, boolean user) {

            this.message = message;
            this.user = user;

            setOpaque(false);

            setBorder(new EmptyBorder(10,15,10,15));

            setLayout(new BorderLayout());

            JTextArea text = new JTextArea(message);

            text.setEditable(false);
            text.setLineWrap(true);
            text.setWrapStyleWord(true);

            text.setOpaque(false);

            text.setForeground(Color.WHITE);

            text.setFont(ThemeManager.CHAT_FONT);

            text.setBorder(null);

            text.setFocusable(false);

            add(text, BorderLayout.CENTER);

            JLabel time = new JLabel(
                    LocalTime.now().format(
                            DateTimeFormatter.ofPattern("hh:mm a")));

            time.setFont(ThemeManager.SMALL_FONT);

            time.setForeground(Color.LIGHT_GRAY);

            JPanel south = new JPanel(
                    new FlowLayout(FlowLayout.RIGHT,0,0));

            south.setOpaque(false);

            south.add(time);

            add(south, BorderLayout.SOUTH);

        }

        @Override
        public Dimension getPreferredSize() {

            Dimension d = super.getPreferredSize();

            d.width = Math.min(420,
                    Math.max(120,d.width+20));

            return d;

        }

        @Override
        protected void paintComponent(Graphics g) {

            Graphics2D g2 =
                    (Graphics2D) g.create();

            g2.setRenderingHint(
                    RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON);

            // Shadow

            g2.setColor(new Color(0,0,0,50));

            g2.fillRoundRect(
                    3,
                    4,
                    getWidth()-5,
                    getHeight()-4,
                    25,
                    25);

            // Bubble

            if(user){

                g2.setColor(ThemeManager.USER_BUBBLE);

            }else{

                g2.setColor(ThemeManager.BOT_BUBBLE);

            }

            g2.fillRoundRect(
                    0,
                    0,
                    getWidth()-3,
                    getHeight()-3,
                    25,
                    25);

            g2.dispose();

            super.paintComponent(g);

        }

    }

}