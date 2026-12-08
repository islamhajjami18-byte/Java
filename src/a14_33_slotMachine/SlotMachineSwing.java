package a14_33_slotMachine;

import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.image.BufferedImage;
import java.io.File;
import javax.imageio.ImageIO;

public class SlotMachineSwing extends JFrame {

    private static final Color GOLD = new Color(255, 215, 0);
    private static final Color GOLD_DARK = new Color(218, 165, 32);
    private static final Color MACHINE_RED = new Color(180, 30, 30);
    private static final Color BOOTSTRAP_SUCCESS = new Color(25, 135, 84);
    private static final Color BOOTSTRAP_DANGER = new Color(220, 53, 69);

    private final JLabel reel1Label;
    private final JLabel reel2Label;
    private final JLabel reel3Label;
    private final JLabel playerMoneyLabel;
    private final JLabel machineMoneyLabel;
    private final JLabel resultLabel;
    private final JLabel prizeLabel;
    private final JButton playButton;
    private final JButton resetButton;
    private BufferedImage backgroundImage;

    private static final String[] IMAGE_FILES = {"", "orange.png", "bananas.png", "appel.png", "lemon.png", "watermelon.png", "star.png"};
    private static final int iniatlMoneyPlayer = SlotMachine.moneyPlayer;
    private static final int iniatlMoneyMachine = SlotMachine.moneyMachine;

    public SlotMachineSwing() {
        try {
            String bgPath = "src" + File.separator + "a14_33_slotMachine" + File.separator + "img" + File.separator + "background3.jpg";
            backgroundImage = ImageIO.read(new File(bgPath));
        } catch (Exception e) {
            backgroundImage = null;
        }

        reel1Label = createReelLabel();
        reel2Label = createReelLabel();
        reel3Label = createReelLabel();
        playerMoneyLabel = createMoneyLabel(SlotMachine.moneyPlayer);
        machineMoneyLabel = createMoneyLabel(SlotMachine.moneyMachine);
        resultLabel = new JLabel(" ");
        prizeLabel = new JLabel(" ");
        playButton = createStyledButton("SPIN", GOLD_DARK);
        resetButton = createStyledButton("RESET", MACHINE_RED);

        setTitle("Slot Machine");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setResizable(false);

        JPanel root = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                if (backgroundImage != null) {
                    g.drawImage(backgroundImage, 0, 0, getWidth(), getHeight(), this);
                }
            }
        };
        root.setLayout(new BoxLayout(root, BoxLayout.Y_AXIS));
        root.setOpaque(false);

        root.add(Box.createVerticalStrut(20));

        root.add(createHeaderPanel());
        root.add(Box.createVerticalStrut(10));
        root.add(wrapHorizontal(createMoneyPanel(), 60));
        root.add(Box.createVerticalStrut(30));
        root.add(createReelsPanel());
        root.add(Box.createVerticalStrut(20));
        root.add(wrapHorizontal(createResultPanel(), 220));
        root.add(Box.createVerticalStrut(20));
        root.add(createButtonsPanel());
        root.add(Box.createVerticalGlue());

        setContentPane(root);
        setSize(1000, 800);
        setLocationRelativeTo(null);

        showDefaultReels();
    }

    private void showDefaultReels() {
        reel1Label.setIcon(loadScaledIcon("star.png", 120, 120));
        reel2Label.setIcon(loadScaledIcon("star.png", 120, 120));
        reel3Label.setIcon(loadScaledIcon("star.png", 120, 120));
    }

    private JPanel createHeaderPanel() {
        JLabel title = new JLabel("SLOT MACHINE", SwingConstants.CENTER);
        title.setFont(new Font("Impact", Font.PLAIN, 36));
        title.setForeground(GOLD);

        JPanel header = new JPanel(new BorderLayout()) {
            final int H = 90;
            @Override protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setColor(new Color(30, 30, 30, 200));
                g2.fillRect(0, 0, getWidth(), getHeight());
                g2.dispose();
                super.paintComponent(g);
            }
            @Override public boolean isOpaque() { return false; }
            @Override public Dimension getPreferredSize() { return new Dimension(super.getPreferredSize().width, H); }
            @Override public Dimension getMinimumSize() { return getPreferredSize(); }
            @Override public Dimension getMaximumSize() { return getPreferredSize(); }
        };
        header.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(GOLD, 3),
            BorderFactory.createEmptyBorder(0, 20, 0, 20)
        ));
        header.add(title, BorderLayout.CENTER);

        return header;
    }

    private JPanel createMoneyPanel() {
        JPanel panel = new JPanel(new GridLayout(1, 2, 15, 0));
        panel.setOpaque(false);
        panel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 90));

        panel.add(createMoneyCard("PLAYER", playerMoneyLabel, GOLD));
        panel.add(createMoneyCard("MACHINE", machineMoneyLabel, Color.WHITE));

        return panel;
    }

    private JPanel createMoneyCard(String title, JLabel moneyLabel, Color color) {
        JPanel card = createSemiTransparentPanel(new Color(30, 30, 30, 200));
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(GOLD_DARK, 2),
            BorderFactory.createEmptyBorder(10, 20, 10, 20)
        ));

        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(new Font("Monospaced", Font.BOLD, 14));
        titleLabel.setForeground(new Color(220, 220, 220));
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        moneyLabel.setFont(new Font("Monospaced", Font.BOLD, 28));
        moneyLabel.setForeground(color);
        moneyLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        card.add(titleLabel);
        card.add(Box.createVerticalStrut(4));
        card.add(moneyLabel);

        return card;
    }

    private JLabel createMoneyLabel(int amount) {
        JLabel label = new JLabel("$" + amount);
        return label;
    }

    private JPanel createReelsPanel() {
        JPanel outer = new JPanel(new BorderLayout()) {
            final int H = 200;
            @Override public Dimension getPreferredSize() { return new Dimension(super.getPreferredSize().width, H); }
            @Override public Dimension getMinimumSize() { return getPreferredSize(); }
            @Override public Dimension getMaximumSize() { return getPreferredSize(); }
        };
        outer.setOpaque(false);
        outer.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(GOLD, 3),
                BorderFactory.createLineBorder(GOLD_DARK, 1)
            ),
            BorderFactory.createEmptyBorder(10, 10, 10, 10)
        ));

        JPanel reels = new JPanel(new GridLayout(1, 3, 10, 0));
        reels.setOpaque(false);
        reels.setMaximumSize(new Dimension(480, 180));

        reels.add(createReelCard(reel1Label));
        reels.add(createReelCard(reel2Label));
        reels.add(createReelCard(reel3Label));

        JPanel wrapper = new JPanel();
        wrapper.setLayout(new BoxLayout(wrapper, BoxLayout.X_AXIS));
        wrapper.setOpaque(false);
        wrapper.add(Box.createHorizontalGlue());
        wrapper.add(reels);
        wrapper.add(Box.createHorizontalGlue());

        outer.add(wrapper, BorderLayout.CENTER);
        return outer;
    }

    private JPanel createReelCard(JLabel reelLabel) {
        JPanel card = new JPanel(new GridBagLayout());
        card.setBackground(new Color(255, 255, 255, 200));
        card.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(GOLD_DARK, 2),
            BorderFactory.createEmptyBorder(5, 5, 5, 5)
        ));
        card.add(reelLabel);
        return card;
    }

    private JPanel wrapHorizontal(JPanel panel, int margin) {
        JPanel wrapper = new JPanel();
        wrapper.setLayout(new BoxLayout(wrapper, BoxLayout.X_AXIS));
        wrapper.setOpaque(false);
        wrapper.add(Box.createHorizontalStrut(margin));
        wrapper.add(panel);
        wrapper.add(Box.createHorizontalStrut(margin));
        return wrapper;
    }

    private JPanel createSemiTransparentPanel(Color bgColor) {
        return new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setColor(bgColor);
                g2.fillRect(0, 0, getWidth(), getHeight());
                g2.dispose();
                super.paintComponent(g);
            }
            @Override
            public boolean isOpaque() { return false; }
        };
    }

    private JLabel createReelLabel() {
        JLabel label = new JLabel();
        label.setHorizontalAlignment(SwingConstants.CENTER);
        return label;
    }

    private JPanel createResultPanel() {
        JPanel panel = createSemiTransparentPanel(new Color(30, 30, 30, 230));
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(GOLD_DARK, 2),
            BorderFactory.createEmptyBorder(10, 20, 10, 20)
        ));
        panel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 100));

        resultLabel.setFont(new Font("Monospaced", Font.BOLD, 22));
        resultLabel.setForeground(Color.WHITE);
        resultLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        resultLabel.setHorizontalAlignment(SwingConstants.CENTER);

        prizeLabel.setFont(new Font("Monospaced", Font.BOLD, 28));
        prizeLabel.setForeground(GOLD);
        prizeLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        prizeLabel.setHorizontalAlignment(SwingConstants.CENTER);

        panel.add(resultLabel);
        panel.add(Box.createVerticalStrut(4));
        panel.add(prizeLabel);

        return panel;
    }

    private JPanel createButtonsPanel() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 0));
        panel.setOpaque(false);
        panel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 65));

        playButton.setPreferredSize(new Dimension(160, 50));
        resetButton.setPreferredSize(new Dimension(160, 50));

        panel.add(playButton);
        panel.add(resetButton);

        playButton.addActionListener(e -> doPlay());
        resetButton.addActionListener(e -> doReset());

        return panel;
    }

    private void doPlay() {
    	resultLabel.setText("");
        if (SlotMachine.moneyPlayer < SlotMachine.BET) {
            resultLabel.setText("NO MORE MONEY!");
            resultLabel.setForeground(BOOTSTRAP_DANGER);
            prizeLabel.setText(" ");
            playButton.setEnabled(false);
            return;
        }

        if (SlotMachine.moneyMachine < SlotMachine.BET * 11) {
            resultLabel.setText("MACHINE HAS NO MONEY!");
            resultLabel.setForeground(BOOTSTRAP_DANGER);
            prizeLabel.setText(" ");
            playButton.setEnabled(false);
            return;
        }

        byte fruit1 = SlotMachine.randomFruit();
        byte fruit2 = SlotMachine.randomFruit();
        byte fruit3 = SlotMachine.randomFruit();

        resultLabel.setText(" ");
        resultLabel.setForeground(new Color(180, 180, 180));
        prizeLabel.setText(" ");

        animateReels(fruit1, fruit2, fruit3, () -> {
            String res = SlotMachine.result(fruit1, fruit2, fruit3);
            int moneyPrize = SlotMachine.prize(res);
            SlotMachine.moneyPlayer += moneyPrize - SlotMachine.BET;
            SlotMachine.moneyMachine = SlotMachine.moneyMachine - moneyPrize + SlotMachine.BET;

            playerMoneyLabel.setText("$" + SlotMachine.moneyPlayer);
            machineMoneyLabel.setText("$" + SlotMachine.moneyMachine);
            resultLabel.setText(res);

            if (moneyPrize > 0) {
                prizeLabel.setText("YOU WIN $" + moneyPrize + "!");
                prizeLabel.setForeground(GOLD);
                resultLabel.setForeground(BOOTSTRAP_SUCCESS);
            } else {
                prizeLabel.setText("YOU LOSE $" + SlotMachine.BET);
                prizeLabel.setForeground(BOOTSTRAP_DANGER);
                resultLabel.setForeground(BOOTSTRAP_DANGER);
            }

            if (SlotMachine.moneyPlayer < SlotMachine.BET) {
                resultLabel.setText("GAME OVER - NO MORE MONEY!");
                resultLabel.setForeground(BOOTSTRAP_DANGER);
                prizeLabel.setText(" ");
                playButton.setEnabled(false);
            }
        });
    }

    private void animateReels(byte f1, byte f2, byte f3, Runnable onDone) {
        Timer timer = new Timer(80, null);
        final int[] count = {0};
        timer.addActionListener(e -> {
            count[0]++;
            if (count[0] <= 8) {
                reel1Label.setIcon(loadScaledIcon(IMAGE_FILES[SlotMachine.randomFruit()], 120, 120));
                reel2Label.setIcon(loadScaledIcon(IMAGE_FILES[SlotMachine.randomFruit()], 120, 120));
                reel3Label.setIcon(loadScaledIcon(IMAGE_FILES[SlotMachine.randomFruit()], 120, 120));
            } else {
                timer.stop();
                reel1Label.setIcon(loadScaledIcon(IMAGE_FILES[f1], 120, 120));
                reel2Label.setIcon(loadScaledIcon(IMAGE_FILES[f2], 120, 120));
                reel3Label.setIcon(loadScaledIcon(IMAGE_FILES[f3], 120, 120));
                onDone.run();
            }
        });
        timer.start();
    }

    private void doReset() {
        SlotMachine.moneyPlayer = iniatlMoneyPlayer;
        SlotMachine.moneyMachine = iniatlMoneyMachine;
        playerMoneyLabel.setText("$" + SlotMachine.moneyPlayer);
        machineMoneyLabel.setText("$" + SlotMachine.moneyMachine);
        resultLabel.setText(" ");
        prizeLabel.setText(" ");
        playButton.setEnabled(true);
        showDefaultReels();
    }

    private ImageIcon loadScaledIcon(String filename, int w, int h) {
        String path = "src" + File.separator + "a14_33_slotMachine" + File.separator + "img" + File.separator + filename;
        ImageIcon icon = new ImageIcon(path);
        Image img = icon.getImage().getScaledInstance(w, h, Image.SCALE_SMOOTH);
        return new ImageIcon(img);
    }

    private JButton createStyledButton(String text, Color bgColor) {
        JButton btn = new JButton(text) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                Color bg = !isEnabled() ? new Color(80, 80, 80)
                    : (getModel().isPressed() ? bgColor.darker() : (getModel().isRollover() ? bgColor.brighter() : bgColor));
                g2.setColor(bg);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 15, 15);
                g2.dispose();
                super.paintComponent(g);
            }
        };
        btn.setFont(new Font("Monospaced", Font.BOLD, 18));
        btn.setForeground(Color.WHITE);
        btn.setBorderPainted(false);
        btn.setContentAreaFilled(false);
        btn.setFocusPainted(false);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        return btn;
    }

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) {}

        SwingUtilities.invokeLater(() -> {
            SlotMachineSwing app = new SlotMachineSwing();
            app.setVisible(true);
        });
    }
}
