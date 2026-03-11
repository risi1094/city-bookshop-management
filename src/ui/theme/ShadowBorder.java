package ui.theme;

import javax.swing.border.Border;
import java.awt.*;

public class ShadowBorder implements Border {
    private final int radius;
    private final Color shadowColor;
    private final int shadowSize;
    private final int insetTop;
    private final int insetBottom;
    private final int insetLeft;
    private final int insetRight;

    public ShadowBorder(int radius) {
        this(radius, new Color(0, 0, 0, 120), 10, 6, 10, 10, 10);
    }

    public ShadowBorder(int radius, Color shadowColor, int shadowSize,
                        int insetTop, int insetBottom, int insetLeft, int insetRight) {
        this.radius = radius;
        this.shadowColor = shadowColor;
        this.shadowSize = Math.max(6, shadowSize);

        // keep small minimums only (no +12/+8)
        this.insetTop = Math.max(4, insetTop);
        this.insetBottom = Math.max(6, insetBottom);
        this.insetLeft = Math.max(6, insetLeft);
        this.insetRight = Math.max(6, insetRight);
    }

    @Override
    public Insets getBorderInsets(Component c) {
        return new Insets(insetTop, insetLeft, insetBottom, insetRight);
    }

    @Override
    public boolean isBorderOpaque() { return false; }

    @Override
    public void paintBorder(Component c, Graphics g, int x, int y, int width, int height) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        for (int i = 0; i < shadowSize; i++) {
            int alpha = (int) (shadowColor.getAlpha() * (1.0 - (i / (double) shadowSize)));
            g2.setColor(new Color(shadowColor.getRed(), shadowColor.getGreen(), shadowColor.getBlue(), Math.max(0, alpha)));
            g2.drawRoundRect(x + i, y + i, width - 1 - 2*i, height - 1 - 2*i, radius, radius);
        }
        g2.dispose();
    }
}
