package ui.theme;

import javax.swing.*;
import javax.swing.border.Border;
import javax.swing.table.JTableHeader;
import java.awt.*;

/**
 * PremiumTheme (Dark Mode) - premium dark UI styling for Swing (no external libs).
 *
 * Goals:
 *  - Real dark mode (not flat light UI)
 *  - Premium “card + glow + rounded” look
 *  - Consistent tables/tabs/inputs/buttons across the app
 */
public final class PremiumTheme {

    // ---- Dark palette ----
    public static final Color BG         = new Color(11, 18, 32);   // #0B1220
    public static final Color SURFACE    = new Color(15, 23, 42);   // #0F172A
    public static final Color SURFACE_2  = new Color(17, 28, 51);   // #111C33
    public static final Color BORDER     = new Color(34, 48, 74);   // #22304A

    public static final Color TEXT       = new Color(229, 231, 235); // #E5E7EB
    public static final Color MUTED      = new Color(148, 163, 184); // #94A3B8
    public static final Color MUTED_2    = new Color(100, 116, 139); // #64748B

    // Accents (slightly neon on dark)
    public static final Color ACCENT     = new Color(99, 102, 241);  // indigo
    public static final Color ACCENT_2   = new Color(59, 130, 246);  // blue
    public static final Color SUCCESS    = new Color(34, 197, 94);
    public static final Color WARNING    = new Color(245, 158, 11);
    public static final Color DANGER     = new Color(239, 68, 68);

    public static final Color TABLE_ROW  = new Color(13, 20, 38);
    public static final Color SELECTION  = new Color(37, 99, 235);

    private static boolean applied = false;

    private PremiumTheme() {}

    /** Apply global look & feel + UI defaults once. Safe to call multiple times. */
    public static void apply() {
        if (applied) return;
        applied = true;

        // Nimbus is available on most JREs; we then override defaults for dark mode.
        try {
            for (UIManager.LookAndFeelInfo info : UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equalsIgnoreCase(info.getName())) {
                    UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (Exception ignored) {}

        Font base = new Font("Segoe UI", Font.PLAIN, 13);
        UIManager.put("defaultFont", base);

        // ---- Core surfaces ----
        UIManager.put("Panel.background", BG);
        UIManager.put("Viewport.background", BG);
        UIManager.put("Label.foreground", TEXT);
        UIManager.put("OptionPane.background", BG);
        UIManager.put("OptionPane.messageForeground", TEXT);

        // Inputs
        UIManager.put("TextField.font", base);
        UIManager.put("PasswordField.font", base);
        UIManager.put("TextField.background", SURFACE_2);
        UIManager.put("PasswordField.background", SURFACE_2);
        UIManager.put("TextField.foreground", TEXT);
        UIManager.put("PasswordField.foreground", TEXT);
        UIManager.put("TextField.caretForeground", TEXT);
        UIManager.put("PasswordField.caretForeground", TEXT);
        UIManager.put("TextField.inactiveForeground", MUTED);
        UIManager.put("PasswordField.inactiveForeground", MUTED);

        // Tables
        UIManager.put("Table.font", base);
        UIManager.put("Table.background", SURFACE);
        UIManager.put("Table.foreground", TEXT);
        UIManager.put("Table.gridColor", BORDER);
        UIManager.put("Table.selectionBackground", SELECTION);
        UIManager.put("Table.selectionForeground", Color.WHITE);
        UIManager.put("TableHeader.background", SURFACE_2);
        UIManager.put("TableHeader.foreground", MUTED);

        // Tabs
        UIManager.put("TabbedPane.font", new Font("Segoe UI", Font.BOLD, 12));
        UIManager.put("TabbedPane.background", BG);
        UIManager.put("TabbedPane.foreground", TEXT);
        UIManager.put("TabbedPane.selected", SURFACE);

        // Scrollbars
        UIManager.put("ScrollBar.thumb", new Color(51, 65, 85));
        UIManager.put("ScrollBar.thumbDarkShadow", new Color(30, 41, 59));
        UIManager.put("ScrollBar.thumbHighlight", new Color(71, 85, 105));
        UIManager.put("ScrollBar.track", BG);
        UIManager.put("ScrollBar.trackHighlight", BG);

        // Misc
        UIManager.put("ToolTip.background", SURFACE_2);
        UIManager.put("ToolTip.foreground", TEXT);
        UIManager.put("ToolTip.border", BorderFactory.createLineBorder(BORDER));
    }

    public static Font h1() { return new Font("Segoe UI", Font.BOLD, 26); }
    public static Font h2() { return new Font("Segoe UI", Font.BOLD, 16); }
    public static Font body() { return new Font("Segoe UI", Font.PLAIN, 13); }

    public static Border roundedBorder(Color c) { return new RoundedBorder(12, c); }
    public static Border roundedBorder(int r, Color c) { return new RoundedBorder(r, c); }

    public static JTextField textField(int columns) {
        JTextField tf = new JTextField(columns);
        tf.setFont(body());
        tf.setForeground(TEXT);
        tf.setCaretColor(TEXT);
        tf.setBackground(SURFACE_2);
        tf.setBorder(BorderFactory.createCompoundBorder(
            roundedBorder(12, BORDER),
            BorderFactory.createEmptyBorder(10, 12, 10, 12)
        ));
        return tf;
    }

    public static JPasswordField passwordField(int columns) {
        JPasswordField pf = new JPasswordField(columns);
        pf.setFont(body());
        pf.setForeground(TEXT);
        pf.setCaretColor(TEXT);
        pf.setBackground(SURFACE_2);
        pf.setBorder(BorderFactory.createCompoundBorder(
            roundedBorder(12, BORDER),
            BorderFactory.createEmptyBorder(10, 12, 10, 12)
        ));
        return pf;
    }

    // ----- Buttons (rounded + subtle gradient) -----
    public static JButton primaryButton(String text) {
        return new RoundedButton(text, ACCENT, ACCENT_2, Color.WHITE);
    }

    public static JButton successButton(String text) {
        return new RoundedButton(text, new Color(22, 163, 74), SUCCESS, Color.WHITE);
    }

    public static JButton dangerButton(String text) {
        return new RoundedButton(text, new Color(220, 38, 38), DANGER, Color.WHITE);
    }

    public static JButton ghostButton(String text) {
        RoundedButton b = new RoundedButton(text, SURFACE, SURFACE_2, TEXT);
        b.setOutline(true);
        b.setOutlineColor(BORDER);
        return b;
    }

    /** Wrap a component in a rounded "card" surface. */
    public static RoundedPanel card(Component child, int pad) {
        RoundedPanel p = new RoundedPanel(18);
        p.setBackground(SURFACE);
        p.setLayout(new BorderLayout());
        p.setBorder(BorderFactory.createCompoundBorder(
            new ShadowBorder(16, new Color(0,0,0,120), 10, 6, 10, 10, 10),
            BorderFactory.createEmptyBorder(pad, pad, pad, pad)
        ));
        p.add(child, BorderLayout.CENTER);
        return p;
    }

    public static void styleTable(JTable table) {
        table.setRowHeight(34);
        table.setIntercellSpacing(new Dimension(0, 10));
        table.setShowVerticalLines(false);
        table.setShowHorizontalLines(false);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        table.setFont(body());
        table.setBackground(SURFACE);
        table.setForeground(TEXT);
        table.setSelectionBackground(SELECTION);
        table.setSelectionForeground(Color.WHITE);

        JTableHeader header = table.getTableHeader();
        header.setFont(new Font("Segoe UI", Font.BOLD, 12));
        header.setForeground(MUTED);
        header.setBackground(SURFACE_2);
        header.setReorderingAllowed(false);

        table.setBorder(BorderFactory.createEmptyBorder(6, 6, 6, 6));
    }
}
