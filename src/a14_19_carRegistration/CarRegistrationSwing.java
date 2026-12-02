/*
* CarRegistrationSwing.java
*
* This is free software; you can redistribute it and/or
* modify it under the terms of the GNU Lesser General Public
* License as published by the Free Software Foundation v3.
*
* @see <a href="http://www.gnu.org/licenses/gpl.html">GNU License</a> for more information.
*
* Copyright (c) Joan Seculi <a href="mailto:joan.seculi@gmail.com">Joan Seculi</a>
*/
package a14_19_carRegistration;

import javax.swing.*;
import javax.swing.border.*;
import javax.swing.event.*;
import javax.swing.text.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.geom.*;

/**
 * CarRegistrationSwing.java - Visual test harness for the CarRegistration class.
 *
 * <p>The student only has to implement one method:</p>
 *
 * <pre>public boolean isValid(String str)</pre>
 *
 * <p>This window calls that method and shows the result. It also draws the
 * registration as four digit boxes followed by three letter boxes, so it is
 * easy to see which position is wrong.</p>
 */
public class CarRegistrationSwing extends JFrame {

    private static final Color ACCENT = new Color(2, 132, 199);
    private static final Color ACCENT_DARK = new Color(3, 105, 161);
    private static final Color ACCENT_SOFT = new Color(240, 249, 255);
    private static final Color ACCENT_BORDER = new Color(186, 230, 253);
    private static final Color HEADER_START = new Color(15, 23, 42);
    private static final Color HEADER_END = new Color(2, 132, 199);
    private static final Color DIGIT_COLOR = new Color(37, 99, 235);
    private static final Color LETTER_COLOR = new Color(5, 150, 105);
    private static final Color VALID_COLOR = new Color(22, 163, 74);
    private static final Color INVALID_COLOR = new Color(225, 29, 72);
    private static final Color SECONDARY = new Color(100, 116, 139);
    private static final Color DARK = new Color(15, 23, 42);
    private static final Color BORDER = new Color(203, 213, 225);
    private static final Color BG = new Color(248, 250, 252);

    private static final String[] EXAMPLES = {
        "Choose an example...",
        "Valid Â· 1234BCD",
        "Valid Â· 0000BBB",
        "Valid Â· 1234BCX",
        "Invalid vowel A Â· 1234ABC",
        "Invalid letter Q Â· 1234BCQ",
        "Invalid letter Ã‘ Â· 1234BCÃ‘",
        "Digit in letter part Â· 1234BC4",
        "Letter in digit part Â· 12X4BCD",
        "Too short Â· 1234BC"
    };

    private final CarRegistration validator;
    private final JTextField registrationField;
    private final JComboBox<String> exampleCombo;
    private final JButton checkButton;
    private final JButton clearButton;
    private final RegistrationPanel registrationPanel;

    public CarRegistrationSwing() {
        validator = new CarRegistration();
        registrationField = createTextField("e.g. 1234BCD");
        installRegistrationFilter(registrationField);
        exampleCombo = new JComboBox<>(EXAMPLES);
        styleCombo(exampleCombo);
        checkButton = createStyledButton("Check", ACCENT);
        clearButton = createOutlineButton("Clear", ACCENT_DARK);
        registrationPanel = new RegistrationPanel();

        setTitle("Car Registration");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setResizable(true);
        getContentPane().setBackground(BG);

        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(BG);
        mainPanel.add(createHeaderPanel(), BorderLayout.NORTH);
        mainPanel.add(createContentPanel(), BorderLayout.CENTER);
        mainPanel.add(createFooterPanel(), BorderLayout.SOUTH);

        setContentPane(mainPanel);
        pack();
        setSize(1280, 720);
        setLocationRelativeTo(null);

        registrationField.addKeyListener(new KeyAdapter() {
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                    doCheck();
                }
            }
        });

        checkButton.addActionListener(e -> doCheck());
        clearButton.addActionListener(e -> clearAll());
        exampleCombo.addActionListener(e -> loadExample());
    }

    private void updatePreview() {
        // Intencionalment buit: no es mostra cap preview de resultat mentre
        // l'usuari escriu. La comprovaciÃ³ i el dibuix del resultat nomÃ©s es
        // realitzen quan es prem Check.
    }

    private JPanel createHeaderPanel() {
        JPanel header = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
                g2.setPaint(new GradientPaint(0, 0, HEADER_START, getWidth(), getHeight(), HEADER_END));
                g2.fillRect(0, 0, getWidth(), getHeight());

                g2.setColor(new Color(255, 255, 255, 22));
                g2.fillRoundRect(getWidth() - 250, 26, 190, 64, 14, 14);
                g2.setColor(new Color(255, 255, 255, 55));
                g2.setFont(new Font("Consolas", Font.BOLD, 22));
                g2.drawString("1234 BCD", getWidth() - 230, 68);

                g2.setColor(new Color(255, 255, 255, 12));
                g2.fillRoundRect(getWidth() - 310, 42, 190, 64, 14, 14);
                g2.dispose();
            }
        };
        header.setLayout(new BoxLayout(header, BoxLayout.Y_AXIS));
        header.setOpaque(false);
        header.setBorder(BorderFactory.createEmptyBorder(25, 32, 25, 32));

        JLabel badge = new JLabel("EXERCISE 14.19");
        badge.setFont(new Font("Segoe UI", Font.BOLD, 11));
        badge.setForeground(new Color(254, 243, 199));
        badge.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel title = new JLabel("Car Registration");
        title.setFont(new Font("Segoe UI", Font.BOLD, 27));
        title.setForeground(Color.WHITE);
        title.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel subtitle = new JLabel("Validate a car registration: 4 digits followed by 3 allowed letters");
        subtitle.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        subtitle.setForeground(new Color(224, 242, 254));
        subtitle.setAlignmentX(Component.LEFT_ALIGNMENT);

        header.add(badge);
        header.add(Box.createVerticalStrut(5));
        header.add(title);
        header.add(Box.createVerticalStrut(6));
        header.add(subtitle);
        return header;
    }

    private JPanel createContentPanel() {
        JPanel content = new JPanel(new GridBagLayout());
        content.setBackground(BG);
        content.setBorder(BorderFactory.createEmptyBorder(20, 24, 16, 24));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.weightx = 0.42;
        gbc.weighty = 1.0;
        gbc.fill = GridBagConstraints.BOTH;
        gbc.insets = new Insets(0, 0, 0, 16);
        content.add(createInputCard(), gbc);

        gbc.gridx = 1;
        gbc.weightx = 0.58;
        gbc.insets = new Insets(0, 0, 0, 0);
        content.add(createVisualCard(), gbc);

        return content;
    }

    private JPanel createInputCard() {
        JPanel card = new JPanel();
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(BORDER, 1),
            BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(4, 0, 0, 0, ACCENT),
                BorderFactory.createEmptyBorder(18, 20, 18, 20)
            )
        ));

        JLabel title = new JLabel("Registration");
        title.setFont(new Font("Segoe UI", Font.BOLD, 16));
        title.setForeground(DARK);
        title.setAlignmentX(Component.LEFT_ALIGNMENT);
        card.add(title);
        card.add(Box.createVerticalStrut(14));

        card.add(createLabel("Car registration"));
        card.add(registrationField);
        card.add(Box.createVerticalStrut(16));

        card.add(createLabel("Example"));
        card.add(exampleCombo);
        card.add(Box.createVerticalStrut(18));

        JPanel buttonsPanel = new JPanel();
        buttonsPanel.setLayout(new BoxLayout(buttonsPanel, BoxLayout.X_AXIS));
        buttonsPanel.setBackground(Color.WHITE);
        buttonsPanel.setAlignmentX(Component.LEFT_ALIGNMENT);
        buttonsPanel.add(Box.createHorizontalGlue());
        buttonsPanel.add(checkButton);
        buttonsPanel.add(Box.createRigidArea(new Dimension(10, 0)));
        buttonsPanel.add(clearButton);
        buttonsPanel.add(Box.createHorizontalGlue());
        card.add(buttonsPanel);
        card.add(Box.createVerticalStrut(14));

        JLabel methodNote = new JLabel("<html>The final result is calculated by "
                + "<font face='Consolas'>CarRegistration.isValid(str)</font>.</html>");
        methodNote.setFont(new Font("Segoe UI", Font.PLAIN, 10));
        methodNote.setForeground(SECONDARY);
        methodNote.setAlignmentX(Component.LEFT_ALIGNMENT);
        card.add(methodNote);

        card.add(Box.createVerticalGlue());

        JPanel help = new JPanel();
        help.setLayout(new BoxLayout(help, BoxLayout.Y_AXIS));
        help.setBackground(Color.WHITE);
        help.setAlignmentX(Component.LEFT_ALIGNMENT);
        help.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createMatteBorder(1, 0, 0, 0, BORDER),
            BorderFactory.createEmptyBorder(12, 0, 0, 0)
        ));

        JLabel format = new JLabel("<html><b>Format:</b> 4 digits + 3 letters.<br>"
                + "Example: <font face='Consolas'>1234BCD</font></html>");
        format.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        format.setForeground(SECONDARY);
        format.setAlignmentX(Component.LEFT_ALIGNMENT);
        help.add(format);
        help.add(Box.createVerticalStrut(10));

        JLabel allowed = new JLabel("<html><b>Allowed letters:</b><br>"
                + "B C D F G H J K L M N P R S T V W X Y Z</html>");
        allowed.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        allowed.setForeground(LETTER_COLOR);
        allowed.setAlignmentX(Component.LEFT_ALIGNMENT);
        help.add(allowed);
        help.add(Box.createVerticalStrut(6));

        JLabel notAllowed = new JLabel("<html><b>Not allowed:</b> A E I O U Ã‘ Q Ã‡</html>");
        notAllowed.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        notAllowed.setForeground(INVALID_COLOR);
        notAllowed.setAlignmentX(Component.LEFT_ALIGNMENT);
        help.add(notAllowed);

        card.add(help);
        return card;
    }

    private JPanel createVisualCard() {
        JPanel card = new JPanel(new BorderLayout());
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(BORDER, 1),
            BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(4, 0, 0, 0, ACCENT),
                BorderFactory.createEmptyBorder(14, 16, 16, 16)
            )
        ));

        JLabel title = new JLabel("Validation");
        title.setFont(new Font("Segoe UI", Font.BOLD, 16));
        title.setForeground(DARK);
        title.setBorder(BorderFactory.createEmptyBorder(0, 0, 10, 0));
        card.add(title, BorderLayout.NORTH);
        card.add(registrationPanel, BorderLayout.CENTER);

        JLabel legend = new JLabel("<html><font color='#2563eb'>â– </font> digit &nbsp; "
                + "<font color='#059669'>â– </font> allowed letter &nbsp; "
                + "<font color='#e11d48'>â– </font> invalid position</html>");
        legend.setFont(new Font("Segoe UI", Font.PLAIN, 10));
        legend.setForeground(SECONDARY);
        legend.setBorder(BorderFactory.createEmptyBorder(8, 0, 0, 0));
        card.add(legend, BorderLayout.SOUTH);

        return card;
    }

    private JPanel createFooterPanel() {
        JPanel footer = new JPanel(new FlowLayout(FlowLayout.CENTER, 0, 0));
        footer.setBackground(BG);
        footer.setBorder(BorderFactory.createEmptyBorder(0, 24, 14, 24));

        JLabel text = new JLabel("Calls CarRegistration.isValid(str) on the student's implementation.");
        text.setFont(new Font("Segoe UI", Font.PLAIN, 10));
        text.setForeground(SECONDARY);
        footer.add(text);

        return footer;
    }

    private void loadExample() {
        int index = exampleCombo.getSelectedIndex();
        switch (index) {
            case 1:
                setRegistration("1234BCD");
                break;
            case 2:
                setRegistration("0000BBB");
                break;
            case 3:
                setRegistration("1234BCX");
                break;
            case 4:
                setRegistration("1234ABC");
                break;
            case 5:
                setRegistration("1234BCQ");
                break;
            case 6:
                setRegistration("1234BCÃ‘");
                break;
            case 7:
                setRegistration("1234BC4");
                break;
            case 8:
                setRegistration("12X4BCD");
                break;
            case 9:
                setRegistration("1234BC");
                break;
            default:
                return;
        }
        doCheck();
    }

    private void setRegistration(String text) {
        registrationField.setText(text);
        registrationField.setCaretPosition(registrationField.getText().length());
    }

    private void doCheck() {
        String text = registrationField.getText();
        boolean valid = validator.isValid(text);
        String reason = buildReason(text, valid);
        registrationPanel.setResult(text, valid, reason);
    }

    private void clearAll() {
        registrationField.setText("");
        exampleCombo.setSelectedIndex(0);
        registrationPanel.clear();
        registrationField.requestFocus();
    }

    private String buildReason(String text, boolean valid) {
        if (valid) {
            return "The registration follows the 4 digits + 3 letters format.";
        }

        if (text == null || text.length() != 7) {
            int length = text == null ? 0 : text.length();
            return "The registration must have exactly 7 characters. Current length: " + length + ".";
        }

        for (int i = 0; i < 4; i++) {
            char c = text.charAt(i);
            if (c < '0' || c > '9') {
                return "The first four characters must be digits.";
            }
        }

        for (int i = 4; i < 7; i++) {
            char original = text.charAt(i);
            char c = Character.toUpperCase(original);

            if (c == 'Ã‘') {
                return "The letter 'Ã‘' is not allowed.";
            }
            if (c == 'Ã‡') {
                return "The letter 'Ã‡' is not allowed.";
            }
            if (c < 'A' || c > 'Z') {
                return "The last three characters must be letters.";
            }
            if (c == 'A' || c == 'E' || c == 'I' || c == 'O' || c == 'U') {
                return "The letter '" + c + "' is not allowed (vowels are excluded).";
            }
            if (c == 'Q') {
                return "The letter 'Q' is not allowed.";
            }
        }

        return "The registration is not valid.";
    }

    private void installRegistrationFilter(JTextField field) {
        ((AbstractDocument) field.getDocument()).setDocumentFilter(new DocumentFilter() {
            @Override
            public void insertString(FilterBypass fb, int offset, String string,
                    AttributeSet attr) throws BadLocationException {
                replace(fb, offset, 0, string, attr);
            }

            @Override
            public void replace(FilterBypass fb, int offset, int length, String text,
                    AttributeSet attrs) throws BadLocationException {
                String input = text == null ? "" : text;
                StringBuilder filtered = new StringBuilder(input.length());
                for (int i = 0; i < input.length(); i++) {
                    char c = input.charAt(i);
                    filtered.append(Character.isLetter(c) ? Character.toUpperCase(c) : c);
                }

                int currentLength = fb.getDocument().getLength();
                int allowed = 7 - (currentLength - length);

                if (allowed <= 0) {
                    if (length > 0) {
                        fb.remove(offset, length);
                    }
                    return;
                }

                String value = filtered.toString();
                if (value.length() > allowed) {
                    value = value.substring(0, allowed);
                }

                fb.replace(offset, length, value, attrs);
            }
        });
    }

    private JLabel createLabel(String text) {
        JLabel label = new JLabel(text);
        label.setFont(new Font("Segoe UI", Font.BOLD, 11));
        label.setForeground(SECONDARY);
        label.setAlignmentX(Component.LEFT_ALIGNMENT);
        label.setBorder(BorderFactory.createEmptyBorder(0, 0, 4, 0));
        return label;
    }

    private JTextField createTextField(String placeholder) {
        JTextField field = new JTextField() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                if (getText().isEmpty() && !hasFocus()) {
                    Graphics2D g2 = (Graphics2D) g.create();
                    g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING,
                            RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
                    g2.setColor(new Color(148, 163, 184));
                    g2.setFont(getFont().deriveFont(Font.ITALIC));
                    Insets insets = getInsets();
                    g2.drawString(placeholder, insets.left + 5, getHeight() / 2 + 7);
                    g2.dispose();
                }
            }
        };
        field.setFont(new Font("Consolas", Font.BOLD, 20));
        field.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(BORDER, 1),
            BorderFactory.createEmptyBorder(9, 12, 9, 12)
        ));
        field.setMaximumSize(new Dimension(Integer.MAX_VALUE, 46));
        field.setAlignmentX(Component.LEFT_ALIGNMENT);
        return field;
    }

    private void styleCombo(JComboBox<String> combo) {
        combo.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        combo.setBackground(Color.WHITE);
        combo.setForeground(DARK);
        combo.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(BORDER, 1),
            BorderFactory.createEmptyBorder(5, 8, 5, 8)
        ));
        combo.setMaximumSize(new Dimension(Integer.MAX_VALUE, 38));
        combo.setAlignmentX(Component.LEFT_ALIGNMENT);
    }

    private JButton createStyledButton(String text, Color bgColor) {
        JButton btn = new JButton(text) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                Color bg = getModel().isPressed() ? bgColor.darker()
                        : (getModel().isRollover() ? bgColor.brighter() : bgColor);
                g2.setColor(bg);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 8, 8);
                g2.dispose();
                super.paintComponent(g);
            }
        };
        btn.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btn.setForeground(Color.WHITE);
        btn.setBackground(bgColor);
        btn.setBorderPainted(false);
        btn.setContentAreaFilled(false);
        btn.setFocusPainted(false);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.setPreferredSize(new Dimension(118, 40));
        return btn;
    }

    private JButton createOutlineButton(String text, Color color) {
        JButton btn = new JButton(text) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                if (getModel().isRollover()) {
                    g2.setColor(new Color(color.getRed(), color.getGreen(), color.getBlue(), 18));
                    g2.fillRoundRect(0, 0, getWidth(), getHeight(), 8, 8);
                }
                g2.setColor(color);
                g2.setStroke(new BasicStroke(1.5f));
                g2.drawRoundRect(1, 1, getWidth() - 3, getHeight() - 3, 8, 8);
                g2.dispose();
                super.paintComponent(g);
            }
        };
        btn.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btn.setForeground(color);
        btn.setBorderPainted(false);
        btn.setContentAreaFilled(false);
        btn.setFocusPainted(false);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.setPreferredSize(new Dimension(118, 40));
        return btn;
    }

    private class RegistrationPanel extends JPanel {

        private String text = "";
        private boolean hasResult;
        private boolean valid;
        private String reason = "";

        RegistrationPanel() {
            setOpaque(false);
            setBackground(Color.WHITE);
            setPreferredSize(new Dimension(540, 400));
        }

        void setText(String text) {
            this.text = text == null ? "" : text;
            this.hasResult = false;
            this.valid = false;
            this.reason = "";
            repaint();
        }

        void setResult(String text, boolean valid, String reason) {
            this.text = text == null ? "" : text;
            this.hasResult = true;
            this.valid = valid;
            this.reason = reason == null ? "" : reason;
            repaint();
        }

        void clear() {
            this.text = "";
            this.hasResult = false;
            this.valid = false;
            this.reason = "";
            repaint();
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING,
                    RenderingHints.VALUE_TEXT_ANTIALIAS_ON);

            int w = getWidth();
            int h = getHeight();
            if (w <= 0 || h <= 0) {
                g2.dispose();
                return;
            }

            g2.setColor(new Color(248, 250, 252));
            g2.fillRoundRect(0, 0, w, h, 16, 16);
            drawGrid(g2, w, h);
            drawStatus(g2, w);
            drawBoxes(g2, w);
            drawReason(g2, w, h);
            drawFormatNote(g2, w, h);
            g2.dispose();
        }

        private void drawGrid(Graphics2D g2, int w, int h) {
            Shape oldClip = g2.getClip();
            g2.clip(new RoundRectangle2D.Double(0, 0, w, h, 16, 16));
            g2.setColor(new Color(226, 232, 240, 110));
            g2.setStroke(new BasicStroke(1f));
            for (int x = 0; x < w; x += 24) {
                g2.drawLine(x, 0, x, h);
            }
            for (int y = 0; y < h; y += 24) {
                g2.drawLine(0, y, w, y);
            }
            g2.setClip(oldClip);
        }

        private void drawStatus(Graphics2D g2, int w) {
            String status;
            Color color;

            if (!hasResult) {
                status = "WAITING";
                color = SECONDARY;
            } else {
                status = valid ? "VALID" : "NOT VALID";
                color = valid ? VALID_COLOR : INVALID_COLOR;
            }

            g2.setFont(new Font("Segoe UI", Font.BOLD, 12));
            FontMetrics fm = g2.getFontMetrics();
            int pw = fm.stringWidth(status) + 34;
            int ph = 30;
            int px = (w - pw) / 2;
            int py = 18;

            g2.setColor(new Color(color.getRed(), color.getGreen(), color.getBlue(), 24));
            g2.fillRoundRect(px, py, pw, ph, 15, 15);
            g2.setColor(color);
            g2.setStroke(new BasicStroke(1.5f));
            g2.drawRoundRect(px, py, pw, ph, 15, 15);
            g2.drawString(status, px + (pw - fm.stringWidth(status)) / 2, py + 20);
        }

        private void drawBoxes(Graphics2D g2, int w) {
            int boxW = 54;
            int boxH = 64;
            int gap = 8;
            int totalW = 7 * boxW + 6 * gap;
            int startX = (w - totalW) / 2;
            int startY = 76;

            for (int i = 0; i < 7; i++) {
                int x = startX + i * (boxW + gap);
                boolean hasChar = i < text.length();
                char c = hasChar ? text.charAt(i) : 0;
                boolean charValid = hasChar && isValidPosition(i, c);
                Color base = i < 4 ? DIGIT_COLOR : LETTER_COLOR;
                Color stroke = hasChar ? (charValid ? base : INVALID_COLOR)
                        : new Color(203, 213, 225);
                Color fill = hasChar
                        ? new Color(stroke.getRed(), stroke.getGreen(), stroke.getBlue(), 22)
                        : new Color(248, 250, 252);

                g2.setColor(fill);
                g2.fillRoundRect(x, startY, boxW, boxH, 12, 12);
                g2.setColor(stroke);
                g2.setStroke(new BasicStroke(2f));
                g2.drawRoundRect(x, startY, boxW, boxH, 12, 12);

                if (hasChar) {
                    String s = String.valueOf(Character.toUpperCase(c));
                    g2.setFont(new Font("Consolas", Font.BOLD, 26));
                    FontMetrics fm = g2.getFontMetrics();
                    g2.setColor(stroke);
                    g2.drawString(s, x + (boxW - fm.stringWidth(s)) / 2,
                            startY + (boxH + fm.getAscent()) / 2 - 3);
                } else {
                    g2.setFont(new Font("Segoe UI", Font.PLAIN, 20));
                    FontMetrics fm = g2.getFontMetrics();
                    g2.setColor(new Color(148, 163, 184));
                    String s = "Â·";
                    g2.drawString(s, x + (boxW - fm.stringWidth(s)) / 2,
                            startY + (boxH + fm.getAscent()) / 2 - 4);
                }
            }

            int lineY = startY + boxH + 8;
            drawGroup(g2, "4 digits", startX, startX + 4 * boxW + 3 * gap, lineY, DIGIT_COLOR);
            drawGroup(g2, "3 letters", startX + 4 * (boxW + gap), startX + totalW, lineY, LETTER_COLOR);
        }

        private void drawGroup(Graphics2D g2, String label, int start, int end,
                int lineY, Color color) {
            g2.setColor(new Color(color.getRed(), color.getGreen(), color.getBlue(), 130));
            g2.setStroke(new BasicStroke(1.5f));
            g2.drawLine(start, lineY, end, lineY);
            g2.drawLine(start, lineY - 3, start, lineY + 3);
            g2.drawLine(end, lineY - 3, end, lineY + 3);

            g2.setFont(new Font("Segoe UI", Font.BOLD, 10));
            FontMetrics fm = g2.getFontMetrics();
            g2.setColor(color);
            g2.drawString(label, (start + end - fm.stringWidth(label)) / 2, lineY + 16);
        }

        private void drawReason(Graphics2D g2, int w, int h) {
            String message;
            Color color;

            if (!hasResult) {
                message = text.isEmpty()
                        ? "Enter a registration and press Check."
                        : "Press Check to validate the registration.";
                color = SECONDARY;
            } else {
                message = reason;
                color = valid ? VALID_COLOR : INVALID_COLOR;
            }

            drawWrappedText(g2, message, w / 2, 195, w - 80, 12, color);
        }

        private void drawWrappedText(Graphics2D g2, String message, int centerX,
                int startY, int maxWidth, int fontSize, Color color) {
            g2.setFont(new Font("Segoe UI", Font.PLAIN, fontSize));
            g2.setColor(color);
            FontMetrics fm = g2.getFontMetrics();

            String[] words = message.split(" ");
            StringBuilder line = new StringBuilder();
            int y = startY;

            for (String word : words) {
                String candidate = line.length() == 0 ? word : line + " " + word;
                if (fm.stringWidth(candidate) > maxWidth && line.length() > 0) {
                    g2.drawString(line.toString(),
                            centerX - fm.stringWidth(line.toString()) / 2, y);
                    line.setLength(0);
                    line.append(word);
                    y += fm.getHeight();
                } else {
                    line.setLength(0);
                    line.append(candidate);
                }
            }

            if (line.length() > 0) {
                g2.drawString(line.toString(),
                        centerX - fm.stringWidth(line.toString()) / 2, y);
            }
        }

        private void drawFormatNote(Graphics2D g2, int w, int h) {
            int lineY = h - 52;
            g2.setColor(new Color(203, 213, 225));
            g2.setStroke(new BasicStroke(1f));
            g2.drawLine(24, lineY, w - 24, lineY);

            g2.setFont(new Font("Segoe UI", Font.PLAIN, 10));
            FontMetrics fm = g2.getFontMetrics();
            String note = "Format: 4 digits + 3 allowed letters";
            g2.setColor(SECONDARY);
            g2.drawString(note, (w - fm.stringWidth(note)) / 2, h - 28);
        }

        private boolean isValidPosition(int index, char c) {
            if (index < 4) {
                return c >= '0' && c <= '9';
            }

            char u = Character.toUpperCase(c);
            if (u < 'A' || u > 'Z') {
                return false;
            }
            return u != 'A' && u != 'E' && u != 'I' && u != 'O' && u != 'U'
                    && u != 'Q';
        }
    }

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) {
        }

        SwingUtilities.invokeLater(() -> {
            CarRegistrationSwing app = new CarRegistrationSwing();
            app.setVisible(true);
        });
    }
}