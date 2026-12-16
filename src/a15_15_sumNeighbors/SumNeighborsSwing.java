/*
 * SumNeighborsSwing.java
 *
 * This is free software; you can redistribute it and/or
 * modify it under the terms of the GNU Lesser General Public
 * License as published by the Free Software Foundation v3.
 *
 * @see <a href="http://www.gnu.org/licenses/gpl.html">GNU License</a> for more information.
 *
 * Copyright (c) Joan SÃ¨culi <a href="mailto:joan.seculi@gmail.com">Joan SÃ¨culi</a>
 */
package a15_15_sumNeighbors;

import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;

/**
 * Swing visualisation for {@link SumNeighbors}.
 *
 * <p>Shows the fixed 14-position integer array. When a position is entered and
 * CALCULATE is pressed, the selected cell and its i-1 / i+1 neighbours are
 * highlighted and their sum is shown using
 * {@link SumNeighbors#sumNeighbors(int[], int)}.</p>
 */
public class SumNeighborsSwing extends JFrame {

    private static final int[] NUMBERS = { 5, 12, 33, 15, 55, 23, 20, 10, 2, 14, 8, 2, 11, 22 };

    private static final Color PRIMARY = new Color(225, 29, 72);
    private static final Color PRIMARY_DARK = new Color(159, 18, 57);
    private static final Color PRIMARY_SOFT = new Color(255, 241, 242);
    private static final Color PRIMARY_BORDER = new Color(254, 205, 211);
    private static final Color HEADER_START = new Color(76, 5, 25);
    private static final Color HEADER_END = new Color(244, 63, 94);
    private static final Color BG = new Color(241, 245, 249);
    private static final Color SURFACE = Color.WHITE;
    private static final Color BORDER = new Color(226, 232, 240);
    private static final Color INK = new Color(15, 23, 42);
    private static final Color MUTED = new Color(100, 116, 139);
    private static final Color FAINT = new Color(148, 163, 184);
    private static final Color DANGER = new Color(220, 38, 38);

    private final NumberCell[] cells = new NumberCell[NUMBERS.length];
    private final JLabel[] positionLabels = new JLabel[NUMBERS.length];
    private final ResultPanel resultPanel = new ResultPanel();

    private JTextField positionField;

    public SumNeighborsSwing() {
        setTitle("Sum Neighbors");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setResizable(true);
        setMinimumSize(new Dimension(1000, 620));

        JPanel root = new JPanel(new BorderLayout());
        root.setBackground(BG);
        root.add(createHeaderPanel(), BorderLayout.NORTH);
        root.add(createBody(), BorderLayout.CENTER);

        setContentPane(root);
        setSize(1240, 700);
        setLocationRelativeTo(null);

        resetResult();
    }

    private JPanel createHeaderPanel() {
        JPanel header = new JPanel(new BorderLayout(24, 0)) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setPaint(new GradientPaint(0, 0, HEADER_START, getWidth(), getHeight(), HEADER_END));
                g2.fillRect(0, 0, getWidth(), getHeight());
                g2.setColor(new Color(255, 255, 255, 16));
                g2.fillOval(getWidth() - 240, -90, 280, 280);
                g2.dispose();
            }
        };
        header.setOpaque(false);
        header.setBorder(new EmptyBorder(16, 28, 16, 28));

        JPanel texts = new JPanel();
        texts.setOpaque(false);
        texts.setLayout(new BoxLayout(texts, BoxLayout.Y_AXIS));

        JLabel badge = new JLabel("EXERCISE 15.15");
        badge.setFont(new Font("Segoe UI", Font.BOLD, 10));
        badge.setForeground(new Color(255, 228, 230));
        badge.setBorder(new CompoundBorder(
                new LineBorder(new Color(253, 164, 175, 130), 1, true),
                new EmptyBorder(3, 10, 3, 10)));
        badge.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel title = new JLabel("Sum Neighbors");
        title.setFont(new Font("Segoe UI", Font.BOLD, 30));
        title.setForeground(Color.WHITE);
        title.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel subtitle = new JLabel(
                "Select a position and sum the current value plus its i-1 and i+1 neighbours");
        subtitle.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        subtitle.setForeground(new Color(255, 228, 230));
        subtitle.setAlignmentX(Component.LEFT_ALIGNMENT);

        texts.add(badge);
        texts.add(Box.createVerticalStrut(7));
        texts.add(title);
        texts.add(Box.createVerticalStrut(3));
        texts.add(subtitle);

        header.add(texts, BorderLayout.CENTER);
        header.add(new GridBadge(), BorderLayout.EAST);

        return header;
    }

    private JComponent createBody() {
        JPanel body = new JPanel(new BorderLayout(16, 0));
        body.setBackground(BG);
        body.setBorder(new EmptyBorder(16, 24, 20, 24));
        body.add(createArrayCard(), BorderLayout.CENTER);
        body.add(createSearchCard(), BorderLayout.EAST);

        JScrollPane scroll = new JScrollPane(body);
        scroll.setBorder(new EmptyBorder(0, 0, 0, 0));
        scroll.setBackground(BG);
        scroll.getViewport().setBackground(BG);
        scroll.getVerticalScrollBar().setUnitIncrement(18);
        scroll.getHorizontalScrollBar().setUnitIncrement(18);
        return scroll;
    }

    private JPanel createArrayCard() {
        CardPanel card = new CardPanel();
        card.setLayout(new BorderLayout(0, 10));

        JPanel titles = new JPanel();
        titles.setOpaque(false);
        titles.setLayout(new BoxLayout(titles, BoxLayout.Y_AXIS));

        JLabel tag = new JLabel("DATA ARRAY");
        tag.setFont(new Font("Segoe UI", Font.BOLD, 10));
        tag.setForeground(FAINT);
        tag.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel heading = new JLabel(NUMBERS.length + " positions");
        heading.setFont(new Font("Segoe UI", Font.BOLD, 17));
        heading.setForeground(INK);
        heading.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel hint = new JLabel(
                "Fixed data set. The selected position and its i-1 / i+1 neighbours are highlighted.");
        hint.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        hint.setForeground(MUTED);
        hint.setAlignmentX(Component.LEFT_ALIGNMENT);

        titles.add(tag);
        titles.add(Box.createVerticalStrut(4));
        titles.add(heading);
        titles.add(Box.createVerticalStrut(2));
        titles.add(hint);
        card.add(titles, BorderLayout.NORTH);

        JPanel grid = new JPanel(new GridBagLayout());
        grid.setOpaque(false);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(2, 2, 2, 2);

        for (int i = 0; i < NUMBERS.length; i++) {
            gbc.gridx = i;
            gbc.gridy = 0;
            positionLabels[i] = positionLabel(String.valueOf(i));
            grid.add(positionLabels[i], gbc);

            NumberCell cell = new NumberCell(NUMBERS[i]);
            cells[i] = cell;
            gbc.gridy = 1;
            grid.add(cell, gbc);
        }

        JPanel holder = new JPanel(new GridBagLayout());
        holder.setOpaque(false);
        holder.add(grid);
        card.add(holder, BorderLayout.CENTER);

        return card;
    }

    private JLabel positionLabel(String text) {
        JLabel label = new JLabel(text, SwingConstants.CENTER);
        label.setFont(new Font("Segoe UI", Font.BOLD, 10));
        label.setForeground(FAINT);
        label.setPreferredSize(new Dimension(52, 18));
        return label;
    }

    private JPanel createSearchCard() {
        CardPanel card = new CardPanel();
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBorder(new EmptyBorder(18, 18, 18, 18));
        card.setPreferredSize(new Dimension(340, 460));

        JLabel tag = new JLabel("POSITION SELECTOR");
        tag.setFont(new Font("Segoe UI", Font.BOLD, 10));
        tag.setForeground(FAINT);
        tag.setAlignmentX(Component.LEFT_ALIGNMENT);
        card.add(tag);
        card.add(Box.createVerticalStrut(10));

        JPanel row = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        row.setOpaque(false);
        row.setAlignmentX(Component.LEFT_ALIGNMENT);
        row.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));

        JLabel label = new JLabel("Position");
        label.setFont(new Font("Segoe UI", Font.BOLD, 13));
        label.setForeground(INK);

        positionField = new JTextField("0");
        positionField.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        positionField.setForeground(INK);
        positionField.setCaretColor(PRIMARY_DARK);
        positionField.setBackground(SURFACE);
        positionField.setPreferredSize(new Dimension(190, 38));
        positionField.setBorder(new CompoundBorder(
                new LineBorder(BORDER, 1, true),
                new EmptyBorder(8, 12, 8, 12)));
        positionField.addActionListener(e -> calculate());

        row.add(label);
        row.add(positionField);
        card.add(row);
        card.add(Box.createVerticalStrut(12));

        JButton calculateButton = createStyledButton("CALCULATE", PRIMARY, Color.WHITE, false);
        calculateButton.addActionListener(e -> calculate());
        calculateButton.setAlignmentX(Component.LEFT_ALIGNMENT);
        calculateButton.setPreferredSize(new Dimension(300, 44));
        calculateButton.setMaximumSize(new Dimension(Integer.MAX_VALUE, 44));
        card.add(calculateButton);
        card.add(Box.createVerticalStrut(22));

        JLabel resultTag = new JLabel("RESULT");
        resultTag.setFont(new Font("Segoe UI", Font.BOLD, 10));
        resultTag.setForeground(FAINT);
        resultTag.setAlignmentX(Component.LEFT_ALIGNMENT);
        card.add(resultTag);
        card.add(Box.createVerticalStrut(8));

        card.add(resultPanel);
        card.add(Box.createVerticalGlue());

        return card;
    }

    private void calculate() {
        clearHighlights();

        String raw = positionField.getText().trim();
        int position;
        try {
            position = Integer.parseInt(raw);
        } catch (NumberFormatException ex) {
            resultPanel.show("Invalid position", "\"" + raw + "\" is not a number.\nReturned -1.", DANGER);
            return;
        }

        int sum = SumNeighbors.sumNeighbors(NUMBERS, position);

        if (position < 0 || position >= NUMBERS.length) {
            resultPanel.show("Invalid position",
                    "Position must be between 0 and " + (NUMBERS.length - 1) + ".\nReturned -1.", DANGER);
            return;
        }

        cells[position].setState(NumberCell.TARGET);
        positionLabels[position].setForeground(PRIMARY_DARK);

        StringBuilder detail = new StringBuilder("Values summed:\n");
        detail.append("  Current (").append(position).append(") = ")
                .append(NUMBERS[position]).append('\n');

        if (position - 1 >= 0) {
            cells[position - 1].setState(NumberCell.ADJACENT);
            detail.append("  Left    (").append(position - 1).append(") = ")
                    .append(NUMBERS[position - 1]).append('\n');
        }
        if (position + 1 < NUMBERS.length) {
            cells[position + 1].setState(NumberCell.ADJACENT);
            detail.append("  Right   (").append(position + 1).append(") = ")
                    .append(NUMBERS[position + 1]).append('\n');
        }

        detail.append("\nSum = ").append(sum)
                .append("\nsumNeighbors(numbers, ").append(position).append(") = ").append(sum);

        resultPanel.show("Sum at position " + position + " = " + sum, detail.toString(), PRIMARY);
    }

    private void clearHighlights() {
        for (int i = 0; i < positionLabels.length; i++) {
            positionLabels[i].setForeground(FAINT);
        }
        for (int i = 0; i < cells.length; i++) {
            cells[i].setState(NumberCell.NONE);
        }
    }

    private void resetResult() {
        clearHighlights();
        resultPanel.show("Ready", "Enter a position (0 - " + (NUMBERS.length - 1)
                + ") and press CALCULATE.\nThe position and its neighbours will be highlighted.", PRIMARY);
    }

    private static JButton createStyledButton(String text, Color color, Color foreground, boolean outline) {
        JButton button = new JButton(text) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                int w = getWidth();
                int h = getHeight();
                int arc = 12;

                if (outline) {
                    if (isEnabled() && getModel().isRollover()) {
                        g2.setColor(new Color(color.getRed(), color.getGreen(), color.getBlue(), 18));
                        g2.fillRoundRect(0, 0, w - 1, h - 1, arc, arc);
                    }
                    g2.setColor(isEnabled() ? color : FAINT);
                    g2.setStroke(new BasicStroke(1.5f));
                    g2.drawRoundRect(1, 1, w - 3, h - 3, arc, arc);
                } else {
                    Color base = isEnabled() ? color : new Color(203, 213, 225);
                    if (isEnabled() && getModel().isPressed()) {
                        base = color.darker();
                    } else if (isEnabled() && getModel().isRollover()) {
                        base = color.brighter();
                    }
                    g2.setColor(new Color(0, 0, 0, 26));
                    g2.fillRoundRect(0, 3, w, h - 3, arc, arc);
                    g2.setColor(base);
                    g2.fillRoundRect(0, 0, w, h - 3, arc, arc);
                }

                g2.dispose();
                super.paintComponent(g);
            }
        };
        button.setFont(new Font("Segoe UI", Font.BOLD, 14));
        button.setForeground(foreground);
        button.setBorder(new EmptyBorder(9, 20, 11, 20));
        button.setBorderPainted(false);
        button.setContentAreaFilled(false);
        button.setFocusPainted(false);
        button.setRolloverEnabled(true);
        button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        return button;
    }

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) {
        }

        SwingUtilities.invokeLater(() -> new SumNeighborsSwing().setVisible(true));
    }

    private static final class NumberCell extends JPanel {

        static final int NONE = 0;
        static final int ADJACENT = 1;
        static final int TARGET = 2;

        private final int value;
        private int state = NONE;

        NumberCell(int value) {
            this.value = value;
            setOpaque(false);
            setPreferredSize(new Dimension(52, 52));
        }

        void setState(int state) {
            this.state = state;
            repaint();
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            int w = getWidth();
            int h = getHeight();
            int arc = 10;

            if (state == TARGET) {
                g2.setColor(PRIMARY);
                g2.fillRoundRect(0, 0, w - 1, h - 1, arc, arc);
                g2.setColor(PRIMARY_DARK);
                g2.setStroke(new BasicStroke(2f));
                g2.drawRoundRect(1, 1, w - 3, h - 3, arc, arc);
            } else if (state == ADJACENT) {
                g2.setColor(PRIMARY_SOFT);
                g2.fillRoundRect(0, 0, w - 1, h - 1, arc, arc);
                g2.setColor(PRIMARY_BORDER);
                g2.setStroke(new BasicStroke(2f));
                g2.drawRoundRect(1, 1, w - 3, h - 3, arc, arc);
            } else {
                g2.setColor(SURFACE);
                g2.fillRoundRect(0, 0, w - 1, h - 1, arc, arc);
                g2.setColor(BORDER);
                g2.setStroke(new BasicStroke(1f));
                g2.drawRoundRect(0, 0, w - 2, h - 2, arc, arc);
            }

            String text = String.valueOf(value);
            g2.setFont(new Font("Segoe UI", Font.BOLD, 17));
            g2.setColor(state == TARGET ? Color.WHITE : (state == ADJACENT ? PRIMARY_DARK : INK));
            FontMetrics fm = g2.getFontMetrics();
            g2.drawString(text, (w - fm.stringWidth(text)) / 2,
                    (h - fm.getHeight()) / 2 + fm.getAscent());

            g2.dispose();
        }
    }

    private static final class ResultPanel extends JPanel {

        private final JLabel countLabel = new JLabel("Ready");
        private final JTextArea detailArea = new JTextArea();
        private Color accent = PRIMARY;

        ResultPanel() {
            setOpaque(false);
            setLayout(new BorderLayout(0, 8));
            setBorder(new EmptyBorder(14, 16, 14, 16));
            setAlignmentX(Component.LEFT_ALIGNMENT);
            setMaximumSize(new Dimension(Integer.MAX_VALUE, 210));

            countLabel.setFont(new Font("Segoe UI", Font.BOLD, 16));

            detailArea.setEditable(false);
            detailArea.setLineWrap(true);
            detailArea.setWrapStyleWord(true);
            detailArea.setFont(new Font("Consolas", Font.PLAIN, 12));
            detailArea.setOpaque(false);
            detailArea.setBorder(new EmptyBorder(2, 2, 2, 2));

            JScrollPane scroll = new JScrollPane(detailArea);
            scroll.setBorder(new LineBorder(BORDER, 1, true));
            scroll.setOpaque(false);
            scroll.getViewport().setOpaque(false);
            scroll.setPreferredSize(new Dimension(280, 130));
            scroll.setAlignmentX(Component.LEFT_ALIGNMENT);

            add(countLabel, BorderLayout.NORTH);
            add(scroll, BorderLayout.CENTER);
        }

        void show(String countText, String detailText, Color accent) {
            this.accent = accent;
            countLabel.setText(countText);
            countLabel.setForeground(accent.darker());
            detailArea.setText(detailText);
            detailArea.setForeground(MUTED);
            repaint();
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            int w = getWidth();
            int h = getHeight();

            g2.setColor(mix(accent, Color.WHITE, 0.10));
            g2.fillRoundRect(0, 0, w - 1, h - 1, 14, 14);

            g2.setColor(new Color(accent.getRed(), accent.getGreen(), accent.getBlue(), 70));
            g2.setStroke(new BasicStroke(1f));
            g2.drawRoundRect(0, 0, w - 2, h - 2, 14, 14);

            g2.setColor(accent);
            g2.fillRoundRect(0, 12, 3, h - 24, 3, 3);

            g2.dispose();
        }

        private static Color mix(Color a, Color b, double ratio) {
            int r = (int) Math.round(a.getRed() * ratio + b.getRed() * (1 - ratio));
            int g = (int) Math.round(a.getGreen() * ratio + b.getGreen() * (1 - ratio));
            int bl = (int) Math.round(a.getBlue() * ratio + b.getBlue() * (1 - ratio));
            return new Color(r, g, bl);
        }
    }

    private static final class CardPanel extends JPanel {

        CardPanel() {
            setOpaque(false);
            setBorder(new EmptyBorder(16, 16, 16, 16));
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            int w = getWidth();
            int h = getHeight();

            g2.setColor(new Color(15, 23, 42, 20));
            g2.fillRoundRect(3, 5, w - 6, h - 7, 20, 20);

            g2.setColor(SURFACE);
            g2.fillRoundRect(0, 0, w - 6, h - 7, 20, 20);

            g2.setColor(BORDER);
            g2.setStroke(new BasicStroke(1f));
            g2.drawRoundRect(0, 0, w - 7, h - 8, 20, 20);

            g2.dispose();
        }
    }

    private static final class GridBadge extends JPanel {

        GridBadge() {
            setOpaque(false);
            setPreferredSize(new Dimension(100, 100));
            setMinimumSize(new Dimension(88, 88));
            setMaximumSize(new Dimension(110, 110));
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            int w = getWidth();
            int h = getHeight();

            g2.setColor(new Color(255, 255, 255, 34));
            g2.fillRoundRect(0, 0, w - 1, h - 1, 22, 22);

            g2.setColor(new Color(255, 255, 255, 80));
            g2.setStroke(new BasicStroke(1f));
            g2.drawRoundRect(0, 0, w - 1, h - 1, 22, 22);

            int count = 5;
            int cell = 16;
            int gap = 4;
            int startX = (w - (count * cell + (count - 1) * gap)) / 2;
            int startY = (h - cell) / 2;

            for (int i = 0; i < count; i++) {
                boolean target = i == 2;
                boolean adjacent = i == 1 || i == 3;
                g2.setColor(target ? PRIMARY
                        : (adjacent ? new Color(255, 228, 230) : new Color(255, 255, 255, 120)));
                g2.fillRoundRect(startX + i * (cell + gap), startY, cell, cell, 4, 4);
            }

            g2.dispose();
        }
    }
}
