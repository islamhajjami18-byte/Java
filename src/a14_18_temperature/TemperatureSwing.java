/*
* TemperatureSwing.java
*
* This is free software; you can redistribute it and/or
* modify it under the terms of the GNU Lesser General Public
* License as published by the Free Software Foundation v3.
*
* @see <a href="http://www.gnu.org/licenses/gpl.html">GNU License</a> for more information.
*
* Copyright (c) Joan Seculi <a href="mailto:joan.seculi@gmail.com">Joan Seculi</a>
*/
package a14_18_temperature;

import javax.swing.*;
import javax.swing.border.*;
import javax.swing.event.*;
import javax.swing.text.*;
import java.awt.*;
import java.awt.event.*;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.math.RoundingMode;
import java.util.Locale;

/**
 * TemperatureSwing.java - Modern temperature converter GUI.
 * Uses the student's c2f, c2k, c2r, f2c, f2k, f2r, k2c, k2f, k2r,
 * r2c, r2f and r2k methods to verify the exercise.
 */
public class TemperatureSwing extends JFrame {

	private Temperature t = new Temperature();

    private static final String[] UNIT_KEYS = {"C", "F", "K", "R"};
    private static final String[] UNIT_SYMBOLS = {"\u00B0C", "\u00B0F", "K", "\u00B0R"};
    private static final String[] UNIT_NAMES = {
        "Celsius (\u00B0C)", "Fahrenheit (\u00B0F)", "Kelvin (K)", "Rankine (\u00B0R)"
    };

    private static final Color ACCENT = new Color(234, 88, 12);
    private static final Color ACCENT_DARK = new Color(194, 65, 12);
    private static final Color ACCENT_SOFT = new Color(255, 247, 237);
    private static final Color ACCENT_BORDER = new Color(254, 215, 170);
    private static final Color HEADER_START = new Color(15, 23, 42);
    private static final Color HEADER_END = new Color(234, 88, 12);
    private static final Color COLD = new Color(59, 130, 246);
    private static final Color HOT = new Color(239, 68, 68);
    private static final Color SECONDARY = new Color(100, 116, 139);
    private static final Color DANGER = new Color(220, 38, 38);
    private static final Color DARK = new Color(15, 23, 42);
    private static final Color BORDER = new Color(226, 232, 240);
    private static final Color BG = new Color(248, 250, 252);

    private static final DecimalFormat DF;

    static {
        DecimalFormatSymbols symbols = DecimalFormatSymbols.getInstance(Locale.ENGLISH);
        DF = new DecimalFormat("0.00", symbols);
        DF.setRoundingMode(RoundingMode.HALF_UP);
    }

    private final JTextField valueField;
    private final JComboBox<String> fromCombo;
    private final JComboBox<String> toCombo;
    private final JButton convertButton;
    private final JButton swapButton;
    private final JButton clearButton;
    private final JLabel resultLabel;
    private final JLabel formulaLabel;
    private final JLabel errorLabel;
    private final JLabel[] unitValueLabels;
    private final JLabel[] unitNameLabels;
    private final ThermometerPanel thermometer;

    public TemperatureSwing() {
        valueField = createTextField("e.g. 100");
        fromCombo = createUnitCombo();
        toCombo = createUnitCombo();
        toCombo.setSelectedIndex(1);
        swapButton = createSwapButton();
        convertButton = createStyledButton("Convert", ACCENT);
        clearButton = createOutlineButton("Clear", ACCENT_DARK);
        resultLabel = new JLabel("\u2014");
        formulaLabel = new JLabel(" ");
        errorLabel = new JLabel(" ");
        unitValueLabels = new JLabel[UNIT_KEYS.length];
        unitNameLabels = new JLabel[UNIT_KEYS.length];
        thermometer = new ThermometerPanel();

        setTitle("Temperature Converter");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setResizable(true);
        getContentPane().setBackground(BG);

        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(BG);
        mainPanel.setBorder(BorderFactory.createEmptyBorder(0, 0, 14, 0));

        mainPanel.add(createHeaderPanel(), BorderLayout.NORTH);
        mainPanel.add(createContentPanel(), BorderLayout.CENTER);
        mainPanel.add(createFooterPanel(), BorderLayout.SOUTH);

        setContentPane(mainPanel);
        pack();
        setSize(900, 740);
        setMinimumSize(new Dimension(780, 680));
        setLocationRelativeTo(null);

        fromCombo.addActionListener(e -> doClearPreview());
        toCombo.addActionListener(e -> doClearPreview());

        valueField.getDocument().addDocumentListener(new DocumentListener() {
            public void insertUpdate(DocumentEvent e) {
                doClearPreview();
            }

            public void removeUpdate(DocumentEvent e) {
                doClearPreview();
            }

            public void changedUpdate(DocumentEvent e) {
                doClearPreview();
            }
        });

        valueField.addKeyListener(new KeyAdapter() {
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                    doConvert();
                }
            }
        });

        convertButton.addActionListener(e -> doConvert());
        swapButton.addActionListener(e -> doSwap());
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

                int tx = getWidth() - 78;
                g2.setColor(new Color(255, 255, 255, 35));
                g2.fillRoundRect(tx, 30, 20, 52, 20, 20);
                g2.setColor(new Color(255, 255, 255, 70));
                g2.fillOval(tx - 4, 70, 28, 28);
                g2.setColor(new Color(255, 255, 255, 55));
                g2.setStroke(new BasicStroke(2f));
                g2.drawRoundRect(tx, 30, 20, 52, 20, 20);
                g2.drawOval(tx - 4, 70, 28, 28);
                g2.setColor(new Color(253, 186, 116));
                g2.fillRoundRect(tx + 5, 52, 10, 30, 10, 10);
                g2.fillOval(tx + 1, 75, 18, 18);
                g2.dispose();
            }
        };
        header.setLayout(new BoxLayout(header, BoxLayout.Y_AXIS));
        header.setOpaque(false);
        header.setBorder(BorderFactory.createEmptyBorder(25, 30, 25, 30));
        header.setAlignmentX(Component.LEFT_ALIGNMENT);
        header.setMaximumSize(new Dimension(Integer.MAX_VALUE, 150));

        JLabel badge = new JLabel("EXERCISE 14.18");
        badge.setFont(new Font("Segoe UI", Font.BOLD, 11));
        badge.setForeground(new Color(255, 237, 213));
        badge.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel title = new JLabel("Temperature Converter");
        title.setFont(new Font("Segoe UI", Font.BOLD, 26));
        title.setForeground(Color.WHITE);
        title.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel subtitle = new JLabel("Convert between Celsius, Fahrenheit, Kelvin and Rankine");
        subtitle.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        subtitle.setForeground(new Color(255, 237, 213));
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
        JLabel title = new JLabel("Convert");
        title.setFont(new Font("Segoe UI", Font.BOLD, 16));
        title.setForeground(DARK);
        card.add(title, gbc);

        gbc.gridy = 1;
        gbc.insets = new Insets(0, 0, 0, 0);
        card.add(createLabel("Temperature value"), gbc);

        gbc.gridy = 2;
        gbc.insets = new Insets(0, 0, 16, 0);
        card.add(valueField, gbc);

        gbc.gridy = 3;
        gbc.insets = new Insets(0, 0, 16, 0);
        card.add(createUnitsRow(), gbc);

        gbc.gridy = 4;
        gbc.insets = new Insets(0, 0, 10, 0);
        card.add(createButtonsRow(), gbc);

        errorLabel.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        errorLabel.setForeground(DANGER);
        errorLabel.setHorizontalAlignment(SwingConstants.CENTER);
        gbc.gridy = 5;
        gbc.insets = new Insets(0, 0, 12, 0);
        card.add(errorLabel, gbc);

        JLabel methodNote = new JLabel("<html>The result is calculated by the "
                + "<font face='Consolas'>c2f, c2k, c2r, ...</font> methods.</html>");
        methodNote.setFont(new Font("Segoe UI", Font.PLAIN, 10));
        methodNote.setForeground(SECONDARY);
        gbc.gridy = 6;
        gbc.insets = new Insets(0, 0, 0, 0);
        card.add(methodNote, gbc);

        gbc.gridy = 7;
        gbc.weighty = 1.0;
        gbc.fill = GridBagConstraints.BOTH;
        card.add(Box.createVerticalGlue(), gbc);

        return card;
    }

    private JPanel createUnitsRow() {
        JPanel row = new JPanel(new GridBagLayout());
        row.setBackground(Color.WHITE);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridy = 0;
        gbc.fill = GridBagConstraints.HORIZONTAL;

        gbc.gridx = 0;
        gbc.weightx = 1.0;
        gbc.insets = new Insets(0, 0, 0, 8);
        row.add(fieldGroup("From", fromCombo), gbc);

        gbc.gridx = 1;
        gbc.weightx = 0.0;
        gbc.fill = GridBagConstraints.NONE;
        gbc.insets = new Insets(20, 0, 0, 8);
        row.add(swapButton, gbc);

        gbc.gridx = 2;
        gbc.weightx = 1.0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(0, 0, 0, 0);
        row.add(fieldGroup("To", toCombo), gbc);

        return row;
    }

    private JPanel fieldGroup(String label, JComponent field) {
        JPanel group = new JPanel();
        group.setLayout(new BoxLayout(group, BoxLayout.Y_AXIS));
        group.setBackground(Color.WHITE);
        group.setAlignmentX(Component.LEFT_ALIGNMENT);
        group.add(createLabel(label));
        group.add(field);
        return group;
    }

    private JPanel createButtonsRow() {
        JPanel row = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 0));
        row.setBackground(Color.WHITE);
        row.add(convertButton);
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
        JLabel title = new JLabel("Result");
        title.setFont(new Font("Segoe UI", Font.BOLD, 16));
        title.setForeground(DARK);
        card.add(title, gbc);

        resultLabel.setFont(new Font(Font.MONOSPACED, Font.BOLD, 36));
        resultLabel.setForeground(ACCENT_DARK);
        resultLabel.setHorizontalAlignment(SwingConstants.CENTER);
        gbc.gridy = 1;
        gbc.insets = new Insets(0, 0, 2, 0);
        card.add(resultLabel, gbc);

        formulaLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        formulaLabel.setForeground(SECONDARY);
        formulaLabel.setHorizontalAlignment(SwingConstants.CENTER);
        gbc.gridy = 2;
        gbc.insets = new Insets(0, 0, 12, 0);
        card.add(formulaLabel, gbc);

        gbc.gridy = 3;
        gbc.insets = new Insets(0, 0, 14, 0);
        card.add(thermometer, gbc);

        JSeparator sep = new JSeparator();
        sep.setMaximumSize(new Dimension(Integer.MAX_VALUE, 1));
        gbc.gridy = 4;
        gbc.insets = new Insets(0, 0, 10, 0);
        card.add(sep, gbc);

        JLabel allUnits = new JLabel("All units");
        allUnits.setFont(new Font("Segoe UI", Font.BOLD, 12));
        allUnits.setForeground(DARK);
        gbc.gridy = 5;
        gbc.insets = new Insets(0, 0, 8, 0);
        card.add(allUnits, gbc);

        for (int i = 0; i < UNIT_KEYS.length; i++) {
            gbc.gridy = 6 + i;
            gbc.insets = new Insets(0, 0, 5, 0);
            card.add(createUnitRow(i), gbc);
        }

        gbc.gridy = 10;
        gbc.weighty = 1.0;
        gbc.fill = GridBagConstraints.BOTH;
        gbc.insets = new Insets(0, 0, 0, 0);
        card.add(Box.createVerticalGlue(), gbc);

        return card;
    }

    private JPanel createUnitRow(int index) {
        JPanel row = new JPanel(new BorderLayout(10, 0));
        row.setBackground(ACCENT_SOFT);
        row.setBorder(BorderFactory.createEmptyBorder(7, 12, 7, 12));

        JLabel name = new JLabel(UNIT_NAMES[index]);
        name.setFont(new Font("Segoe UI", Font.BOLD, 12));
        name.setForeground(DARK);
        unitNameLabels[index] = name;

        JLabel value = new JLabel("\u2014");
        value.setFont(new Font(Font.MONOSPACED, Font.BOLD, 13));
        value.setForeground(ACCENT_DARK);
        value.setHorizontalAlignment(SwingConstants.RIGHT);
        unitValueLabels[index] = value;

        row.add(name, BorderLayout.WEST);
        row.add(value, BorderLayout.EAST);
        return row;
    }

    private JPanel createFooterPanel() {
        JPanel footer = new JPanel(new FlowLayout(FlowLayout.CENTER, 0, 0));
        footer.setBackground(BG);
        footer.setBorder(BorderFactory.createEmptyBorder(4, 24, 0, 24));

        JLabel text = new JLabel("Results are shown with 2 decimals.");
        text.setFont(new Font("Segoe UI", Font.PLAIN, 10));
        text.setForeground(SECONDARY);
        footer.add(text);
        return footer;
    }

    private void doConvert() {
        String raw = valueField.getText().trim().replace(',', '.');
        if (raw.isEmpty()) {
            doClearPreview();
            return;
        }

        float value;
        try {
            value = Float.parseFloat(raw);
        } catch (NumberFormatException e) {
            showError("Invalid number");
            return;
        }

        if (!Float.isFinite(value)) {
            showError("Invalid number");
            return;
        }

        int from = fromCombo.getSelectedIndex();
        int to = toCombo.getSelectedIndex();

        updateAllUnits(value, from);
        thermometer.setCelsius(celsiusOf(value, from));

        if (from == to) {
            resultLabel.setForeground(ACCENT_DARK);
            resultLabel.setText(DF.format(cleanZero(value)) + " " + UNIT_SYMBOLS[to]);
            formulaLabel.setText("Source and target units must be different");
            errorLabel.setForeground(ACCENT_DARK);
            errorLabel.setText("Choose a different target unit");
            return;
        }

        float result = convert(value, from, to);
        if (!Float.isFinite(result)) {
            showError("The result is not a valid temperature");
            return;
        }

        resultLabel.setForeground(ACCENT_DARK);
        resultLabel.setText(DF.format(cleanZero(result)) + " " + UNIT_SYMBOLS[to]);
        formulaLabel.setText(DF.format(cleanZero(value)) + " " + UNIT_SYMBOLS[from]
                + " = " + DF.format(cleanZero(result)) + " " + UNIT_SYMBOLS[to]);
        errorLabel.setForeground(DANGER);
        errorLabel.setText(" ");
    }

    private void updateAllUnits(float value, int from) {
        float[] values = new float[UNIT_KEYS.length];
        values[from] = value;

        switch (from) {
            case 0:
                values[1] = t.cToF(value);
                values[2] = t.cToK(value);
                values[3] = t.cToR(value);
                break;
            case 1:
                values[0] = t.fToC(value);
                values[2] = t.fToK(value);
                values[3] = t.fToR(value);
                break;
            case 2:
                values[0] = t.kToC(value);
                values[1] = t.kToF(value);
                values[3] = t.kToR(value);
                break;
            case 3:
                values[0] = t.rToC(value);
                values[1] = t.rToF(value);
                values[2] = t.rToK(value);
                break;
            default:
                break;
        }

        for (int i = 0; i < values.length; i++) {
            unitValueLabels[i].setText(DF.format(cleanZero(values[i])) + " " + UNIT_SYMBOLS[i]);
            boolean source = i == from;
            unitNameLabels[i].setForeground(source ? ACCENT_DARK : DARK);
            unitValueLabels[i].setForeground(source ? ACCENT_DARK : DARK);
        }
    }

    private float convert(float value, int from, int to) {
        switch (from) {
            case 0:
                switch (to) {
                    case 1: return t.cToF(value);
                    case 2: return t.cToK(value);
                    case 3: return t.cToR(value);
                }
                break;
            case 1:
                switch (to) {
                    case 0: return t.fToC(value);
                    case 2: return t.fToK(value);
                    case 3: return t.fToR(value);
                }
                break;
            case 2:
                switch (to) {
                    case 0: return t.kToC(value);
                    case 1: return t.kToF(value);
                    case 3: return t.kToR(value);
                }
                break;
            case 3:
                switch (to) {
                    case 0: return t.rToC(value);
                    case 1: return t.rToF(value);
                    case 2: return t.rToK(value);
                }
                break;
            default:
                break;
        }
        return value;
    }

    private float celsiusOf(float value, int from) {
        switch (from) {
            case 0: return value;
            case 1: return t.fToC(value);
            case 2: return t.kToC(value);
            case 3: return t.rToC(value);
            default: return value;
        }
    }

    private void doSwap() {
        int from = fromCombo.getSelectedIndex();
        int to = toCombo.getSelectedIndex();
        fromCombo.setSelectedIndex(to);
        toCombo.setSelectedIndex(from);
        doClearPreview();
    }

    private void doClearPreview() {
        resultLabel.setForeground(ACCENT_DARK);
        resultLabel.setText("\u2014");
        formulaLabel.setText(" ");
        errorLabel.setForeground(DANGER);
        errorLabel.setText(" ");
        for (int i = 0; i < unitValueLabels.length; i++) {
            unitValueLabels[i].setText("\u2014");
            unitValueLabels[i].setForeground(ACCENT_DARK);
            unitNameLabels[i].setForeground(DARK);
        }
        thermometer.clear();
    }

    private void doClear() {
        valueField.setText("");
        doClearPreview();
        valueField.requestFocus();
    }

    private void showError(String message) {
        resultLabel.setForeground(DANGER);
        resultLabel.setText("\u2014");
        formulaLabel.setText(" ");
        errorLabel.setForeground(DANGER);
        errorLabel.setText(message);
    }

    private float cleanZero(float value) {
        return value == 0 ? 0.0f : value;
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
                    g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
                    g2.setColor(new Color(148, 163, 184));
                    g2.setFont(getFont().deriveFont(Font.ITALIC));
                    Insets insets = getInsets();
                    g2.drawString(placeholder, insets.left + 5, getHeight() / 2 + 6);
                    g2.dispose();
                }
            }
        };
        field.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 20));
        field.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(BORDER, 1),
            BorderFactory.createEmptyBorder(9, 12, 9, 12)
        ));
        field.setMaximumSize(new Dimension(Integer.MAX_VALUE, 46));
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

    private JComboBox<String> createUnitCombo() {
        JComboBox<String> combo = new JComboBox<>(UNIT_NAMES);
        combo.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        combo.setBackground(Color.WHITE);
        combo.setForeground(DARK);
        combo.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(BORDER, 1),
            BorderFactory.createEmptyBorder(4, 8, 4, 8)
        ));
        combo.setPreferredSize(new Dimension(160, 38));
        combo.setFocusable(false);
        return combo;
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
        btn.setBorderPainted(false);
        btn.setContentAreaFilled(false);
        btn.setFocusPainted(false);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.setPreferredSize(new Dimension(124, 42));
        return btn;
    }

    private JButton createSwapButton() {
        JButton btn = new JButton() {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                int w = getWidth();
                int h = getHeight();

                if (getModel().isRollover()) {
                    g2.setColor(new Color(ACCENT.getRed(), ACCENT.getGreen(), ACCENT.getBlue(), 22));
                    g2.fillRoundRect(0, 0, w, h, 10, 10);
                }
                g2.setColor(ACCENT);
                g2.setStroke(new BasicStroke(1.5f));
                g2.drawRoundRect(1, 1, w - 3, h - 3, 10, 10);

                int left = 11;
                int right = w - 11;
                int cy = h / 2;
                int gap = 4;
                g2.setStroke(new BasicStroke(2f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));

                int top = cy - gap;
                g2.drawLine(left, top, right, top);
                g2.drawLine(right, top, right - 5, top - 5);
                g2.drawLine(right, top, right - 5, top + 5);

                int bottom = cy + gap;
                g2.drawLine(right, bottom, left, bottom);
                g2.drawLine(left, bottom, left + 5, bottom - 5);
                g2.drawLine(left, bottom, left + 5, bottom + 5);

                g2.dispose();
            }
        };
        btn.setBorderPainted(false);
        btn.setContentAreaFilled(false);
        btn.setFocusPainted(false);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.setPreferredSize(new Dimension(44, 38));
        btn.setToolTipText("Swap units");
        return btn;
    }

    private class ThermometerPanel extends JPanel {

        private static final double MIN_C = -300.0;
        private static final double MAX_C = 300.0;

        private double celsius;
        private boolean hasValue;

        ThermometerPanel() {
            setOpaque(false);
            setPreferredSize(new Dimension(360, 118));
        }

        void setCelsius(double value) {
            this.celsius = value;
            this.hasValue = true;
            repaint();
        }

        void clear() {
            this.hasValue = false;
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
            g2.fillRoundRect(0, 0, w, h, 14, 14);

            int barX = 28;
            int barW = w - 56;
            int barY = 40;
            int barH = 14;

            g2.setPaint(new LinearGradientPaint(barX, 0, barX + barW, 0,
                    new float[] {0f, 0.5f, 1f},
                    new Color[] {COLD, new Color(34, 197, 94), HOT}));
            g2.fillRoundRect(barX, barY, barW, barH, barH, barH);

            g2.setFont(new Font("Segoe UI", Font.PLAIN, 10));
            FontMetrics fm = g2.getFontMetrics();
            double[] ticks = {MIN_C, -150, 0, 150, MAX_C};
            for (double tick : ticks) {
                int x = barX + (int) Math.round((tick - MIN_C) / (MAX_C - MIN_C) * barW);
                g2.setColor(new Color(148, 163, 184));
                g2.drawLine(x, barY + barH + 3, x, barY + barH + 8);
                String label = String.valueOf((int) tick);
                g2.setColor(SECONDARY);
                g2.drawString(label, x - fm.stringWidth(label) / 2, barY + barH + 22);
            }

            if (hasValue) {
                double clamped = Math.max(MIN_C, Math.min(MAX_C, celsius));
                int x = barX + (int) Math.round((clamped - MIN_C) / (MAX_C - MIN_C) * barW);

                g2.setColor(new Color(255, 255, 255, 235));
                g2.fillOval(x - 9, barY + barH / 2 - 9, 18, 18);
                g2.setColor(ACCENT_DARK);
                g2.setStroke(new BasicStroke(2.5f));
                g2.drawOval(x - 9, barY + barH / 2 - 9, 18, 18);

                String label = DF.format(celsius) + " \u00B0C";
                g2.setFont(new Font("Segoe UI", Font.BOLD, 11));
                FontMetrics lm = g2.getFontMetrics();
                int lw = lm.stringWidth(label) + 16;
                int lx = Math.max(4, Math.min(w - lw - 4, x - lw / 2));
                int ly = 14;
                g2.setColor(new Color(255, 255, 255, 220));
                g2.fillRoundRect(lx, ly, lw, 20, 10, 10);
                g2.setColor(ACCENT_DARK);
                g2.drawString(label, lx + 8, ly + 15);
            } else {
                g2.setFont(new Font("Segoe UI", Font.PLAIN, 11));
                g2.setColor(SECONDARY);
                String label = "Press Convert to see the temperature";
                g2.drawString(label, (w - g2.getFontMetrics().stringWidth(label)) / 2, 22);
            }

            g2.dispose();
        }
    }

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) {}

        SwingUtilities.invokeLater(() -> {
            TemperatureSwing app = new TemperatureSwing();
            app.setVisible(true);
        });
    }
}