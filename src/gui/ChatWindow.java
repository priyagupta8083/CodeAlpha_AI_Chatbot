
package gui;

import Chatbot.ChatBot;

import javax.swing.*;
import java.awt.*;

public class ChatWindow extends JFrame {

    private final ChatBot chatBot = new ChatBot();

    private JPanel mainPanel;
    private JPanel headerPanel;
    private JPanel chatPanel;
    private JPanel inputPanel;

    private JScrollPane scrollPane;

    private RoundedTextField inputField;
    private RoundedButton sendButton;
    private RoundedButton clearButton;
    private RoundedButton exportButton;

    private JLabel titleLabel;
    private JLabel statusLabel;

    private TypingAnimation typingAnimation;

    public ChatWindow() {

        initializeFrame();
        initializeComponents();
        initializeLayout();
        registerEvents();
        showWelcomeMessage();

    }

    private void initializeFrame() {

        setTitle("Nova AI Assistant");
        setSize(ThemeManager.WIDTH, ThemeManager.HEIGHT);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

    }

    private void initializeComponents() {

        mainPanel = new JPanel(new BorderLayout());

        headerPanel = new JPanel(new BorderLayout());

        chatPanel = new JPanel();
        chatPanel.setLayout(new BoxLayout(chatPanel, BoxLayout.Y_AXIS));
        chatPanel.setBackground(ThemeManager.CHAT_BACKGROUND);

        scrollPane = new JScrollPane(chatPanel);

        inputPanel = new JPanel(new BorderLayout(10,10));

        inputField = new RoundedTextField("Type your message...");
        sendButton = new RoundedButton("Send");
        clearButton = new RoundedButton("Clear");
        exportButton = new RoundedButton("Export");

        titleLabel = new JLabel("🤖 Nova AI Assistant");
        statusLabel = new JLabel("Ready");

        typingAnimation = new TypingAnimation();

    }

    private void initializeLayout() {

        headerPanel.add(titleLabel, BorderLayout.WEST);

        JPanel right = new JPanel(new FlowLayout());

        right.add(statusLabel);
        right.add(clearButton);
        right.add(exportButton);

        headerPanel.add(right, BorderLayout.EAST);

        inputPanel.add(inputField, BorderLayout.CENTER);
        inputPanel.add(sendButton, BorderLayout.EAST);

        mainPanel.add(headerPanel, BorderLayout.NORTH);
        mainPanel.add(scrollPane, BorderLayout.CENTER);
        mainPanel.add(typingAnimation, BorderLayout.SOUTH);

        JPanel south = new JPanel(new BorderLayout());
        south.add(inputPanel, BorderLayout.CENTER);

        mainPanel.add(south, BorderLayout.SOUTH);

        setContentPane(mainPanel);

    }

    private void registerEvents() {

        sendButton.addActionListener(e -> sendMessage());

        inputField.addActionListener(e -> sendMessage());

        clearButton.addActionListener(e -> {
            chatPanel.removeAll();
            chatPanel.revalidate();
            chatPanel.repaint();
            chatBot.resetConversation();
        });

        exportButton.addActionListener(e ->
                chatBot.exportChat("data/export.txt"));

    }

    private void sendMessage() {

        String text = inputField.getText().trim();

        if(text.isEmpty())
            return;

        addMessage(text,true);

        inputField.setText("");

        typingAnimation.startTyping();

        SwingUtilities.invokeLater(() -> {

            String reply = chatBot.chatWithTyping(text);

            typingAnimation.stopTyping();

            addMessage(reply,false);

        });

    }

    private void addMessage(String msg, boolean user){

        chatPanel.add(new MessageBubble(msg,user));
        chatPanel.add(Box.createVerticalStrut(10));

        chatPanel.revalidate();

        SwingUtilities.invokeLater(()->
                scrollPane.getVerticalScrollBar().setValue(
                        scrollPane.getVerticalScrollBar().getMaximum()));

    }

    private void showWelcomeMessage(){

        addMessage(chatBot.getWelcomeMessage(),false);

    }

}