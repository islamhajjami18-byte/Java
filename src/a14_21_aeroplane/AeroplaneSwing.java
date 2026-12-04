/*
* AeroplaneSwing.java
*
* This is free software; you can redistribute it and/or
* modify it under the terms of the GNU Lesser General Public
* License as published by the Free Software Foundation v3.
*
* @see <a href="http://www.gnu.org/licenses/gpl.html">GNU License</a> for more information.
*
* Copyright (c) Joan Seculi <a href="mailto:joan.seculi@gmail.com">Joan Seculi</a>
*/
package a14_21_aeroplane;

import javax.swing.*;
import javax.swing.border.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.text.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.geom.*;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * AeroplaneSwing.java - Modern flight time GUI.
 * Uses the student's flightTime method to verify the exercise.
 */
public class AeroplaneSwing extends JFrame {

    private static final Color ACCENT = new Color(2, 132, 199);
    private static final Color ACCENT_DARK = new Color(3, 105, 161);
    private static final Color ACCENT_SOFT = new Color(240, 249, 255);
    private static final Color ACCENT_BORDER = new Color(186, 230, 253);
    private static final Color HEADER_START = new Color(15, 23, 42);
    private static final Color HEADER_END = new Color(2, 132, 199);
    private static final Color SECONDARY = new Color(100, 116, 139);
    private static final Color DANGER = new Color(220, 38, 38);
    private static final Color DARK = new Color(15, 23, 42);
    private static final Color BORDER = new Color(226, 232, 240);
    private static final Color BG = new Color(248, 250, 252);

    private static final DecimalFormat DF;

    static {
        DecimalFormatSymbols symbols = DecimalFormatSymbols.getInstance(Locale.ENGLISH);
        DF = new DecimalFormat("#,##0.##", symbols);
    }

    private final JTextField distanceField;
    private final JTextField speedField;
    private final JButton calculateButton;
    private final JButton clearButton;
    private final JLabel resultLabel;
    private final JLabel detailsLabel;
    private final JLabel errorLabel;
    private final ClockPanel clockPanel;

    public AeroplaneSwing() {
        distanceField = createNumberField("e.g. 1200");
        speedField = createNumberField("e.g. 800");
        calculateButton = createStyledButton("Calculate", ACCENT);
        clearButton = createOutlineButton("Clear", ACCENT_DARK);
        resultLabel = new JLabel("--:--");
        detailsLabel = new JLabel(" ");
        errorLabel = new JLabel(" ");
        clockPanel = new ClockPanel();

        setTitle("Aeroplane Flight Time");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setResizable(true);
        getContentPane().setBackground(BG);

        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(BG);
        mainPanel.setBorder(BorderFactory.createEmptyBorder(0, 0, 16, 0));

        mainPanel.add(createHeaderPanel(), BorderLayout.NORTH);
        mainPanel.add(createContentPanel(), BorderLayout.CENTER);

        setContentPane(mainPanel);
        pack();
        setSize(880, 660);
        setMinimumSize(new Dimension(760, 600));
        setLocationRelativeTo(null);

        KeyAdapter enter = new KeyAdapter() {
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                    doCalculate();
                }
            }
        };
        distanceField.addKeyListener(enter);
        speedField.addKeyListener(enter);

        DocumentListener clearOnEdit = new DocumentListener() {
            public void insertUpdate(DocumentEvent e) {
                doClearPreview();
            }

            public void removeUpdate(DocumentEvent e) {
                doClearPreview();
            }

            public void changedUpdate(DocumentEvent e) {
                doClearPreview();
            }
        };
        distanceField.getDocument().addDocumentListener(clearOnEdit);
        speedField.getDocument().addDocumentListener(clearOnEdit);

        calculateButton.addActionListener(e -> doCalculate());
        clearButton.addActionListener(e -> doClear());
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
                g2.fillRoundRect(getWidth() - 210, 26, 160, 62, 14, 14);

                AffineTransform old = g2.getTransform();
                g2.translate(getWidth() - 180, 40);
                Path2D plane = new Path2D.Double();
                plane.moveTo(0, 16);
                plane.lineTo(64, 0);
                plane.lineTo(40, 22);
                plane.lineTo(48, 38);
                plane.lineTo(30, 26);
                plane.lineTo(16, 40);
                plane.lineTo(20, 22);
                plane.closePath();
                g2.setColor(new Color(255, 255, 255, 90));
                g2.fill(plane);
                g2.setTransform(old);
                g2.dispose();
            }
        };
        header.setLayout(new BoxLayout(header, BoxLayout.Y_AXIS));
        header.setOpaque(false);
        header.setBorder(BorderFactory.createEmptyBorder(25, 30, 25, 30));
        header.setAlignmentX(Component.LEFT_ALIGNMENT);
        header.setMaximumSize(new Dimension(Integer.MAX_VALUE, 150));

        JLabel badge = new JLabel("EXERCISE 14.21");
        badge.setFont(new Font("Segoe UI", Font.BOLD, 11));
        badge.setForeground(new Color(224, 242, 254));
        badge.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel title = new JLabel("Aeroplane Flight Time");
        title.setFont(new Font("Segoe UI", Font.BOLD, 26));
        title.setForeground(Color.WHITE);
        title.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel subtitle = new JLabel("Calculate the flight time from distance and speed");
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
        content.setBorder(BorderFactory.createEmptyBorder(18, 24, 8, 24));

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
        content.add(createResultCard(), gbc);

        return content;
    }

    private JPanel createInputCard() {
        JPanel card = new JPanel(new GridBagLayout());
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(BORDER, 1),
            BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(4, 0, 0, 0, ACCENT),
                BorderFactory.createEmptyBorder(18, 20, 18, 20)
            )
        ));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.weightx = 1.0;
        gbc.fill = GridBagConstraints.HORIZONTAL;

        gbc.gridy = 0;
        gbc.insets = new Insets(0, 0, 14, 0);
        JLabel title = new JLabel("Flight data");
        title.setFont(new Font("Segoe UI", Font.BOLD, 16));
        title.setForeground(DARK);
        card.add(title, gbc);

        gbc.gridy = 1;
        gbc.insets = new Insets(0, 0, 0, 0);
        card.add(createLabel("Distance (km)"), gbc);

        gbc.gridy = 2;
        gbc.insets = new Insets(0, 0, 16, 0);
        card.add(distanceField, gbc);

        gbc.gridy = 3;
        gbc.insets = new Insets(0, 0, 0, 0);
        card.add(createLabel("Speed (km/h)"), gbc);

        gbc.gridy = 4;
        gbc.insets = new Insets(0, 0, 18, 0);
        card.add(speedField, gbc);

        gbc.gridy = 5;
        gbc.insets = new Insets(0, 0, 10, 0);
        card.add(createButtonsRow(), gbc);

        errorLabel.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        errorLabel.setForeground(DANGER);
        errorLabel.setHorizontalAlignment(SwingConstants.CENTER);
        gbc.gridy = 6;
        gbc.insets = new Insets(0, 0, 12, 0);
        card.add(errorLabel, gbc);

        JLabel methodNote = new JLabel("<html>The result is calculated by "
                + "<font face='Consolas'>flightTime(distance, speed)</font>.</html>");
        methodNote.setFont(new Font("Segoe UI", Font.PLAIN, 10));
        methodNote.setForeground(SECONDARY);
        gbc.gridy = 7;
        gbc.insets = new Insets(0, 0, 0, 0);
        card.add(methodNote, gbc);

        gbc.gridy = 8;
        gbc.weighty = 1.0;
        gbc.fill = GridBagConstraints.BOTH;
        card.add(Box.createVerticalGlue(), gbc);

        return card;
    }

    private JPanel createButtonsRow() {
        JPanel row = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 0));
        row.setBackground(Color.WHITE);
        row.add(calculateButton);
        row.add(clearButton);
        return row;
    }

    private JPanel createResultCard() {
        JPanel card = new JPanel(new GridBagLayout());
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(BORDER, 1),
            BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(4, 0, 0, 0, ACCENT),
                BorderFactory.createEmptyBorder(18, 20, 18, 20)
            )
        ));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.weightx = 1.0;
        gbc.fill = GridBagConstraints.HORIZONTAL;

        gbc.gridy = 0;
        gbc.insets = new Insets(0, 0, 8, 0);
        JLabel title = new JLabel("Flight time");
        title.setFont(new Font("Segoe UI", Font.BOLD, 16));
        title.setForeground(DARK);
        card.add(title, gbc);

        resultLabel.setFont(new Font(Font.MONOSPACED, Font.BOLD, 44));
        resultLabel.setForeground(ACCENT_DARK);
        resultLabel.setHorizontalAlignment(SwingConstants.CENTER);
        gbc.gridy = 1;
        gbc.insets = new Insets(0, 0, 4, 0);
        card.add(resultLabel, gbc);

        detailsLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        detailsLabel.setForeground(SECONDARY);
        detailsLabel.setHorizontalAlignment(SwingConstants.CENTER);
        gbc.gridy = 2;
        gbc.insets = new Insets(0, 0, 12, 0);
        card.add(detailsLabel, gbc);

        gbc.gridy = 3;
        gbc.insets = new Insets(0, 0, 0, 0);
        card.add(clockPanel, gbc);

        return card;
    }

    private void doCalculate() {
        double distance;
        double speed;
        try {
            distance = parseField(distanceField, "distance");
            speed = parseField(speedField, "speed");
        } catch (NumberFormatException e) {
            showError(e.getMessage());
            return;
        }

        if (distance <= 0) {
            showError("Distance must be greater than 0");
            return;
        }
        if (speed <= 0) {
            showError("Speed must be greater than 0");
            return;
        }

        Aeroplane aeroplane = new Aeroplane();
        String time = aeroplane.flightTime(distance, speed);
        if (time == null || time.trim().isEmpty()) {
            showError("flightTime returned an empty result");
            return;
        }

        resultLabel.setForeground(ACCENT_DARK);
        resultLabel.setText(time);
        detailsLabel.setText("Distance: " + DF.format(distance) + " km   \u00B7   Speed: "
                + DF.format(speed) + " km/h");
        errorLabel.setText(" ");

        Matcher matcher = Pattern.compile("(\\d+)\\s*:\\s*(\\d+)").matcher(time.trim());
        if (matcher.matches()) {
            int hours = Integer.parseInt(matcher.group(1));
            int minutes = Integer.parseInt(matcher.group(2));
            clockPanel.setTime(hours, minutes);
        } else {
            clockPanel.clear();
        }
    }

    private double parseField(JTextField field, String name) {
        String text = field.getText().trim().replace(',', '.');
        if (text.isEmpty()) {
            throw new NumberFormatException("Enter the " + name);
        }
        double value;
        try {
            value = Double.parseDouble(text);
        } catch (NumberFormatException e) {
            throw new NumberFormatException("Invalid " + name);
        }
        if (!Double.isFinite(value)) {
            throw new NumberFormatException("Invalid " + name);
        }
        return value;
    }

    private void showError(String message) {
        resultLabel.setForeground(DANGER);
        resultLabel.setText("--:--");
        detailsLabel.setText(" ");
        errorLabel.setText(message);
        clockPanel.clear();
    }

    private void doClearPreview() {
        resultLabel.setForeground(ACCENT_DARK);
        resultLabel.setText("--:--");
        detailsLabel.setText(" ");
        errorLabel.setText(" ");
        clockPanel.clear();
    }

    private void doClear() {
        distanceField.setText("");
        speedField.setText("");
        doClearPreview();
        distanceField.requestFocus();
    }

   

    private JLabel createLabel(String text) {
        JLabel label = new JLabel(text);
        label.setFont(new Font("Segoe UI", Font.BOLD, 11));
        label.setForeground(SECONDARY);
        label.setAlignmentX(Component.LEFT_ALIGNMENT);
        label.setBorder(BorderFactory.createEmptyBorder(0, 0, 4, 0));
        return label;
    }

    private JTextField createNumberField(String placeholder) {
        JTextField field = new JTextField() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                if (getText().isEmpty() && !hasFocus()) {
                    Graphics2D g2 = (Graphics2D) g.create();
                    g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
                    g2.setColor(new Color(148, 163, 184));
                    g2.setFont(getFont().deriveFont(Font.ITALIC));
                    Insets insets = getInsets();
                    g2.drawString(placeholder, insets.left + 5, getHeight() / 2 + 6);
                    g2.dispose();
                }
            }
        };
        field.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 18));
        field.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(BORDER, 1),
            BorderFactory.createEmptyBorder(9, 12, 9, 12)
        ));
        field.setMaximumSize(new Dimension(Integer.MAX_VALUE, 44));
        field.setAlignmentX(Component.LEFT_ALIGNMENT);

        ((AbstractDocument) field.getDocument()).setDocumentFilter(new DocumentFilter() {
            @Override
            public void insertString(FilterBypass fb, int offset, String string, AttributeSet attr)
                    throws BadLocationException {
                replace(fb, offset, 0, string, attr);
            }

            @Override
            public void replace(FilterBypass fb, int offset, int length, String string, AttributeSet attr)
                    throws BadLocationException {
                String input = string == null ? "" : string;
                for (int i = 0; i < input.length(); i++) {
                    char c = input.charAt(i);
                    if (!(Character.isDigit(c) || c == '.' || c == ',' || c == '-'
                            || c == '+' || c == 'e' || c == 'E')) {
                        return;
                    }
                }
                int currentLength = fb.getDocument().getLength();
                int allowed = 20 - (currentLength - length);
                if (allowed <= 0) {
                    if (length > 0) {
                        fb.remove(offset, length);
                    }
                    return;
                }
                if (input.length() > allowed) {
                    input = input.substring(0, allowed);
                }
                super.replace(fb, offset, length, input, attr);
            }
        });
        return field;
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
        btn.setOpaque(false);
        btn.setBorderPainted(false);
        btn.setContentAreaFilled(false);
        btn.setFocusPainted(false);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.setPreferredSize(new Dimension(124, 42));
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
        btn.setOpaque(false);
        btn.setBorderPainted(false);
        btn.setContentAreaFilled(false);
        btn.setFocusPainted(false);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.setPreferredSize(new Dimension(124, 42));
        return btn;
    }

    private class ClockPanel extends JPanel {

        private int hours;
        private int minutes;
        private boolean hasTime;

        ClockPanel() {
            setOpaque(false);
            setPreferredSize(new Dimension(320, 250));
        }

        void setTime(int hours, int minutes) {
            this.hours = hours;
            this.minutes = minutes;
            this.hasTime = true;
            repaint();
        }

        void clear() {
            this.hasTime = false;
            repaint();
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);

            int w = getWidth();
            int h = getHeight();
            if (w <= 0 || h <= 0) {
                g2.dispose();
                return;
            }

            g2.setColor(ACCENT_SOFT);
            g2.fillRoundRect(0, 0, w, h, 16, 16);

            int diameter = Math.min(w - 70, h - 60);
            int cx = w / 2;
            int cy = h / 2 - 2;
            int radius = diameter / 2;

            g2.setColor(Color.WHITE);
            g2.fillOval(cx - radius, cy - radius, diameter, diameter);
            g2.setColor(ACCENT_BORDER);
            g2.setStroke(new BasicStroke(3f));
            g2.drawOval(cx - radius, cy - radius, diameter, diameter);

            for (int i = 0; i < 12; i++) {
                double angle = Math.toRadians(i * 30 - 90);
                int outer = radius - 5;
                int inner = radius - (i % 3 == 0 ? 15 : 10);
                int x1 = cx + (int) (Math.cos(angle) * inner);
                int y1 = cy + (int) (Math.sin(angle) * inner);
                int x2 = cx + (int) (Math.cos(angle) * outer);
                int y2 = cy + (int) (Math.sin(angle) * outer);
                g2.setColor(i % 3 == 0 ? ACCENT : new Color(203, 213, 225));
                g2.setStroke(new BasicStroke(i % 3 == 0 ? 2.5f : 1.5f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
                g2.drawLine(x1, y1, x2, y2);
            }

            if (hasTime) {
                int displayHour = Math.floorMod(hours, 12);
                double minuteAngle = Math.toRadians(minutes * 6 - 90);
                double hourAngle = Math.toRadians((displayHour + minutes / 60.0) * 30 - 90);

                drawHand(g2, cx, cy, hourAngle, (int) (radius * 0.5), 5f, DARK);
                drawHand(g2, cx, cy, minuteAngle, (int) (radius * 0.74), 3f, ACCENT_DARK);

                g2.setColor(ACCENT_DARK);
                g2.fillOval(cx - 5, cy - 5, 10, 10);

                String label = String.format("%02d:%02d", hours, minutes);
                g2.setFont(new Font(Font.MONOSPACED, Font.BOLD, 13));
                g2.setColor(SECONDARY);
                FontMetrics fm = g2.getFontMetrics();
                g2.drawString(label, cx - fm.stringWidth(label) / 2, cy + radius + 24);
            } else {
                drawHand(g2, cx, cy, Math.toRadians(-90), (int) (radius * 0.5), 5f, new Color(203, 213, 225));
                drawHand(g2, cx, cy, Math.toRadians(-90), (int) (radius * 0.74), 3f, new Color(203, 213, 225));
                g2.setColor(new Color(203, 213, 225));
                g2.fillOval(cx - 5, cy - 5, 10, 10);

                String label = "Press Calculate";
                g2.setFont(new Font("Segoe UI", Font.PLAIN, 11));
                g2.setColor(SECONDARY);
                FontMetrics fm = g2.getFontMetrics();
                g2.drawString(label, cx - fm.stringWidth(label) / 2, cy + radius + 24);
            }

            g2.dispose();
        }

        private void drawHand(Graphics2D g2, int cx, int cy, double angle,
                int length, float width, Color color) {
            int x = cx + (int) (Math.cos(angle) * length);
            int y = cy + (int) (Math.sin(angle) * length);
            g2.setColor(color);
            g2.setStroke(new BasicStroke(width, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
            g2.drawLine(cx, cy, x, y);
        }
    }

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) {}

        SwingUtilities.invokeLater(() -> {
            AeroplaneSwing app = new AeroplaneSwing();
            app.setVisible(true);
        });
    }
}