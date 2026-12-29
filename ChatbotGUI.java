
// import javax.swing.*;
// import java.awt.*;

// public class ChatbotGUI extends JFrame {

//     private JTextArea chatArea;
//     private JTextField inputField;
//     private JButton sendButton;
//     private JButton clearButton;

//     private ChatbotLogic chatbot;

//     public ChatbotGUI() {

//         chatbot = new ChatbotLogic();

//         setTitle("C Language Chatbot");
//         setSize(600, 600);
//         setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
//         setLocationRelativeTo(null);

//         // Main Panel
//         JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
//         mainPanel.setBackground(Color.WHITE);

//         // Heading
//         JLabel heading = new JLabel("C Language Chatbot", JLabel.CENTER);
//         heading.setFont(new Font("Arial", Font.BOLD, 24));
//         heading.setForeground(new Color(30, 80, 150));
//         mainPanel.add(heading, BorderLayout.NORTH);

//         // Chat Area
//         chatArea = new JTextArea();
//         chatArea.setEditable(false);
//         chatArea.setFont(new Font("Arial", Font.PLAIN, 15));
//         chatArea.setLineWrap(true);
//         chatArea.setWrapStyleWord(true);

//         JScrollPane scrollPane = new JScrollPane(chatArea);
//         mainPanel.add(scrollPane, BorderLayout.CENTER);

//         // Bottom Panel
//         JPanel bottomPanel = new JPanel(new BorderLayout(5, 5));

//         inputField = new JTextField();
//         sendButton = new JButton("Send");
//         clearButton = new JButton("Clear Chat");

//         bottomPanel.add(inputField, BorderLayout.CENTER);
//         bottomPanel.add(sendButton, BorderLayout.EAST);
//         bottomPanel.add(clearButton, BorderLayout.WEST);

//         mainPanel.add(bottomPanel, BorderLayout.SOUTH);

//         add(mainPanel);

//         // Welcome Message
//         chatArea.append("Bot: Hello! Welcome to C Language Chatbot.\n");
//         chatArea.append("Bot: Ask me your C programming questions.\n\n");

//         // Button Actions
//         sendButton.addActionListener(e -> sendMessage());

//         inputField.addActionListener(e -> sendMessage());

//         clearButton.addActionListener(e -> chatArea.setText(""));

//         setVisible(true);
//     }

//     private void sendMessage() {

//         String question = inputField.getText().trim();

//         if (question.isEmpty()) {
//             return;
//         }

//         chatArea.append("You: " + question + "\n");

//         String response = chatbot.getResponse(question);

//         chatArea.append("Bot: " + response + "\n\n");

//         inputField.setText("");
//     }
// }







import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class ChatbotGUI extends JFrame {

    // Colors (change these to restyle the whole app)
    private static final Color HEADER = new Color(24, 33, 54);
    private static final Color BACKGROUND = new Color(238, 242, 248);
    private static final Color ACCENT = new Color(45, 108, 223);
    private static final Color TEXT = new Color(30, 37, 50);
    private static final Color MUTED = new Color(160, 174, 200);

    private static final Font TEXT_FONT = new Font("Segoe UI", Font.PLAIN, 15);
    private static final Font CODE_FONT = new Font(Font.MONOSPACED, Font.PLAIN, 14);
    private static final int MAX_BUBBLE_WIDTH = 400;

    private final ChatbotLogic chatbot = new ChatbotLogic();
    private JPanel messages;
    private JScrollPane scrollPane;
    private JTextField inputField;

    public ChatbotGUI() {
        setTitle("C Language Chatbot");
        setSize(600, 700);
        setMinimumSize(new Dimension(520, 500));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        add(createHeader(), BorderLayout.NORTH);
        add(createChatArea(), BorderLayout.CENTER);
        add(createBottomPanel(), BorderLayout.SOUTH);

        showWelcome();
        setVisible(true);
        inputField.requestFocusInWindow();
    }

    private JPanel createHeader() {
        JPanel header = new JPanel(new BorderLayout(14, 0));
        header.setBackground(HEADER);
        header.setBorder(new EmptyBorder(14, 18, 14, 18));

        JLabel logo = new JLabel("{ C }");
        logo.setFont(new Font(Font.MONOSPACED, Font.BOLD, 24));
        logo.setForeground(new Color(110, 210, 190));

        JPanel titles = new JPanel(new GridLayout(2, 1));
        titles.setOpaque(false);
        JLabel title = new JLabel("C Language Chatbot");
        title.setFont(new Font("Segoe UI", Font.BOLD, 19));
        title.setForeground(Color.WHITE);
        JLabel subtitle = new JLabel("Your C programming helper");
        subtitle.setFont(TEXT_FONT.deriveFont(13f));
        subtitle.setForeground(MUTED);
        titles.add(title);
        titles.add(subtitle);

        RoundButton clearButton = new RoundButton("Clear chat", new Color(52, 64, 92));
        clearButton.addActionListener(e -> {
            messages.removeAll();
            showWelcome();
        });

        header.add(logo, BorderLayout.WEST);
        header.add(titles, BorderLayout.CENTER);
        header.add(clearButton, BorderLayout.EAST);
        return header;
    }

    private JScrollPane createChatArea() {
        messages = new JPanel();
        messages.setLayout(new BoxLayout(messages, BoxLayout.Y_AXIS));
        messages.setOpaque(false);

        JPanel wrapper = new JPanel(new BorderLayout());
        wrapper.setBackground(BACKGROUND);
        wrapper.setBorder(new EmptyBorder(10, 14, 10, 14));
        wrapper.add(messages, BorderLayout.NORTH);

        scrollPane = new JScrollPane(wrapper);
        scrollPane.setBorder(null);
        scrollPane.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);
        return scrollPane;
    }

    private JPanel createBottomPanel() {
        JPanel bottom = new JPanel(new BorderLayout(10, 10));
        bottom.setBackground(Color.WHITE);
        bottom.setBorder(new EmptyBorder(10, 14, 14, 14));

        // Quick question buttons
        JPanel chips = new JPanel(new FlowLayout(FlowLayout.LEFT, 6, 0));
        chips.setOpaque(false);
        String[] topics = {"What is a pointer?", "What is an array?", "What is a loop?"};
        for (String topic : topics) {
            RoundButton chip = new RoundButton(topic, new Color(230, 237, 250));
            chip.setForeground(ACCENT);
            chip.setFont(TEXT_FONT.deriveFont(13f));
            chip.addActionListener(e -> {
                inputField.setText(topic);
                sendMessage();
            });
            chips.add(chip);
        }

        inputField = new JTextField() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                if (getText().isEmpty()) {
                    g.setColor(Color.GRAY);
                    int y = (getHeight() + g.getFontMetrics().getAscent()) / 2 - 2;
                    g.drawString("Ask a C programming question...", getInsets().left, y);
                }
            }
        };
        inputField.setFont(TEXT_FONT);
        inputField.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(200, 210, 228), 1, true),
                new EmptyBorder(10, 12, 10, 12)));
        inputField.addActionListener(e -> sendMessage());

        RoundButton sendButton = new RoundButton("Send", ACCENT);
        sendButton.addActionListener(e -> sendMessage());

        bottom.add(chips, BorderLayout.NORTH);
        bottom.add(inputField, BorderLayout.CENTER);
        bottom.add(sendButton, BorderLayout.EAST);
        return bottom;
    }

    private void showWelcome() {
        addMessage("Hello! Welcome to C Language Chatbot.\nAsk me your C programming questions.", false);
    }

    private void sendMessage() {
        String question = inputField.getText().trim();
        if (question.isEmpty()) {
            return;
        }
        addMessage(question, true);
        addMessage(chatbot.getResponse(question), false);
        inputField.setText("");
        inputField.requestFocusInWindow();
    }

    private void addMessage(String text, boolean fromUser) {
        boolean isCode = !fromUser && (text.contains("#include") || text.contains(";\n"));

        JTextArea area = new JTextArea(text);
        area.setEditable(false); // text can still be selected and copied
        area.setOpaque(false);
        area.setLineWrap(true);
        area.setWrapStyleWord(true);
        area.setFont(isCode ? CODE_FONT : TEXT_FONT);
        area.setForeground(fromUser ? Color.WHITE : TEXT);

        // Make the bubble only as wide as the text needs
        FontMetrics metrics = area.getFontMetrics(area.getFont());
        int width = 0;
        for (String line : text.split("\n")) {
            width = Math.max(width, metrics.stringWidth(line) + 4);
        }
        width = Math.min(width, MAX_BUBBLE_WIDTH);
        area.setSize(width, Short.MAX_VALUE);
        area.setPreferredSize(new Dimension(width, area.getPreferredSize().height));

        JPanel bubble = new JPanel(new BorderLayout()) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(fromUser ? ACCENT : Color.WHITE);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 22, 22);
                g2.dispose();
            }
        };
        bubble.setOpaque(false);
        bubble.setBorder(new EmptyBorder(10, 14, 10, 14));
        bubble.add(area);

        JPanel row = new JPanel(new BorderLayout()) {
            @Override
            public Dimension getMaximumSize() {
                return new Dimension(Integer.MAX_VALUE, getPreferredSize().height);
            }
        };
        row.setOpaque(false);
        row.setBorder(new EmptyBorder(5, 0, 5, 0));
        row.add(bubble, fromUser ? BorderLayout.EAST : BorderLayout.WEST);

        messages.add(row);
        messages.revalidate();
        messages.repaint();

        // Scroll to the newest message
        SwingUtilities.invokeLater(() -> {
            JScrollBar bar = scrollPane.getVerticalScrollBar();
            bar.setValue(bar.getMaximum());
        });
    }

    // Rounded button with a hover effect
    private static class RoundButton extends JButton {
        private final Color color;

        RoundButton(String label, Color color) {
            super(label);
            this.color = color;
            setFont(TEXT_FONT.deriveFont(Font.BOLD, 14f));
            setForeground(Color.WHITE);
            setBorder(new EmptyBorder(8, 14, 8, 14));
            setContentAreaFilled(false);
            setFocusPainted(false);
            setRolloverEnabled(true);
            setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            boolean active = getModel().isRollover() || isFocusOwner();
            g2.setColor(active ? color.darker() : color);
            if (active && getForeground().equals(ACCENT)) {
                g2.setColor(new Color(208, 222, 248));
            }
            g2.fillRoundRect(0, 0, getWidth(), getHeight(), 20, 20);
            g2.dispose();
            super.paintComponent(g);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(ChatbotGUI::new);
    }
}