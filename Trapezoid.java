// File: Trapezoid.java
import java.awt.*;

/**
 * Trapezoid shape class that extends DrawingObject
 * Used Square and two Triangles on the sides
 * @author Joanne Micaela Dizo (212126), Dianne Yumol (216474)
 * @date September 2025
 */
class Trapezoid extends DrawingObject {
    private double x, y;   // center position
    private int topWidth, bottomWidth, height;
    private Color color;

    public Trapezoid(double x, double y, int topWidth, int bottomWidth, int height, Color color) {
        this.x = x;
        this.y = y;
        this.topWidth = topWidth;
        this.bottomWidth = bottomWidth;
        this.height = height;
        this.color = color;
    }

    @Override
    public void draw(Graphics2D g2d) {
        // Compute offsets
        int midWidth = topWidth;
        int dx = (bottomWidth - topWidth) / 2;

        // Middle rectangle body (using Square/Rectangle2D-like)
        g2d.setColor(color);
        g2d.fillRect((int)(x - midWidth/2), (int)(y - height/2), midWidth, height);

        // Left triangle (slanted side)
        int[] xLeft = {
            (int)(x - midWidth/2), 
            (int)(x - midWidth/2 - dx), 
            (int)(x - midWidth/2)
        };
        int[] yLeft = {
            (int)(y - height/2), 
            (int)(y + height/2), 
            (int)(y + height/2)
        };
        g2d.fillPolygon(xLeft, yLeft, 3);

        // Right triangle (slanted side)
        int[] xRight = {
            (int)(x + midWidth/2), 
            (int)(x + midWidth/2 + dx), 
            (int)(x + midWidth/2)
        };
        int[] yRight = {
            (int)(y - height/2), 
            (int)(y + height/2), 
            (int)(y + height/2)
        };
        g2d.fillPolygon(xRight, yRight, 3);
    }

    @Override public void adjustX(double d) { x += d; }
    @Override public void adjustY(double d) { y += d; }
    @Override public double getX() { return x; }
    @Override public double getY() { return y; }
}
