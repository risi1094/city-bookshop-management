 package ui;

import model.*;
import service.UserService;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.*;

public class LoginWindow extends JFrame {

    private JTextField txtUsername;
    private JPasswordField txtPassword;
    private JLabel lblMessage;
    private JCheckBox rememberMe;
    private JButton btnTogglePwd;

    private boolean pwdVisible = false;

    private final UserService userService;

    // Theme colors (match your dashboards)
    private final Color MAIN_BG = new Color(245, 246, 248);
    private final Color CARD_BG = Color.WHITE;

    private final Color PRIMARY = new Color(22, 118, 242);
    private final Color DANGER  = new Color(200, 38, 38);
    private final Color TEXT = new Color(25, 25, 25);
    private final Color MUTED = new Color(90, 90, 90);

    private final Color BORDER = new Color(220, 224, 230);
    private final Color INPUT_BG = Color.WHITE;

    public LoginWindow() {
        this.userService = new UserService();

        applyLookAndFeel();

        setTitle("City Bookshop - Login");
        setSize(1120, 660);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);
        setLayout(new BorderLayout());

        buildUI();
        setVisible(true);
    }

    private void applyLookAndFeel() {
        try { UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName()); }
        catch (Exception ignored) {}

        UIManager.put("TextField.background", Color.WHITE);
        UIManager.put("TextField.foreground", new Color(35, 35, 35));
        UIManager.put("PasswordField.background", Color.WHITE);
        UIManager.put("PasswordField.foreground", new Color(35, 35, 35));
        UIManager.put("ComboBox.background", Color.WHITE);
        UIManager.put("ComboBox.foreground", new Color(35, 35, 35));
    }

    private void buildUI() {
        JPanel root = new JPanel(new BorderLayout());
        root.setBackground(MAIN_BG);
        setContentPane(root);

        // ================= LEFT (BANNER) =================
        GradientPanel left = new GradientPanel(
                new Color(18, 74, 160),
                new Color(10, 36, 86)
        );
        left.setPreferredSize(new Dimension(460, 660));
        left.setLayout(new BoxLayout(left, BoxLayout.Y_AXIS));
        left.setBorder(new EmptyBorder(48, 44, 48, 44));

        JLabel welcome = new JLabel("WELCOME");
        welcome.setForeground(Color.WHITE);
        welcome.setFont(new Font("Segoe UI", Font.BOLD, 44));

        JLabel subtitle = new JLabel("City Bookshop Management System");
        subtitle.setForeground(new Color(220, 230, 245));
        subtitle.setFont(new Font("Segoe UI", Font.PLAIN, 14));

        JLabel desc = new JLabel("<html>"
                + "<div style='width:320px;'>"
                + "Sign in to manage <b>Inventory</b>, <b>Categories</b>, and <b>Users</b>.<br>"
                + "Low stock rows will be highlighted for quick action."
                + "</div></html>");
        desc.setForeground(new Color(200, 215, 240));
        desc.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        desc.setBorder(new EmptyBorder(14, 0, 0, 0));

        JPanel circles = new JPanel() {
            @Override protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(new Color(255,255,255,35));
                g2.fillOval(10, 30, 120, 120);
                g2.setColor(new Color(255,255,255,25));
                g2.fillOval(120, 90, 190, 190);
                g2.setColor(new Color(255,255,255,18));
                g2.fillOval(40, 190, 260, 260);
                g2.dispose();
            }
        };
        circles.setOpaque(false);
        circles.setPreferredSize(new Dimension(360, 340));
        circles.setMaximumSize(new Dimension(360, 340));

        left.add(welcome);
        left.add(Box.createRigidArea(new Dimension(0, 8)));
        left.add(subtitle);
        left.add(desc);
        left.add(Box.createRigidArea(new Dimension(0, 22)));
        left.add(circles);
        left.add(Box.createVerticalGlue());

        JLabel footer = new JLabel("CITY BOOKSHOP • Secure Login");
        footer.setForeground(new Color(210, 225, 245));
        footer.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        left.add(footer);

        // ================= RIGHT (CARD) =================
        JPanel right = new JPanel(new GridBagLayout());
        right.setBackground(MAIN_BG);

        ShadowPanel shadowCard = new ShadowPanel();
        shadowCard.setLayout(new BorderLayout());
        shadowCard.setOpaque(false);
        shadowCard.setPreferredSize(new Dimension(520, 470));

        RoundedPanel card = new RoundedPanel(24);
        card.setBackground(CARD_BG);
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBorder(new EmptyBorder(34, 38, 30, 38));

        JLabel signIn = new JLabel("Sign in");
        signIn.setFont(new Font("Segoe UI", Font.BOLD, 30));
        signIn.setForeground(TEXT);
        signIn.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel small = new JLabel("Use your username & password to continue");
        small.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        small.setForeground(MUTED);
        small.setAlignmentX(Component.LEFT_ALIGNMENT);

        card.add(signIn);
        card.add(Box.createRigidArea(new Dimension(0, 6)));
        card.add(small);
        card.add(Box.createRigidArea(new Dimension(0, 22)));

        // Username
        card.add(fieldLabel("Username"));
        txtUsername = premiumField();
        txtUsername.setAlignmentX(Component.LEFT_ALIGNMENT);
        card.add(txtUsername);
        card.add(Box.createRigidArea(new Dimension(0, 14)));

        // Password row with show button
        card.add(fieldLabel("Password"));
        JPanel pwdRow = new JPanel(new BorderLayout(10, 0));
        pwdRow.setOpaque(false);
        pwdRow.setAlignmentX(Component.LEFT_ALIGNMENT);

        txtPassword = premiumPasswordField();
        pwdRow.add(txtPassword, BorderLayout.CENTER);

        btnTogglePwd = new JButton("SHOW");
        styleSmallGhost(btnTogglePwd);
        btnTogglePwd.setPreferredSize(new Dimension(90, 44));
        btnTogglePwd.addActionListener(e -> togglePassword());
        pwdRow.add(btnTogglePwd, BorderLayout.EAST);

        card.add(pwdRow);
        card.add(Box.createRigidArea(new Dimension(0, 10)));

        JPanel row2 = new JPanel(new BorderLayout());
        row2.setOpaque(false);
        row2.setAlignmentX(Component.LEFT_ALIGNMENT);

        rememberMe = new JCheckBox("Remember me");
        rememberMe.setOpaque(false);
        rememberMe.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        rememberMe.setForeground(MUTED);

        JLabel hint = new JLabel("Tip: Press Enter to login");
        hint.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        hint.setForeground(new Color(120, 120, 120));

        row2.add(rememberMe, BorderLayout.WEST);
        row2.add(hint, BorderLayout.EAST);

        card.add(row2);
        card.add(Box.createRigidArea(new Dimension(0, 18)));

        JButton btnLogin = new JButton("Login");
        stylePrimary(btnLogin);

        JButton btnClear = new JButton("Clear");
        styleDanger(btnClear);

        JPanel btnRow = new JPanel(new GridLayout(1, 2, 12, 0));
        btnRow.setOpaque(false);
        btnRow.setAlignmentX(Component.LEFT_ALIGNMENT);
        btnRow.add(btnLogin);
        btnRow.add(btnClear);

        card.add(btnRow);
        card.add(Box.createRigidArea(new Dimension(0, 14)));

        lblMessage = new JLabel(" ");
        lblMessage.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        lblMessage.setForeground(DANGER);
        lblMessage.setAlignmentX(Component.LEFT_ALIGNMENT);
        card.add(lblMessage);

        shadowCard.add(card, BorderLayout.CENTER);
        right.add(shadowCard);

        root.add(left, BorderLayout.WEST);
        root.add(right, BorderLayout.CENTER);

        // Actions
        btnLogin.addActionListener(e -> doLogin());
        txtPassword.addActionListener(e -> doLogin());
        txtUsername.addActionListener(e -> txtPassword.requestFocus());

        btnClear.addActionListener(e -> {
            txtUsername.setText("");
            txtPassword.setText("");
            lblMessage.setText(" ");
            txtUsername.requestFocus();
        });

        SwingUtilities.invokeLater(() -> txtUsername.requestFocus());
    }

    private void togglePassword() {
        pwdVisible = !pwdVisible;
        if (pwdVisible) {
            txtPassword.setEchoChar((char) 0);
            btnTogglePwd.setText("HIDE");
        } else {
            txtPassword.setEchoChar('•');
            btnTogglePwd.setText("SHOW");
        }
    }

    private void doLogin() {
        String username = txtUsername.getText().trim();
        String password = new String(txtPassword.getPassword()).trim();

        if (username.isEmpty() || password.isEmpty()) {
            lblMessage.setText("Enter username and password!");
            return;
        }

        try {
            User user = userService.authenticate(username, password);

            if (user != null) {
                dispose();

                if (user instanceof Manager) {
                    new ManagerDashboard((Manager) user);
                } else if (user instanceof Cashier) {
                    new CashierDashboard((Cashier) user);
                } else {
                    JOptionPane.showMessageDialog(this, "Unknown role!", "Error", JOptionPane.ERROR_MESSAGE);
                    new LoginWindow();
                }

            } else {
                lblMessage.setText("Invalid Username or Password");
            }

        } catch (Exception ex) {
            lblMessage.setText("Error: " + ex.getMessage());
        }
    }

    // ===================== UI Helpers =====================
    private JLabel fieldLabel(String text) {
        JLabel l = new JLabel(text);
        l.setFont(new Font("Segoe UI", Font.BOLD, 13));
        l.setForeground(TEXT);
        l.setAlignmentX(Component.LEFT_ALIGNMENT);
        l.setBorder(new EmptyBorder(0, 2, 6, 0));
        return l;
    }

    private JTextField premiumField() {
        JTextField t = new JTextField();
        t.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        t.setPreferredSize(new Dimension(420, 44));
        t.setMaximumSize(new Dimension(Integer.MAX_VALUE, 44));
        t.setBackground(INPUT_BG);
        t.setForeground(new Color(35, 35, 35));
        t.setCaretColor(new Color(35, 35, 35));
        t.setBorder(new RoundedBorder(BORDER, 16, new Insets(10, 12, 10, 12)));

        t.addFocusListener(new FocusAdapter() {
            @Override public void focusGained(FocusEvent e) {
                t.setBorder(new RoundedBorder(new Color(160, 200, 255), 16, new Insets(10, 12, 10, 12)));
            }
            @Override public void focusLost(FocusEvent e) {
                t.setBorder(new RoundedBorder(BORDER, 16, new Insets(10, 12, 10, 12)));
            }
        });
        return t;
    }

    private JPasswordField premiumPasswordField() {
        JPasswordField p = new JPasswordField();
        p.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        p.setPreferredSize(new Dimension(420, 44));
        p.setMaximumSize(new Dimension(Integer.MAX_VALUE, 44));
        p.setBackground(INPUT_BG);
        p.setForeground(new Color(35, 35, 35));
        p.setCaretColor(new Color(35, 35, 35));
        p.setEchoChar('•');
        p.setBorder(new RoundedBorder(BORDER, 16, new Insets(10, 12, 10, 12)));

        p.addFocusListener(new FocusAdapter() {
            @Override public void focusGained(FocusEvent e) {
                p.setBorder(new RoundedBorder(new Color(160, 200, 255), 16, new Insets(10, 12, 10, 12)));
            }
            @Override public void focusLost(FocusEvent e) {
                p.setBorder(new RoundedBorder(BORDER, 16, new Insets(10, 12, 10, 12)));
            }
        });
        return p;
    }

    private void stylePrimary(JButton b) {
        b.setFont(new Font("Segoe UI", Font.BOLD, 15));
        b.setFocusPainted(false);
        b.setBorderPainted(false);
        b.setOpaque(true);
        b.setBackground(PRIMARY);
        b.setForeground(Color.WHITE);
        b.setCursor(new Cursor(Cursor.HAND_CURSOR));
        b.setPreferredSize(new Dimension(220, 46));
    }

    private void styleDanger(JButton b) {
        b.setFont(new Font("Segoe UI", Font.BOLD, 15));
        b.setFocusPainted(false);
        b.setBorderPainted(false);
        b.setOpaque(true);
        b.setBackground(DANGER);
        b.setForeground(Color.WHITE);
        b.setCursor(new Cursor(Cursor.HAND_CURSOR));
        b.setPreferredSize(new Dimension(220, 46));
    }

    private void styleSmallGhost(JButton b) {
        b.setFont(new Font("Segoe UI", Font.BOLD, 12));
        b.setFocusPainted(false);
        b.setBackground(new Color(240, 242, 246));
        b.setForeground(new Color(40, 40, 40));
        b.setBorderPainted(false);
        b.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }

    // ===================== Custom Components =====================

    static class GradientPanel extends JPanel {
        private final Color c1, c2;
        GradientPanel(Color c1, Color c2) { this.c1 = c1; this.c2 = c2; setOpaque(false); }

        @Override protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            int w = getWidth(), h = getHeight();
            GradientPaint gp = new GradientPaint(0, 0, c1, 0, h, c2);
            g2.setPaint(gp);
            g2.fillRect(0, 0, w, h);

            g2.dispose();
            super.paintComponent(g);
        }
    }

    static class RoundedPanel extends JPanel {
        private final int radius;
        RoundedPanel(int radius) { this.radius = radius; setOpaque(false); }

        @Override protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(getBackground());
            g2.fillRoundRect(0, 0, getWidth(), getHeight(), radius, radius);
            g2.dispose();
            super.paintComponent(g);
        }
    }

    static class ShadowPanel extends JPanel {
        ShadowPanel() { setOpaque(false); setBorder(new EmptyBorder(10, 10, 14, 12)); }

        @Override protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            int x = 14, y = 12;
            int w = getWidth() - 28;
            int h = getHeight() - 28;

            for (int i = 10; i >= 1; i--) {
                g2.setColor(new Color(0, 0, 0, 10 - i));
                g2.fillRoundRect(x - i, y - i, w + (i * 2), h + (i * 2), 26, 26);
            }
            g2.dispose();
        }
    }

    static class RoundedBorder implements javax.swing.border.Border {
        private final Color color;
        private final int radius;
        private final Insets padding;

        RoundedBorder(Color color, int radius, Insets padding) {
            this.color = color;
            this.radius = radius;
            this.padding = padding;
        }

        @Override public Insets getBorderInsets(Component c) { return padding; }
        @Override public boolean isBorderOpaque() { return false; }

        @Override
        public void paintBorder(Component c, Graphics g, int x, int y, int width, int height) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(color);
            g2.drawRoundRect(x, y, width - 1, height - 1, radius, radius);
            g2.dispose();
        }
    }
}