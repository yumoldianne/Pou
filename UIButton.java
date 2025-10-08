// File: UIButton.java
import java.awt.*;

/**
 * Custom UI button component for the Pou Pet Care Game interface
 * This class extends DrawingObject to create interactive, visually appealing buttons
 * with rounded corners, dynamic styling, and press effects.
 * @author Joanne Micaela Dizo (212126), Dianne Yumol (216474)
 * @date September 2025
 * https://docs.oracle.com/javase/tutorial/java/nutsandbolts/op2.html
 */
class UIButton extends DrawingObject {
    private double x, y;
    private int width, height;
    private Color bgColor;
    private String icon;
    private boolean pressed;
    private Color borderColor = Color.GRAY;
    private int cornerRadius = 12;

    public UIButton(double x, double y, int width, int height, Color bgColor, String icon) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
        this.bgColor = bgColor != null ? bgColor : Color.WHITE;
        this.icon = icon != null ? icon : "";
        this.pressed = false;
    }

    @Override
    public void draw(Graphics2D g2d) {
        // Antialiasing for smooth shapes & text
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        // Subtle drop shadow
        g2d.setColor(new Color(0, 0, 0, 30));
        g2d.fillRoundRect((int)x + 2, (int)y + 3, width, height, cornerRadius, cornerRadius);

        // Button background (darker when pressed)
        Color fill = pressed ? bgColor.darker() : bgColor;
        g2d.setColor(fill);
        g2d.fillRoundRect((int)x, (int)y, width, height, cornerRadius, cornerRadius);

        // Button border
        g2d.setColor(borderColor);
        g2d.setStroke(new BasicStroke(2));
        g2d.drawRoundRect((int)x, (int)y, width, height, cornerRadius, cornerRadius);

        // Icon/text
        int fontSize = Math.max(10, height / 3);
        Font font = new Font("Arial", Font.BOLD, fontSize);
        g2d.setFont(font);
        FontMetrics fm = g2d.getFontMetrics();

        // If pressed, offset the text slightly for visual pressed effect
        int textOffsetX = pressed ? 1 : 0;
        int textOffsetY = pressed ? 1 : 0;

        // Center text horizontally and vertically
        int textWidth = fm.stringWidth(icon);
        int textX = (int)(x + (width - textWidth) / 2) + textOffsetX;
        int textY = (int)(y + (height + fm.getAscent() - fm.getDescent()) / 2) + textOffsetY;

        // Choose foreground color to be readable on the background
        Color fg = getReadableTextColor(fill);
        g2d.setColor(fg);
        g2d.drawString(icon, textX, textY);
    }

    /**
     * Luminance-based readable foreground color chooser
     */
    private Color getReadableTextColor(Color bg) {
        double luminance = (0.299 * bg.getRed() + 0.587 * bg.getGreen() + 0.114 * bg.getBlue()) / 255;
        return luminance > 0.6 ? Color.BLACK : Color.WHITE;
    }

    /**
     * Check if a point is inside this button's bounds
     */
    public boolean contains(double px, double py) {
        return px >= x && px <= x + width && py >= y && py <= y + height;
    }

    /* Getters and setters*/
    @Override public void adjustX(double distance) { x += distance; }
    @Override public void adjustY(double distance) { y += distance; }
    @Override public double getX() { return x; }
    @Override public double getY() { return y; }

    public int getWidth() { return width; }
    public int getHeight() { return height; }
    public Color getBgColor() { return bgColor; }
    public String getIcon() { return icon; }
    public boolean isPressed() { return pressed; }

    public void setWidth(int width) { this.width = width; }
    public void setHeight(int height) { this.height = height; }
    public void setBgColor(Color bgColor) { this.bgColor = bgColor; }
    public void setIcon(String icon) { this.icon = icon; }
    public void setPressed(boolean pressed) { this.pressed = pressed; }
}
