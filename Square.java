// File: Square.java (top-left compatible)
import java.awt.*;
import java.awt.geom.Rectangle2D;

/**
 * Square shape class that extends DrawingObject
 * Represents a basic square that can be drawn and positioned
 * Circle is drawn by using Rectangle2D
 * @author Joanne Micaela Dizo (212126), Dianne Yumol (216474)
 * @date September 2025
 */

class Square extends DrawingObject {
    private double x, y;   // TOP-LEFT corner (compat)
    private int size;
    private Color color;

    public Square(double x, double y, int size, Color color) {
        this.x = x;
        this.y = y;
        this.size = size;
        this.color = color;
    }

    @Override
    public void draw(Graphics2D g2d) {
        g2d.setColor(color);
        Rectangle2D r = new Rectangle2D.Double(x, y, size, size); // no centering
        g2d.fill(r);
    }

    @Override public void adjustX(double d) { x += d; }
    @Override public void adjustY(double d) { y += d; }
    @Override public double getX() { return x; }   // still top-left
    @Override public double getY() { return y; }
}
