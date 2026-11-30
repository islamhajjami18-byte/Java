/*
* TriangleSwing.java
*
* This is free software; you can redistribute it and/or
* modify it under the terms of the GNU Lesser General Public
* License as published by the Free Software Foundation v3.
*
* @see <a href="http://www.gnu.org/licenses/gpl.html">GNU License</a> for more information.
*
* Copyright (c) Joan Seculi <a href="mailto:joan.seculi@gmail.com">Joan Seculi</a>
*/
package a14_10_triangleUtils;

import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.geom.*;
import java.text.DecimalFormat;

/**
 * TriangleSwing.java - Visual test harness for the TriangleUtils class.
 *
 * <p>It calls the four groups of methods of {@link TriangleUtils}:</p>
 *
 * <ul>
 *   <li>{@link TriangleUtils#typeOfTriangle(double, double, double)}</li>
 *   <li>{@link TriangleUtils#area(double, double, double)}</li>
 *   <li>{@link TriangleUtils#perimeter(double, double, double)}</li>
 *   <li>{@link TriangleUtils#angleA(double, double, double)} and the B/C variants</li>
 * </ul>
 *
 * <p>The window also draws the triangle to scale, colours it according to its
 * type, labels the sides, draws the three angle arcs and shows the area inside
 * the shape. If the sides do not form a triangle, it explains which triangle
 * inequality fails.</p>
 */
public class TriangleUtilsSwing extends JFrame {

    private static final Color ACCENT = new Color(14, 116, 144);
    private static final Color ACCENT_DARK = new Color(21, 94, 117);
    private static final Color ACCENT_SOFT = new Color(236, 254, 255);
    private static final Color ACCENT_BORDER = new Color(165, 243, 252);
    private static final Color HEADER_START = new Color(8, 47, 73);
    private static final Color HEADER_END = new Color(14, 116, 144);
    private static final Color EQUILATERAL_COLOR = new Color(5, 150, 105);
    private static final Color ISOSCELES_COLOR = new Color(37, 99, 235);
    private static final Color SCALENE_COLOR = new Color(124, 58, 237);
    private static final Color NOT_TRIANGLE_COLOR = new Color(225, 29, 72);
    private static final Color AREA_COLOR = new Color(124, 58, 237);
    private static final Color PERIMETER_COLOR = new Color(37, 99, 235);
    private static final Color ANGLE_COLOR = new Color(217, 119, 6);
    private static final Color SECONDARY = new Color(100, 116, 139);
    private static final Color DANGER = new Color(239, 68, 68);
    private static final Color DARK = new Color(15, 23, 42);
    private static final Color BORDER = new Color(203, 213, 225);
    private static final Color BG = new Color(248, 250, 252);

    private static final String[] EXAMPLES = {
        "Choose an example...",
        "Equilateral Â· 5, 5, 5",
        "Isosceles Â· 5, 5, 8",
        "Scalene Â· 4.5, 5.7, 3.2",
        "Right triangle Â· 3, 4, 5",
        "Not a triangle Â· 1, 2, 5"
    };

    private final JTextField sideAField;
    private final JTextField sideBField;
    private final JTextField sideCField;
    private final JComboBox<String> exampleCombo;
    private final JButton calculateButton;
    private final JButton clearButton;
    private final JLabel errorLabel;
    private final JLabel typeValueLabel;
    private final JLabel areaValueLabel;
    private final JLabel perimeterValueLabel;
    private final JLabel angleALabel;
    private final JLabel angleBLabel;
    private final JLabel angleCLabel;
    private final TrianglePanel trianglePanel;

    public TriangleUtilsSwing() {
        sideAField = createTextField("e.g. 3");
        sideBField = createTextField("e.g. 4");
        sideCField = createTextField("e.g. 5");
        exampleCombo = new JComboBox<>(EXAMPLES);
        styleCombo(exampleCombo);
        calculateButton = createStyledButton("Calculate", ACCENT);
        clearButton = createOutlineButton("Clear", ACCENT_DARK);
        errorLabel = new JLabel(" ");
        typeValueLabel = new JLabel("â€”");
        areaValueLabel = new JLabel("â€”");
        perimeterValueLabel = new JLabel("â€”");
        angleALabel = new JLabel("A = â€”");
        angleBLabel = new JLabel("B = â€”");
        angleCLabel = new JLabel("C = â€”");
        trianglePanel = new TrianglePanel();

        setTitle("Triangle Utils");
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
        setSize(1020, 800);
        setLocationRelativeTo(null);

        clearResults();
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
                int[] xs = {getWidth() - 160, getWidth() - 40, getWidth() - 210};
                int[] ys = {18, 112, 128};
                g2.fillPolygon(xs, ys, 3);

                g2.setColor(new Color(255, 255, 255, 12));
                int[] xs2 = {getWidth() - 280, getWidth() - 190, getWidth() - 310};
                int[] ys2 = {34, 96, 108};
                g2.fillPolygon(xs2, ys2, 3);
                g2.dispose();
            }
        };
        header.setLayout(new BoxLayout(header, BoxLayout.Y_AXIS));
        header.setOpaque(false);
        header.setBorder(BorderFactory.createEmptyBorder(25, 32, 25, 32));

        JLabel badge = new JLabel("EXERCISE 14.10");
        badge.setFont(new Font("Segoe UI", Font.BOLD, 11));
        badge.setForeground(new Color(254, 243, 199));
        badge.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel title = new JLabel("Triangle Utils");
        title.setFont(new Font("Segoe UI", Font.BOLD, 27));
        title.setForeground(Color.WHITE);
        title.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel subtitle = new JLabel("Explore the type, area, perimeter and angles of a triangle");
        subtitle.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        subtitle.setForeground(new Color(207, 250, 254));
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
        gbc.weightx = 0.38;
        gbc.weighty = 1.0;
        gbc.fill = GridBagConstraints.BOTH;
        gbc.insets = new Insets(0, 0, 16, 16);
        content.add(createInputCard(), gbc);

        gbc.gridx = 1;
        gbc.weightx = 0.62;
        gbc.insets = new Insets(0, 0, 16, 0);
        content.add(createVisualCard(), gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.gridwidth = 2;
        gbc.weightx = 1.0;
        gbc.weighty = 0.0;
        gbc.insets = new Insets(0, 0, 0, 0);
        content.add(createResultsPanel(), gbc);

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

        JLabel title = new JLabel("Sides");
        title.setFont(new Font("Segoe UI", Font.BOLD, 16));
        title.setForeground(DARK);
        title.setAlignmentX(Component.LEFT_ALIGNMENT);
        card.add(title);
        card.add(Box.createVerticalStrut(14));

        card.add(createFieldRow("Side a", sideAField));
        card.add(Box.createVerticalStrut(10));
        card.add(createFieldRow("Side b", sideBField));
        card.add(Box.createVerticalStrut(10));
        card.add(createFieldRow("Side c", sideCField));
        card.add(Box.createVerticalStrut(16));

        card.add(createLabel("Example"));
        card.add(exampleCombo);
        card.add(Box.createVerticalStrut(18));

        JPanel buttonsPanel = new JPanel();
        buttonsPanel.setLayout(new BoxLayout(buttonsPanel, BoxLayout.X_AXIS));
        buttonsPanel.setBackground(Color.WHITE);
        buttonsPanel.setAlignmentX(Component.LEFT_ALIGNMENT);
        buttonsPanel.add(Box.createHorizontalGlue());
        buttonsPanel.add(calculateButton);
        buttonsPanel.add(Box.createRigidArea(new Dimension(10, 0)));
        buttonsPanel.add(clearButton);
        buttonsPanel.add(Box.createHorizontalGlue());
        card.add(buttonsPanel);
        card.add(Box.createVerticalStrut(10));

        errorLabel.setFont(new Font("Segoe UI", Font.BOLD, 11));
        errorLabel.setForeground(DANGER);
        errorLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        card.add(errorLabel);

        card.add(Box.createVerticalGlue());

        JLabel hint = new JLabel("<html>The three sides must be positive and satisfy<br>"
                + "a + b &gt; c, a + c &gt; b and b + c &gt; a.</html>");
        hint.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        hint.setForeground(SECONDARY);
        hint.setAlignmentX(Component.LEFT_ALIGNMENT);
        hint.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createMatteBorder(1, 0, 0, 0, BORDER),
            BorderFactory.createEmptyBorder(12, 0, 0, 0)
        ));
        card.add(hint);

        calculateButton.addActionListener(e -> doCalculate());
        clearButton.addActionListener(e -> clearAll());
        exampleCombo.addActionListener(e -> loadExample());

        sideAField.addKeyListener(new KeyAdapter() {
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                    doCalculate();
                }
            }
        });
        sideBField.addKeyListener(new KeyAdapter() {
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                    doCalculate();
                }
            }
        });
        sideCField.addKeyListener(new KeyAdapter() {
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                    doCalculate();
                }
            }
        });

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

        JLabel title = new JLabel("Visual representation");
        title.setFont(new Font("Segoe UI", Font.BOLD, 16));
        title.setForeground(DARK);
        title.setBorder(BorderFactory.createEmptyBorder(0, 0, 10, 0));
        card.add(title, BorderLayout.NORTH);
        card.add(trianglePanel, BorderLayout.CENTER);

        JLabel legend = new JLabel("Area inside Â· angles in degrees");
        legend.setFont(new Font("Segoe UI", Font.PLAIN, 10));
        legend.setForeground(SECONDARY);
        legend.setBorder(BorderFactory.createEmptyBorder(8, 0, 0, 0));
        card.add(legend, BorderLayout.SOUTH);

        return card;
    }

    private JPanel createResultsPanel() {
        JPanel panel = new JPanel(new GridLayout(1, 4, 12, 0));
        panel.setOpaque(false);
        panel.add(createResultCard("Type", typeValueLabel, ACCENT));
        panel.add(createResultCard("Area", areaValueLabel, AREA_COLOR));
        panel.add(createResultCard("Perimeter", perimeterValueLabel, PERIMETER_COLOR));
        panel.add(createAnglesCard());
        return panel;
    }

    private JPanel createResultCard(String title, JLabel valueLabel, Color accent) {
        JPanel card = new JPanel();
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(BORDER, 1),
            BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(4, 0, 0, 0, accent),
                BorderFactory.createEmptyBorder(12, 16, 12, 16)
            )
        ));

        JLabel titleLabel = new JLabel(title.toUpperCase());
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 10));
        titleLabel.setForeground(SECONDARY);
        titleLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        card.add(titleLabel);
        card.add(Box.createVerticalStrut(4));

        valueLabel.setFont(new Font("Segoe UI", Font.BOLD, 22));
        valueLabel.setForeground(accent);
        valueLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        card.add(valueLabel);

        return card;
    }

    private JPanel createAnglesCard() {
        JPanel card = new JPanel();
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(BORDER, 1),
            BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(4, 0, 0, 0, ANGLE_COLOR),
                BorderFactory.createEmptyBorder(12, 16, 12, 16)
            )
        ));

        JLabel titleLabel = new JLabel("ANGLES");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 10));
        titleLabel.setForeground(SECONDARY);
        titleLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        card.add(titleLabel);
        card.add(Box.createVerticalStrut(2));

        JPanel rows = new JPanel(new GridLayout(3, 1, 0, 0));
        rows.setOpaque(false);
        rows.setAlignmentX(Component.LEFT_ALIGNMENT);
        angleALabel.setFont(new Font("Consolas", Font.PLAIN, 12));
        angleBLabel.setFont(new Font("Consolas", Font.PLAIN, 12));
        angleCLabel.setFont(new Font("Consolas", Font.PLAIN, 12));
        angleALabel.setForeground(SECONDARY);
        angleBLabel.setForeground(SECONDARY);
        angleCLabel.setForeground(SECONDARY);
        rows.add(angleALabel);
        rows.add(angleBLabel);
        rows.add(angleCLabel);
        card.add(rows);

        return card;
    }

    private JPanel createFooterPanel() {
        JPanel footer = new JPanel(new FlowLayout(FlowLayout.CENTER, 0, 0));
        footer.setBackground(BG);
        footer.setBorder(BorderFactory.createEmptyBorder(0, 24, 14, 24));

        JLabel text = new JLabel("Calls TriangleUtils.isTriangle(...), typeOfTriangle(...), area(...), "
                + "perimeter(...) and angleA/B/C(...)");
        text.setFont(new Font("Segoe UI", Font.PLAIN, 10));
        text.setForeground(SECONDARY);
        footer.add(text);

        return footer;
    }

    private JPanel createFieldRow(String labelText, JTextField field) {
        JPanel row = new JPanel();
        row.setLayout(new BoxLayout(row, BoxLayout.Y_AXIS));
        row.setOpaque(false);
        row.setAlignmentX(Component.LEFT_ALIGNMENT);
        row.add(createLabel(labelText));
        row.add(field);
        return row;
    }

    private void loadExample() {
        int index = exampleCombo.getSelectedIndex();
        switch (index) {
            case 1:
                setSides(5, 5, 5);
                break;
            case 2:
                setSides(5, 5, 8);
                break;
            case 3:
                setSides(4.5, 5.7, 3.2);
                break;
            case 4:
                setSides(3, 4, 5);
                break;
            case 5:
                setSides(1, 2, 5);
                break;
            default:
                return;
        }
        doCalculate();
    }

    private void setSides(double a, double b, double c) {
        sideAField.setText(formatInput(a));
        sideBField.setText(formatInput(b));
        sideCField.setText(formatInput(c));
    }

    private void doCalculate() {
        errorLabel.setText(" ");

        String aText = sideAField.getText().trim();
        String bText = sideBField.getText().trim();
        String cText = sideCField.getText().trim();

        if (aText.isEmpty() || bText.isEmpty() || cText.isEmpty()) {
            showError("Enter the three sides");
            return;
        }

        double a;
        double b;
        double c;
        try {
            a = parseDouble(aText);
            b = parseDouble(bText);
            c = parseDouble(cText);
        } catch (NumberFormatException e) {
            showError("Invalid number");
            return;
        }

        if (a <= 0 || b <= 0 || c <= 0) {
            showError("Sides must be greater than 0");
            return;
        }

        boolean triangle = TriangleUtils.isTriangle(a, b, c);
        String type = TriangleUtils.typeOfTriangle(a, b, c);
        double area = TriangleUtils.area(a, b, c);
        double perimeter = TriangleUtils.perimeter(a, b, c);
        double angleA = 0;
        double angleB = 0;
        double angleC = 0;

        if (triangle) {
            angleA = TriangleUtils.angleA(a, b, c);
            angleB = TriangleUtils.angleB(a, b, c);
            angleC = TriangleUtils.angleC(a, b, c);
        }

        updateResults(type, area, perimeter, angleA, angleB, angleC, triangle);
        trianglePanel.setTriangle(a, b, c, type, area, angleA, angleB, angleC, triangle);
    }

    private void updateResults(String type, double area, double perimeter,
            double angleA, double angleB, double angleC, boolean triangle) {
        if (triangle) {
            typeValueLabel.setText(type);
            typeValueLabel.setForeground(colorForType(type));
            typeValueLabel.setToolTipText(null);

            areaValueLabel.setText(format2(area) + " uÂ²");
            areaValueLabel.setForeground(AREA_COLOR);
            areaValueLabel.setToolTipText(null);

            perimeterValueLabel.setText(format2(perimeter) + " u");
            perimeterValueLabel.setForeground(PERIMETER_COLOR);
            perimeterValueLabel.setToolTipText(null);

            angleALabel.setText("A = " + format1(angleA) + "Â°");
            angleBLabel.setText("B = " + format1(angleB) + "Â°");
            angleCLabel.setText("C = " + format1(angleC) + "Â°");
            setAngleColors(ANGLE_COLOR);
            setAngleTooltips(null);
        } else {
            typeValueLabel.setText("Not a triangle");
            typeValueLabel.setForeground(NOT_TRIANGLE_COLOR);
            typeValueLabel.setToolTipText("TriangleUtils.typeOfTriangle() returned \"Error\"");

            areaValueLabel.setText("â€”");
            areaValueLabel.setForeground(NOT_TRIANGLE_COLOR);
            areaValueLabel.setToolTipText("TriangleUtils.area() returned -1");

            perimeterValueLabel.setText(format2(perimeter) + " u");
            perimeterValueLabel.setForeground(PERIMETER_COLOR);
            perimeterValueLabel.setToolTipText("TriangleUtils.perimeter() returns a + b + c");

            angleALabel.setText("A = â€”");
            angleBLabel.setText("B = â€”");
            angleCLabel.setText("C = â€”");
            setAngleColors(SECONDARY);
            setAngleTooltips("Angles are only defined for a valid triangle");
        }
    }

    private void clearAll() {
        sideAField.setText("");
        sideBField.setText("");
        sideCField.setText("");
        errorLabel.setText(" ");
        exampleCombo.setSelectedIndex(0);
        clearResults();
        trianglePanel.clear();
        sideAField.requestFocus();
    }

    private void clearResults() {
        typeValueLabel.setText("â€”");
        typeValueLabel.setForeground(SECONDARY);
        typeValueLabel.setToolTipText(null);

        areaValueLabel.setText("â€”");
        areaValueLabel.setForeground(SECONDARY);
        areaValueLabel.setToolTipText(null);

        perimeterValueLabel.setText("â€”");
        perimeterValueLabel.setForeground(SECONDARY);
        perimeterValueLabel.setToolTipText(null);

        angleALabel.setText("A = â€”");
        angleBLabel.setText("B = â€”");
        angleCLabel.setText("C = â€”");
        setAngleColors(SECONDARY);
        setAngleTooltips(null);
    }

    private void showError(String message) {
        errorLabel.setText(message);
        clearResults();
        trianglePanel.clear();
    }

    private void setAngleColors(Color color) {
        angleALabel.setForeground(color);
        angleBLabel.setForeground(color);
        angleCLabel.setForeground(color);
    }

    private void setAngleTooltips(String text) {
        angleALabel.setToolTipText(text);
        angleBLabel.setToolTipText(text);
        angleCLabel.setToolTipText(text);
    }

    private double parseDouble(String text) {
        return Double.parseDouble(text.replace(',', '.'));
    }

    private String formatInput(double value) {
        return new DecimalFormat("0.####").format(value);
    }

    private String format2(double value) {
        return new DecimalFormat("0.####").format(value);
    }

    private String format1(double value) {
        return new DecimalFormat("0.####").format(value);
    }

    private Color colorForType(String type) {
        switch (type) {
            case TriangleUtils.EQUILATERAL:
                return EQUILATERAL_COLOR;
            case TriangleUtils.ISOSCELES:
                return ISOSCELES_COLOR;
            case TriangleUtils.SCALENE:
                return SCALENE_COLOR;
            default:
                return NOT_TRIANGLE_COLOR;
        }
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
                    g2.drawString(placeholder, insets.left + 5, getHeight() / 2 + 5);
                    g2.dispose();
                }
            }
        };
        field.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        field.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(BORDER, 1),
            BorderFactory.createEmptyBorder(9, 12, 9, 12)
        ));
        field.setMaximumSize(new Dimension(Integer.MAX_VALUE, 42));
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

    private static class BaseInfo {
        double base;
        double leftSide;
        double rightSide;
        double leftAngle;
        double rightAngle;
        double apexAngle;
        String baseName;
        String leftName;
        String rightName;
        String leftVertex;
        String rightVertex;
        String apexVertex;
    }

    private class TrianglePanel extends JPanel {

        private double a;
        private double b;
        private double c;
        private String type = "";
        private double area;
        private double angleA;
        private double angleB;
        private double angleC;
        private boolean triangle;
        private boolean hasData;

        TrianglePanel() {
            setOpaque(false);
            setBackground(Color.WHITE);
            setPreferredSize(new Dimension(540, 380));
        }

        void setTriangle(double a, double b, double c, String type, double area,
                double angleA, double angleB, double angleC, boolean triangle) {
            this.a = a;
            this.b = b;
            this.c = c;
            this.type = type;
            this.area = area;
            this.angleA = angleA;
            this.angleB = angleB;
            this.angleC = angleC;
            this.triangle = triangle;
            this.hasData = true;
            repaint();
        }

        void clear() {
            this.hasData = false;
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

            if (!hasData) {
                drawPlaceholder(g2, w, h);
            } else if (!triangle) {
                drawNotTriangle(g2, w, h);
            } else {
                drawTriangle(g2, w, h);
            }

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

        private void drawPlaceholder(Graphics2D g2, int w, int h) {
            int cx = w / 2;
            int cy = h / 2 - 10;
            int size = Math.max(90, Math.min(w, h) / 2);
            int[] xs = {cx, cx - size / 2, cx + size / 2};
            int[] ys = {cy - size / 2, cy + size / 2, cy + size / 2};

            g2.setColor(new Color(148, 163, 184));
            g2.setStroke(new BasicStroke(2f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND,
                    1f, new float[]{7f, 7f}, 0f));
            g2.drawPolygon(xs, ys, 3);
            g2.setStroke(new BasicStroke(1f));

            g2.setFont(new Font("Segoe UI", Font.PLAIN, 13));
            String text = "Enter the three sides and press Calculate";
            FontMetrics fm = g2.getFontMetrics();
            g2.drawString(text, (w - fm.stringWidth(text)) / 2, h - 28);
        }

        private void drawNotTriangle(Graphics2D g2, int w, int h) {
            g2.setColor(new Color(254, 242, 242));
            g2.fillRoundRect(0, 0, w, h, 16, 16);

            int cx = w / 2;
            int cy = 58;
            g2.setColor(new Color(254, 226, 226));
            g2.fillOval(cx - 26, cy - 26, 52, 52);
            g2.setColor(NOT_TRIANGLE_COLOR);
            g2.setStroke(new BasicStroke(2.5f));
            g2.drawOval(cx - 26, cy - 26, 52, 52);

            g2.setFont(new Font("Segoe UI", Font.BOLD, 26));
            FontMetrics fm = g2.getFontMetrics();
            String ex = "!";
            g2.drawString(ex, cx - fm.stringWidth(ex) / 2, cy + fm.getAscent() / 2 - 2);

            g2.setFont(new Font("Segoe UI", Font.BOLD, 18));
            String title = "These sides do not form a triangle";
            fm = g2.getFontMetrics();
            g2.drawString(title, (w - fm.stringWidth(title)) / 2, 118);

            g2.setFont(new Font("Segoe UI", Font.PLAIN, 12));
            g2.setColor(SECONDARY);
            String subtitle = "All three triangle inequalities must be true:";
            fm = g2.getFontMetrics();
            g2.drawString(subtitle, (w - fm.stringWidth(subtitle)) / 2, 142);

            drawInequality(g2, w, 180, "a + b > c", a + b, c);
            drawInequality(g2, w, 212, "a + c > b", a + c, b);
            drawInequality(g2, w, 244, "b + c > a", b + c, a);

            g2.setColor(SECONDARY);
            g2.setFont(new Font("Segoe UI", Font.PLAIN, 11));
            String hint = "Adjust the sides until all three are true.";
            fm = g2.getFontMetrics();
            g2.drawString(hint, (w - fm.stringWidth(hint)) / 2, h - 24);
        }

        private void drawInequality(Graphics2D g2, int w, int y, String label,
                double left, double right) {
            boolean ok = left > right;
            int rowW = Math.min(420, Math.max(300, w - 80));
            int x = (w - rowW) / 2;

            g2.setColor(ok ? new Color(240, 253, 244) : new Color(254, 242, 242));
            g2.fillRoundRect(x, y - 17, rowW, 30, 10, 10);
            g2.setColor(ok ? new Color(22, 163, 74) : NOT_TRIANGLE_COLOR);
            g2.setStroke(new BasicStroke(1.2f));
            g2.drawRoundRect(x, y - 17, rowW, 30, 10, 10);

            g2.setFont(new Font("Consolas", Font.BOLD, 12));
            g2.drawString(label, x + 14, y + 3);

            g2.setFont(new Font("Consolas", Font.PLAIN, 12));
            String values = format2(left) + " > " + format2(right);
            g2.drawString(values, x + 120, y + 3);

            drawStatusIcon(g2, x + rowW - 34, y - 10, ok);
        }

        private void drawStatusIcon(Graphics2D g2, int x, int y, boolean ok) {
            if (ok) {
                g2.setColor(new Color(22, 163, 74));
                g2.setStroke(new BasicStroke(2f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
                g2.drawLine(x, y, x + 5, y + 5);
                g2.drawLine(x + 5, y + 5, x + 14, y - 6);
            } else {
                g2.setColor(NOT_TRIANGLE_COLOR);
                g2.setStroke(new BasicStroke(2f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
                g2.drawLine(x, y - 6, x + 12, y + 6);
                g2.drawLine(x + 12, y - 6, x, y + 6);
            }
        }

        private BaseInfo chooseBase() {
            BaseInfo info = new BaseInfo();
            String baseId;

            if (type.equals(TriangleUtils.ISOSCELES)) {
                if (a == b) {
                    baseId = "c";
                } else if (a == c) {
                    baseId = "b";
                } else {
                    baseId = "a";
                }
            } else if (type.equals(TriangleUtils.SCALENE)) {
                if (a >= b && a >= c) {
                    baseId = "a";
                } else if (b >= c) {
                    baseId = "b";
                } else {
                    baseId = "c";
                }
            } else {
                baseId = "a";
            }

            switch (baseId) {
                case "b":
                    info.base = b;
                    info.baseName = "b";
                    info.leftSide = a;
                    info.leftName = "a";
                    info.rightSide = c;
                    info.rightName = "c";
                    info.leftVertex = "C";
                    info.rightVertex = "A";
                    info.apexVertex = "B";
                    info.leftAngle = angleC;
                    info.rightAngle = angleA;
                    info.apexAngle = angleB;
                    break;
                case "c":
                    info.base = c;
                    info.baseName = "c";
                    info.leftSide = b;
                    info.leftName = "b";
                    info.rightSide = a;
                    info.rightName = "a";
                    info.leftVertex = "A";
                    info.rightVertex = "B";
                    info.apexVertex = "C";
                    info.leftAngle = angleA;
                    info.rightAngle = angleB;
                    info.apexAngle = angleC;
                    break;
                case "a":
                default:
                    info.base = a;
                    info.baseName = "a";
                    info.leftSide = c;
                    info.leftName = "c";
                    info.rightSide = b;
                    info.rightName = "b";
                    info.leftVertex = "B";
                    info.rightVertex = "C";
                    info.apexVertex = "A";
                    info.leftAngle = angleB;
                    info.rightAngle = angleC;
                    info.apexAngle = angleA;
                    break;
            }

            return info;
        }

        private void drawTriangle(Graphics2D g2, int w, int h) {
            BaseInfo info = chooseBase();

            double modelXA = (info.leftSide * info.leftSide + info.base * info.base
                    - info.rightSide * info.rightSide) / (2 * info.base);
            double modelYA = Math.sqrt(Math.max(0,
                    info.leftSide * info.leftSide - modelXA * modelXA));

            double minX = Math.min(0, Math.min(modelXA, info.base));
            double maxX = Math.max(0, Math.max(modelXA, info.base));
            double maxY = Math.max(modelYA, 1e-6);

            double modelW = Math.max(maxX - minX, 1e-6);
            double availableW = Math.max(w - 130, 50);
            double availableH = Math.max(h - 150, 50);
            double scale = Math.min(availableW / modelW, availableH / maxY);

            double drawW = modelW * scale;
            double drawH = maxY * scale;
            double offsetX = (w - drawW) / 2;
            double offsetY = (h - drawH) / 2 + 8;

            int leftX = (int) Math.round(offsetX + (0 - minX) * scale);
            int leftY = (int) Math.round(offsetY + (maxY - 0) * scale);
            int rightX = (int) Math.round(offsetX + (info.base - minX) * scale);
            int rightY = (int) Math.round(offsetY + (maxY - 0) * scale);
            int apexX = (int) Math.round(offsetX + (modelXA - minX) * scale);
            int apexY = (int) Math.round(offsetY + (maxY - modelYA) * scale);

            int centroidX = (leftX + rightX + apexX) / 3;
            int centroidY = (leftY + rightY + apexY) / 3;

            Color typeColor = colorForType(type);

            Path2D path = new Path2D.Double();
            path.moveTo(leftX, leftY);
            path.lineTo(rightX, rightY);
            path.lineTo(apexX, apexY);
            path.closePath();

            g2.setColor(new Color(typeColor.getRed(), typeColor.getGreen(),
                    typeColor.getBlue(), 42));
            g2.fill(path);
            g2.setColor(typeColor);
            g2.setStroke(new BasicStroke(2.5f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
            g2.draw(path);

            drawAngleArc(g2, leftX, leftY, rightX, rightY, apexX, apexY, info.leftAngle);
            drawAngleArc(g2, rightX, rightY, leftX, leftY, apexX, apexY, info.rightAngle);
            drawAngleArc(g2, apexX, apexY, leftX, leftY, rightX, rightY, info.apexAngle);

            drawSideLabel(g2, leftX, leftY, rightX, rightY, centroidX, centroidY,
                    info.baseName + " = " + format2(info.base), typeColor);
            drawSideLabel(g2, leftX, leftY, apexX, apexY, centroidX, centroidY,
                    info.leftName + " = " + format2(info.leftSide), typeColor);
            drawSideLabel(g2, rightX, rightY, apexX, apexY, centroidX, centroidY,
                    info.rightName + " = " + format2(info.rightSide), typeColor);

            drawVertexLabel(g2, leftX, leftY, info.leftVertex, centroidX, centroidY, typeColor);
            drawVertexLabel(g2, rightX, rightY, info.rightVertex, centroidX, centroidY, typeColor);
            drawVertexLabel(g2, apexX, apexY, info.apexVertex, centroidX, centroidY, typeColor);

            drawAreaLabel(g2, centroidX, centroidY);
            drawTypeBadge(g2, typeColor);
        }

        private void drawAngleArc(Graphics2D g2, int vx, int vy, int p1x, int p1y,
                int p2x, int p2y, double angle) {
            double a1 = Math.toDegrees(Math.atan2(-(p1y - vy), p1x - vx));
            double a2 = Math.toDegrees(Math.atan2(-(p2y - vy), p2x - vx));
            double delta = a2 - a1;
            while (delta > 180) {
                delta -= 360;
            }
            while (delta < -180) {
                delta += 360;
            }

            int r = 22;
            g2.setColor(new Color(ANGLE_COLOR.getRed(), ANGLE_COLOR.getGreen(),
                    ANGLE_COLOR.getBlue(), 190));
            g2.setStroke(new BasicStroke(1.6f));
            g2.draw(new Arc2D.Double(vx - r, vy - r, 2 * r, 2 * r, a1, delta, Arc2D.OPEN));

            double mid = a1 + delta / 2;
            double rad = Math.toRadians(mid);
            int lx = (int) Math.round(vx + Math.cos(rad) * (r + 18));
            int ly = (int) Math.round(vy - Math.sin(rad) * (r + 18));

            String text = format1(angle) + "Â°";
            g2.setFont(new Font("Segoe UI", Font.BOLD, 10));
            FontMetrics fm = g2.getFontMetrics();
            g2.setColor(new Color(71, 85, 105));
            g2.drawString(text, lx - fm.stringWidth(text) / 2,
                    ly + fm.getAscent() / 2 - 2);
        }

        private void drawSideLabel(Graphics2D g2, int x1, int y1, int x2, int y2,
                int cx, int cy, String text, Color color) {
            int mx = (x1 + x2) / 2;
            int my = (y1 + y2) / 2;
            double dx = mx - cx;
            double dy = my - cy;
            double len = Math.hypot(dx, dy);
            if (len < 1) {
                len = 1;
            }

            int lx = (int) Math.round(mx + dx / len * 20);
            int ly = (int) Math.round(my + dy / len * 20);

            g2.setFont(new Font("Segoe UI", Font.BOLD, 11));
            FontMetrics fm = g2.getFontMetrics();
            int tw = fm.stringWidth(text);
            int th = fm.getHeight();

            g2.setColor(new Color(255, 255, 255, 225));
            g2.fillRoundRect(lx - tw / 2 - 5, ly - th / 2 - 2, tw + 10, th + 4, 8, 8);
            g2.setColor(color);
            g2.drawString(text, lx - tw / 2, ly + fm.getAscent() / 2 - 2);
        }

        private void drawVertexLabel(Graphics2D g2, int x, int y, String text,
                int cx, int cy, Color color) {
            g2.setColor(Color.WHITE);
            g2.fillOval(x - 5, y - 5, 10, 10);
            g2.setColor(color);
            g2.setStroke(new BasicStroke(2f));
            g2.drawOval(x - 5, y - 5, 10, 10);

            double dx = x - cx;
            double dy = y - cy;
            double len = Math.hypot(dx, dy);
            if (len < 1) {
                len = 1;
            }

            int lx = (int) Math.round(x + dx / len * 18);
            int ly = (int) Math.round(y + dy / len * 18);

            g2.setFont(new Font("Segoe UI", Font.BOLD, 12));
            FontMetrics fm = g2.getFontMetrics();
            g2.setColor(color);
            g2.drawString(text, lx - fm.stringWidth(text) / 2,
                    ly + fm.getAscent() / 2 - 2);
        }

        private void drawAreaLabel(Graphics2D g2, int cx, int cy) {
            String text = format2(area) + " uÂ²";
            g2.setFont(new Font("Segoe UI", Font.BOLD, 13));
            FontMetrics fm = g2.getFontMetrics();
            int tw = fm.stringWidth(text);
            int th = fm.getHeight();

            g2.setColor(new Color(255, 255, 255, 232));
            g2.fillRoundRect(cx - tw / 2 - 8, cy - th / 2 - 4, tw + 16, th + 8, 10, 10);
            g2.setColor(AREA_COLOR);
            g2.drawString(text, cx - tw / 2, cy + fm.getAscent() / 2 - 2);
        }

        private void drawTypeBadge(Graphics2D g2, Color color) {
            String text = type;
            g2.setFont(new Font("Segoe UI", Font.BOLD, 11));
            FontMetrics fm = g2.getFontMetrics();
            int bw = fm.stringWidth(text) + 20;
            int bh = 24;

            g2.setColor(new Color(color.getRed(), color.getGreen(), color.getBlue(), 30));
            g2.fillRoundRect(16, 16, bw, bh, 12, 12);
            g2.setColor(color);
            g2.setStroke(new BasicStroke(1f));
            g2.drawRoundRect(16, 16, bw, bh, 12, 12);
            g2.drawString(text, 26, 16 + 16);
        }
    }

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) {
        }

        SwingUtilities.invokeLater(() -> {
            TriangleUtilsSwing app = new TriangleUtilsSwing();
            app.setVisible(true);
        });
    }
}