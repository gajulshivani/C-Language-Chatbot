
import javax.swing.*;
import java.awt.*;

public class ChatbotGUI extends JFrame {

    private JTextArea chatArea;
    private JTextField inputField;
    private JButton sendButton;
    private JButton clearButton;

    private ChatbotLogic chatbot;

    public ChatbotGUI() {

        chatbot = new ChatbotLogic();

        setTitle("C Language Chatbot");
        setSize(600, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Main Panel
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBackground(Color.WHITE);

        // Heading
        JLabel heading = new JLabel("C Language Chatbot", JLabel.CENTER);
        heading.setFont(new Font("Arial", Font.BOLD, 24));
        heading.setForeground(new Color(30, 80, 150));
        mainPanel.add(heading, BorderLayout.NORTH);

        // Chat Area
        chatArea = new JTextArea();
        chatArea.setEditable(false);
        chatArea.setFont(new Font("Arial", Font.PLAIN, 15));
        chatArea.setLineWrap(true);
        chatArea.setWrapStyleWord(true);

        JScrollPane scrollPane = new JScrollPane(chatArea);
        mainPanel.add(scrollPane, BorderLayout.CENTER);

        // Bottom Panel
        JPanel bottomPanel = new JPanel(new BorderLayout(5, 5));

        inputField = new JTextField();
        sendButton = new JButton("Send");
        clearButton = new JButton("Clear Chat");

        bottomPanel.add(inputField, BorderLayout.CENTER);
        bottomPanel.add(sendButton, BorderLayout.EAST);
        bottomPanel.add(clearButton, BorderLayout.WEST);

        mainPanel.add(bottomPanel, BorderLayout.SOUTH);

        add(mainPanel);

        // Welcome Message
        chatArea.append("Bot: Hello! Welcome to C Language Chatbot.\n");
        chatArea.append("Bot: Ask me your C programming questions.\n\n");

        // Button Actions
        sendButton.addActionListener(e -> sendMessage());

        inputField.addActionListener(e -> sendMessage());

        clearButton.addActionListener(e -> chatArea.setText(""));

        setVisible(true);
    }

    private void sendMessage() {

        String question = inputField.getText().trim();

        if (question.isEmpty()) {
            return;
        }

        chatArea.append("You: " + question + "\n");

        String response = chatbot.getResponse(question);

        chatArea.append("Bot: " + response + "\n\n");

        inputField.setText("");
    }
}
