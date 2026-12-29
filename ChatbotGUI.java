
// // import javax.swing.*;
// // import java.awt.*;

// // public class ChatbotGUI extends JFrame {

// //     private JTextArea chatArea;
// //     private JTextField inputField;
// //     private JButton sendButton;
// //     private JButton clearButton;

// //     private ChatbotLogic chatbot;

// //     public ChatbotGUI() {

// //         chatbot = new ChatbotLogic();

// //         setTitle("C Language Chatbot");
// //         setSize(600, 600);
// //         setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
// //         setLocationRelativeTo(null);

// //         // Main Panel
// //         JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
// //         mainPanel.setBackground(Color.WHITE);

// //         // Heading
// //         JLabel heading = new JLabel("C Language Chatbot", JLabel.CENTER);
// //         heading.setFont(new Font("Arial", Font.BOLD, 24));
// //         heading.setForeground(new Color(30, 80, 150));
// //         mainPanel.add(heading, BorderLayout.NORTH);

// //         // Chat Area
// //         chatArea = new JTextArea();
// //         chatArea.setEditable(false);
// //         chatArea.setFont(new Font("Arial", Font.PLAIN, 15));
// //         chatArea.setLineWrap(true);
// //         chatArea.setWrapStyleWord(true);

// //         JScrollPane scrollPane = new JScrollPane(chatArea);
// //         mainPanel.add(scrollPane, BorderLayout.CENTER);

// //         // Bottom Panel
// //         JPanel bottomPanel = new JPanel(new BorderLayout(5, 5));

// //         inputField = new JTextField();
// //         sendButton = new JButton("Send");
// //         clearButton = new JButton("Clear Chat");

// //         bottomPanel.add(inputField, BorderLayout.CENTER);
// //         bottomPanel.add(sendButton, BorderLayout.EAST);
// //         bottomPanel.add(clearButton, BorderLayout.WEST);

// //         mainPanel.add(bottomPanel, BorderLayout.SOUTH);

// //         add(mainPanel);

// //         // Welcome Message
// //         chatArea.append("Bot: Hello! Welcome to C Language Chatbot.\n");
// //         chatArea.append("Bot: Ask me your C programming questions.\n\n");

// //         // Button Actions
// //         sendButton.addActionListener(e -> sendMessage());

// //         inputField.addActionListener(e -> sendMessage());

// //         clearButton.addActionListener(e -> chatArea.setText(""));

// //         setVisible(true);
// //     }

// //     private void sendMessage() {

// //         String question = inputField.getText().trim();

// //         if (question.isEmpty()) {
// //             return;
// //         }

// //         chatArea.append("You: " + question + "\n");

// //         String response = chatbot.getResponse(question);

// //         chatArea.append("Bot: " + response + "\n\n");

// //         inputField.setText("");
// //     }
// // }







// import javax.swing.*;
// import javax.swing.border.EmptyBorder;
// import java.awt.*;

// public class ChatbotGUI extends JFrame {

//     // Colors (change these to restyle the whole app)
//     private static final Color HEADER = new Color(24, 33, 54);
//     private static final Color BACKGROUND = new Color(238, 242, 248);
//     private static final Color ACCENT = new Color(45, 108, 223);
//     private static final Color TEXT = new Color(30, 37, 50);
//     private static final Color MUTED = new Color(160, 174, 200);

//     private static final Font TEXT_FONT = new Font("Segoe UI", Font.PLAIN, 15);
//     private static final Font CODE_FONT = new Font(Font.MONOSPACED, Font.PLAIN, 14);
//     private static final int MAX_BUBBLE_WIDTH = 400;

//     private final ChatbotLogic chatbot = new ChatbotLogic();
//     private JPanel messages;
//     private JScrollPane scrollPane;
//     private JTextField inputField;

//     public ChatbotGUI() {
//         setTitle("C Language Chatbot");
//         setSize(600, 700);
//         setMinimumSize(new Dimension(520, 500));
//         setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
//         setLocationRelativeTo(null);

//         add(createHeader(), BorderLayout.NORTH);
//         add(createChatArea(), BorderLayout.CENTER);
//         add(createBottomPanel(), BorderLayout.SOUTH);

//         showWelcome();
//         setVisible(true);
//         inputField.requestFocusInWindow();
//     }

//     private JPanel createHeader() {
//         JPanel header = new JPanel(new BorderLayout(14, 0));
//         header.setBackground(HEADER);
//         header.setBorder(new EmptyBorder(14, 18, 14, 18));

//         JLabel logo = new JLabel("{ C }");
//         logo.setFont(new Font(Font.MONOSPACED, Font.BOLD, 24));
//         logo.setForeground(new Color(110, 210, 190));

//         JPanel titles = new JPanel(new GridLayout(2, 1));
//         titles.setOpaque(false);
//         JLabel title = new JLabel("C Language Chatbot");
//         title.setFont(new Font("Segoe UI", Font.BOLD, 19));
//         title.setForeground(Color.WHITE);
//         JLabel subtitle = new JLabel("Your C programming helper");
//         subtitle.setFont(TEXT_FONT.deriveFont(13f));
//         subtitle.setForeground(MUTED);
//         titles.add(title);
//         titles.add(subtitle);

//         RoundButton clearButton = new RoundButton("Clear chat", new Color(52, 64, 92));
//         clearButton.addActionListener(e -> {
//             messages.removeAll();
//             showWelcome();
//         });

//         header.add(logo, BorderLayout.WEST);
//         header.add(titles, BorderLayout.CENTER);
//         header.add(clearButton, BorderLayout.EAST);
//         return header;
//     }

//     private JScrollPane createChatArea() {
//         messages = new JPanel();
//         messages.setLayout(new BoxLayout(messages, BoxLayout.Y_AXIS));
//         messages.setOpaque(false);

//         JPanel wrapper = new JPanel(new BorderLayout());
//         wrapper.setBackground(BACKGROUND);
//         wrapper.setBorder(new EmptyBorder(10, 14, 10, 14));
//         wrapper.add(messages, BorderLayout.NORTH);

//         scrollPane = new JScrollPane(wrapper);
//         scrollPane.setBorder(null);
//         scrollPane.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
//         scrollPane.getVerticalScrollBar().setUnitIncrement(16);
//         return scrollPane;
//     }

//     private JPanel createBottomPanel() {
//         JPanel bottom = new JPanel(new BorderLayout(10, 10));
//         bottom.setBackground(Color.WHITE);
//         bottom.setBorder(new EmptyBorder(10, 14, 14, 14));

//         // Quick question buttons
//         JPanel chips = new JPanel(new FlowLayout(FlowLayout.LEFT, 6, 0));
//         chips.setOpaque(false);
//         String[] topics = {"What is a pointer?", "What is an array?", "What is a loop?"};
//         for (String topic : topics) {
//             RoundButton chip = new RoundButton(topic, new Color(230, 237, 250));
//             chip.setForeground(ACCENT);
//             chip.setFont(TEXT_FONT.deriveFont(13f));
//             chip.addActionListener(e -> {
//                 inputField.setText(topic);
//                 sendMessage();
//             });
//             chips.add(chip);
//         }

//         inputField = new JTextField() {
//             @Override
//             protected void paintComponent(Graphics g) {
//                 super.paintComponent(g);
//                 if (getText().isEmpty()) {
//                     g.setColor(Color.GRAY);
//                     int y = (getHeight() + g.getFontMetrics().getAscent()) / 2 - 2;
//                     g.drawString("Ask a C programming question...", getInsets().left, y);
//                 }
//             }
//         };
//         inputField.setFont(TEXT_FONT);
//         inputField.setBorder(BorderFactory.createCompoundBorder(
//                 BorderFactory.createLineBorder(new Color(200, 210, 228), 1, true),
//                 new EmptyBorder(10, 12, 10, 12)));
//         inputField.addActionListener(e -> sendMessage());

//         RoundButton sendButton = new RoundButton("Send", ACCENT);
//         sendButton.addActionListener(e -> sendMessage());

//         bottom.add(chips, BorderLayout.NORTH);
//         bottom.add(inputField, BorderLayout.CENTER);
//         bottom.add(sendButton, BorderLayout.EAST);
//         return bottom;
//     }

//     private void showWelcome() {
//         addMessage("Hello! Welcome to C Language Chatbot.\nAsk me your C programming questions.", false);
//     }

//     private void sendMessage() {
//         String question = inputField.getText().trim();
//         if (question.isEmpty()) {
//             return;
//         }
//         addMessage(question, true);
//         addMessage(chatbot.getResponse(question), false);
//         inputField.setText("");
//         inputField.requestFocusInWindow();
//     }

//     private void addMessage(String text, boolean fromUser) {
//         boolean isCode = !fromUser && (text.contains("#include") || text.contains(";\n"));

//         JTextArea area = new JTextArea(text);
//         area.setEditable(false); // text can still be selected and copied
//         area.setOpaque(false);
//         area.setLineWrap(true);
//         area.setWrapStyleWord(true);
//         area.setFont(isCode ? CODE_FONT : TEXT_FONT);
//         area.setForeground(fromUser ? Color.WHITE : TEXT);

//         // Make the bubble only as wide as the text needs
//         FontMetrics metrics = area.getFontMetrics(area.getFont());
//         int width = 0;
//         for (String line : text.split("\n")) {
//             width = Math.max(width, metrics.stringWidth(line) + 4);
//         }
//         width = Math.min(width, MAX_BUBBLE_WIDTH);
//         area.setSize(width, Short.MAX_VALUE);
//         area.setPreferredSize(new Dimension(width, area.getPreferredSize().height));

//         JPanel bubble = new JPanel(new BorderLayout()) {
//             @Override
//             protected void paintComponent(Graphics g) {
//                 Graphics2D g2 = (Graphics2D) g.create();
//                 g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
//                 g2.setColor(fromUser ? ACCENT : Color.WHITE);
//                 g2.fillRoundRect(0, 0, getWidth(), getHeight(), 22, 22);
//                 g2.dispose();
//             }
//         };
//         bubble.setOpaque(false);
//         bubble.setBorder(new EmptyBorder(10, 14, 10, 14));
//         bubble.add(area);

//         JPanel row = new JPanel(new BorderLayout()) {
//             @Override
//             public Dimension getMaximumSize() {
//                 return new Dimension(Integer.MAX_VALUE, getPreferredSize().height);
//             }
//         };
//         row.setOpaque(false);
//         row.setBorder(new EmptyBorder(5, 0, 5, 0));
//         row.add(bubble, fromUser ? BorderLayout.EAST : BorderLayout.WEST);

//         messages.add(row);
//         messages.revalidate();
//         messages.repaint();

//         // Scroll to the newest message
//         SwingUtilities.invokeLater(() -> {
//             JScrollBar bar = scrollPane.getVerticalScrollBar();
//             bar.setValue(bar.getMaximum());
//         });
//     }

//     // Rounded button with a hover effect
//     private static class RoundButton extends JButton {
//         private final Color color;

//         RoundButton(String label, Color color) {
//             super(label);
//             this.color = color;
//             setFont(TEXT_FONT.deriveFont(Font.BOLD, 14f));
//             setForeground(Color.WHITE);
//             setBorder(new EmptyBorder(8, 14, 8, 14));
//             setContentAreaFilled(false);
//             setFocusPainted(false);
//             setRolloverEnabled(true);
//             setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
//         }

//         @Override
//         protected void paintComponent(Graphics g) {
//             Graphics2D g2 = (Graphics2D) g.create();
//             g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
//             boolean active = getModel().isRollover() || isFocusOwner();
//             g2.setColor(active ? color.darker() : color);
//             if (active && getForeground().equals(ACCENT)) {
//                 g2.setColor(new Color(208, 222, 248));
//             }
//             g2.fillRoundRect(0, 0, getWidth(), getHeight(), 20, 20);
//             g2.dispose();
//             super.paintComponent(g);
//         }
//     }

//     public static void main(String[] args) {
//         SwingUtilities.invokeLater(ChatbotGUI::new);
//     }
// }








import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.plaf.basic.BasicScrollBarUI;
import java.awt.*;
import java.awt.datatransfer.StringSelection;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class ChatbotGUI extends JFrame {

    // Theme colors (set by applyTheme)
    private Color bg, panel, botBubble, text, muted;
    private static final Color VIOLET = new Color(124, 92, 255);
    private static final Color CYAN = new Color(0, 190, 215);
    private static final Font FONT = new Font("Segoe UI", Font.PLAIN, 15);
    private static final Font CODE = new Font(Font.MONOSPACED, Font.PLAIN, 14);

    private static class Message {
        final String text, time;
        final boolean fromUser;

        Message(String text, boolean fromUser) {
            this.text = text;
            this.fromUser = fromUser;
            this.time = LocalTime.now().format(DateTimeFormatter.ofPattern("hh:mm a"));
        }
    }

    private final ChatbotLogic chatbot = new ChatbotLogic();
    private final List<Message> history = new ArrayList<>();
    private boolean dark = true;
    private String lastQuestion = "";
    private javax.swing.Timer typingTimer; // not null while the bot is "typing"
    private JPanel messages;
    private JScrollPane scroll;
    private JTextField input;

    public ChatbotGUI() {
        setTitle("C Language AI Chatbot");
        setSize(900, 700);
        setMinimumSize(new Dimension(760, 560));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        history.add(welcome());
        buildUI();
        setVisible(true);
        input.requestFocusInWindow();
    }

    private Message welcome() {
        return new Message("Hello! I am your C programming assistant.\nPick a topic or type your question.", false);
    }

    private void applyTheme() {
        bg = dark ? new Color(13, 15, 26) : new Color(242, 244, 250);
        panel = dark ? new Color(22, 25, 42) : Color.WHITE;
        botBubble = dark ? new Color(32, 37, 61) : Color.WHITE;
        text = dark ? new Color(232, 235, 250) : new Color(28, 32, 48);
        muted = dark ? new Color(137, 145, 180) : new Color(105, 112, 135);
    }

    // Builds the whole window; called again when the theme changes
    private void buildUI() {
        applyTheme();
        JPanel root = new JPanel(new BorderLayout());
        JPanel center = new JPanel(new BorderLayout());
        center.add(createHeader(), BorderLayout.NORTH);
        center.add(createChatArea(), BorderLayout.CENTER);
        center.add(createInputBar(), BorderLayout.SOUTH);
        root.add(createSidebar(), BorderLayout.WEST);
        root.add(center, BorderLayout.CENTER);
        setContentPane(root);
        history.forEach(this::showMessage);
        revalidate();
        repaint();
    }

    private JPanel createSidebar() {
        JPanel side = new JPanel(new BorderLayout());
        side.setBackground(panel);
        side.setPreferredSize(new Dimension(200, 0));
        side.setBorder(new EmptyBorder(18, 14, 18, 14));

        JPanel top = new JPanel(new GridLayout(0, 1, 0, 8));
        top.setOpaque(false);
        JLabel logo = new JLabel("{ C } AI", JLabel.CENTER);
        logo.setFont(new Font(Font.MONOSPACED, Font.BOLD, 24));
        logo.setForeground(CYAN);
        top.add(logo);
        top.add(button("+ New chat", VIOLET, Color.WHITE, () -> {
            if (typingTimer != null) return;
            history.clear();
            history.add(welcome());
            buildUI();
        }));
        JLabel label = new JLabel("Topics");
        label.setForeground(muted);
        top.add(label);
        for (String topic : new String[]{"Pointer", "Array", "Loop", "Function", "Structure", "String"}) {
            top.add(button(topic, botBubble, text, () -> ask("What is " + topic.toLowerCase() + "?")
            ));
        }

        JPanel bottom = new JPanel(new GridLayout(0, 1, 0, 8));
        bottom.setOpaque(false);
        bottom.add(button("Save chat", botBubble, text, this::saveChat));
        bottom.add(button(dark ? "Light mode" : "Dark mode", botBubble, text, () -> {
            if (typingTimer != null) return;
            dark = !dark;
            buildUI();
        }));

        side.add(top, BorderLayout.NORTH);
        side.add(bottom, BorderLayout.SOUTH);
        return side;
    }

    private JPanel createHeader() {
        JPanel header = new JPanel(new GridLayout(2, 1)) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g;
                g2.setPaint(new GradientPaint(0, 0, VIOLET, getWidth(), 0, CYAN));
                g2.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        header.setBorder(new EmptyBorder(12, 20, 12, 20));
        JLabel title = new JLabel("C Language AI Assistant");
        title.setFont(FONT.deriveFont(Font.BOLD, 20f));
        title.setForeground(Color.WHITE);
        JLabel status = new JLabel("Online and ready to help");
        status.setForeground(Color.WHITE);
        header.add(title);
        header.add(status);
        return header;
    }

    private JScrollPane createChatArea() {
        messages = new JPanel();
        messages.setLayout(new BoxLayout(messages, BoxLayout.Y_AXIS));
        messages.setOpaque(false);
        JPanel wrapper = new JPanel(new BorderLayout());
        wrapper.setBackground(bg);
        wrapper.setBorder(new EmptyBorder(10, 16, 10, 16));
        wrapper.add(messages, BorderLayout.NORTH);

        scroll = new JScrollPane(wrapper);
        scroll.setBorder(null);
        scroll.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        JScrollBar bar = scroll.getVerticalScrollBar();
        bar.setUnitIncrement(16);
        bar.setPreferredSize(new Dimension(8, 0));
        bar.setUI(new BasicScrollBarUI() {
            @Override
            protected void configureScrollBarColors() {
                thumbColor = muted;
                trackColor = bg;
            }

            @Override
            protected JButton createDecreaseButton(int o) { return emptyButton(); }

            @Override
            protected JButton createIncreaseButton(int o) { return emptyButton(); }

            private JButton emptyButton() {
                JButton b = new JButton();
                b.setPreferredSize(new Dimension(0, 0));
                return b;
            }
        });
        return scroll;
    }

    private JPanel createInputBar() {
        JPanel bar = new JPanel(new BorderLayout(10, 4));
        bar.setBackground(panel);
        bar.setBorder(new EmptyBorder(14, 16, 8, 16));

        input = new JTextField();
        input.setFont(FONT);
        input.setBackground(botBubble);
        input.setForeground(text);
        input.setCaretColor(CYAN);
        input.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(VIOLET, 1, true), new EmptyBorder(10, 12, 10, 12)));
        input.addActionListener(e -> ask(input.getText()));
        // Up arrow brings back the last question
        input.getInputMap().put(KeyStroke.getKeyStroke("UP"), "last");
        input.getActionMap().put("last", new AbstractAction() {
            public void actionPerformed(java.awt.event.ActionEvent e) {
                input.setText(lastQuestion);
            }
        });

        JLabel hint = new JLabel("Enter to send, Up arrow for your last question");
        hint.setFont(FONT.deriveFont(12f));
        hint.setForeground(muted);

        bar.add(input, BorderLayout.CENTER);
        bar.add(button("Send", VIOLET, Color.WHITE, () -> ask(input.getText())), BorderLayout.EAST);
        bar.add(hint, BorderLayout.SOUTH);
        return bar;
    }

    private void ask(String question) {
        question = question.trim();
        if (question.isEmpty() || typingTimer != null) return;

        lastQuestion = question;
        input.setText("");
        add(new Message(question, true));

        JLabel typing = new JLabel("Bot is typing");
        typing.setForeground(CYAN);
        typing.setFont(FONT);
        typing.setAlignmentX(0.5f);
        messages.add(typing);
        refresh();

        final String asked = question;
        final int[] ticks = {0};
        typingTimer = new javax.swing.Timer(250, e -> {
            ticks[0]++;
            typing.setText("Bot is typing" + "...".substring(0, ticks[0] % 4));
            if (ticks[0] == 4) {
                typingTimer.stop();
                typingTimer = null;
                messages.remove(typing);
                add(new Message(chatbot.getResponse(asked), false));
            }
        });
        typingTimer.start();
    }

    private void add(Message m) {
        history.add(m);
        showMessage(m);
        refresh();
    }

    private void showMessage(Message m) {
        boolean code = !m.fromUser && (m.text.contains("#include") || m.text.contains(";\n"));
        JTextArea area = new JTextArea(m.text);
        area.setEditable(false);
        area.setOpaque(false);
        area.setLineWrap(true);
        area.setWrapStyleWord(true);
        area.setFont(code ? CODE : FONT);
        area.setForeground(m.fromUser ? Color.WHITE : text);

        int width = 0;
        for (String line : m.text.split("\n")) {
            width = Math.max(width, area.getFontMetrics(area.getFont()).stringWidth(line) + 4);
        }
        width = Math.min(width, 420);
        area.setSize(width, Short.MAX_VALUE);
        area.setPreferredSize(new Dimension(width, area.getPreferredSize().height));

        JPanel bubble = new JPanel(new BorderLayout()) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(m.fromUser ? VIOLET : botBubble);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 24, 24);
                g2.dispose();
            }
        };
        bubble.setOpaque(false);
        bubble.setBorder(new EmptyBorder(11, 15, 11, 15));
        bubble.add(area);

        JPanel footer = new JPanel(new FlowLayout(m.fromUser ? FlowLayout.RIGHT : FlowLayout.LEFT, 6, 2));
        footer.setOpaque(false);
        JLabel who = new JLabel((m.fromUser ? "You, " : "Bot, ") + m.time);
        who.setFont(FONT.deriveFont(11f));
        who.setForeground(muted);
        footer.add(who);
        if (!m.fromUser) {
            JButton copy = button("Copy", bg, CYAN, () -> Toolkit.getDefaultToolkit()
                    .getSystemClipboard().setContents(new StringSelection(m.text), null));
            copy.setFont(FONT.deriveFont(11f));
            copy.setBorder(new EmptyBorder(2, 6, 2, 6));
            footer.add(copy);
        }

        JPanel column = new JPanel(new BorderLayout());
        column.setOpaque(false);
        column.add(bubble);
        column.add(footer, BorderLayout.SOUTH);

        JPanel row = new JPanel(new BorderLayout()) {
            @Override
            public Dimension getMaximumSize() {
                return new Dimension(Integer.MAX_VALUE, getPreferredSize().height);
            }
        };
        row.setOpaque(false);
        row.setBorder(new EmptyBorder(4, 0, 4, 0));
        row.add(column, m.fromUser ? BorderLayout.EAST : BorderLayout.WEST);
        messages.add(row);
    }

    private void refresh() {
        messages.revalidate();
        messages.repaint();
        SwingUtilities.invokeLater(() ->
                scroll.getVerticalScrollBar().setValue(scroll.getVerticalScrollBar().getMaximum()));
    }

    private void saveChat() {
        JFileChooser chooser = new JFileChooser();
        chooser.setSelectedFile(new File("chat.txt"));
        if (chooser.showSaveDialog(this) != JFileChooser.APPROVE_OPTION) return;

        List<String> lines = new ArrayList<>();
        for (Message m : history) {
            lines.add("[" + m.time + "] " + (m.fromUser ? "You: " : "Bot: ") + m.text);
        }
        try {
            Files.write(chooser.getSelectedFile().toPath(), lines);
            JOptionPane.showMessageDialog(this, "Chat saved.");
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this, "Could not save the chat: " + ex.getMessage());
        }
    }

    // Rounded button with a hover effect
    private JButton button(String label, Color color, Color textColor, Runnable action) {
        JButton b = new JButton(label) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(getModel().isRollover() ? new Color(90, 105, 190) : color);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 18, 18);
                g2.dispose();
                setForeground(getModel().isRollover() ? Color.WHITE : textColor);
                super.paintComponent(g);
            }
        };
        b.setFont(FONT.deriveFont(Font.BOLD, 14f));
        b.setForeground(textColor);
        b.setBorder(new EmptyBorder(8, 14, 8, 14));
        b.setContentAreaFilled(false);
        b.setFocusPainted(false);
        b.setRolloverEnabled(true);
        b.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        b.addActionListener(e -> action.run());
        return b;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(ChatbotGUI::new);
    }
}
