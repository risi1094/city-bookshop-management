package ui.theme;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

/**
 * RoundedButton - premium button painting (rounded + subtle gradient + hover lift).
 * No external libraries.
 */
public class RoundedButton extends JButton {

    private Color gradA;
    private Color gradB;
    private Color textColor;

    private boolean hover = false;
    private boolean pressed = false;

    private boolean outline = false;
    private Color outlineColor = PremiumTheme.BORDER;

    public RoundedButton(String text, Color gradA, Color gradB, Color textColor) {
        super(text);
        this.gradA = gradA;
        this.gradB = gradB;
        this.textColor = textColor;

        setFont(new Font("Segoe UI", Font.BOLD, 12));
        setForeground(textColor);
        setFocusPainted(false);
        setBorderPainted(false);
        setContentAreaFilled(false);
        setOpaque(false);
        setCursor(new Cursor(Cursor.HAND_CURSOR));
        setBorder(BorderFactory.createEmptyBorder(10, 16, 10, 16));

        addMouseListener(new MouseAdapter() {
            @Override public void mouseEntered(MouseEvent e) { hover = true; repaint(); }
            @Override public void mouseExited(MouseEvent e)  { hover = false; pressed = false; repaint(); }
            @Override public void mousePressed(MouseEvent e) { pressed = true; repaint(); }
            @Override public void mouseReleased(MouseEvent e){ pressed = false; repaint(); }
        });
    }

    public void setOutline(boolean outline) {
        this.outline = outline;
        repaint();
    }

    public void setOutlineColor(Color outlineColor) {
        this.outlineColor = outlineColor;
        repaint();
    }

    @Override
    public Dimension getPreferredSize() {
        Dimension d = super.getPreferredSize();
        // a little more premium padding
        return new Dimension(Math.max(140, d.width + 18), Math.max(40, d.height + 10));
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);

        int w = getWidth();
        int h = getHeight();
        int arc = 16;

        // lift effect
        int yOff = pressed ? 1 : (hover ? -1 : 0);

        // shadow
        if (!outline) {
            g2.setColor(new Color(0, 0, 0, hover ? 110 : 80));
            g2.fillRoundRect(2, 3 + yOff, w - 4, h - 4, arc, arc);
        }

        // background gradient
        Color a = hover ? brighten(gradA, 0.10f) : gradA;
        Color b = hover ? brighten(gradB, 0.10f) : gradB;
        GradientPaint gp = new GradientPaint(0, 0, a, w, h, b);
        g2.setPaint(gp);
        g2.fillRoundRect(1, 1 + yOff, w - 2, h - 2, arc, arc);

        // glossy highlight
        g2.setColor(new Color(255, 255, 255, outline ? 35 : 45));
        g2.fillRoundRect(2, 2 + yOff, w - 4, (h / 2) - 2, arc, arc);

        // outline
        if (outline) {
            g2.setColor(outlineColor);
            g2.setStroke(new BasicStroke(1.2f));
            g2.drawRoundRect(1, 1 + yOff, w - 2, h - 2, arc, arc);
        }

        g2.dispose();
        super.paintComponent(g);
    }

    private static Color brighten(Color c, float amount) {
        int r = clamp((int) (c.getRed()   + 255 * amount));
        int g = clamp((int) (c.getGreen() + 255 * amount));
        int b = clamp((int) (c.getBlue()  + 255 * amount));
        return new Color(r, g, b, c.getAlpha());
    }

    private static int clamp(int v) {
        return Math.max(0, Math.min(255, v));
    }
}
