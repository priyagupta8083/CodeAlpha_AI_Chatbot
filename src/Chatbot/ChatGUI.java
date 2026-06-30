
package Chatbot;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ChatGUI extends JFrame {

    private JTextArea chatArea;
    private JTextField inputField;
    private JButton sendButton;
    private JButton clearButton;

    private ChatBot chatBot;
    private ChatHistory history;

    public ChatGUI() {

        chatBot = new ChatBot();
        history = new ChatHistory();

        setTitle("AI Chatbot - CodeAlpha");
        setSize(600, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        createGUI();

        setVisible(true);
    }

    private void createGUI() {

        // Main Panel
        JPanel panel = new JPanel(new BorderLayout(10, 10));

        // Chat Area
        chatArea = new JTextArea();
        chatArea.setEditable(false);
        chatArea.setFont(new Font("Arial", Font.PLAIN, 16));
        chatArea.setLineWrap(true);
        chatArea.setWrapStyleWord(true);

        JScrollPane scrollPane = new JScrollPane(chatArea);

        // Bottom Panel
        JPanel bottomPanel = new JPanel(new BorderLayout(10, 10));

        inputField = new JTextField();
        inputField.setFont(new Font("Arial", Font.PLAIN, 16));

        sendButton = new JButton("Send");
        clearButton = new JButton("Clear");

        JPanel buttonPanel = new JPanel();

        buttonPanel.add(sendButton);
        buttonPanel.add(clearButton);

        bottomPanel.add(inputField, BorderLayout.CENTER);
        bottomPanel.add(buttonPanel, BorderLayout.EAST);

        panel.add(scrollPane, BorderLayout.CENTER);
        panel.add(bottomPanel, BorderLayout.SOUTH);

        add(panel);

        // Welcome Message
        chatArea.append("🤖 Bot : Hello! Welcome to AI Chatbot.\n");
        chatArea.append("🤖 Bot : Ask me anything.\n\n");

        // Send Button
        sendButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                sendMessage();
            }
        });

        // Enter Key
        inputField.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                sendMessage();
            }
        });

        // Clear Button
        clearButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                chatArea.setText("");
            }
        });

    }

    private void sendMessage() {

        String message = inputField.getText().trim();

        if (message.isEmpty()) {
            return;
        }

        // Show User Message
        chatArea.append("👤 You : " + message + "\n");

        history.saveSystemMessage("You", message);

        // Bot Response
        String response = chatBot.chat(message);

        chatArea.append("🤖 Bot : " + response + "\n\n");

        history.saveSystemMessage("Bot", response);

        inputField.setText("");

        // Auto Scroll
        chatArea.setCaretPosition(chatArea.getDocument().getLength());
    }

}