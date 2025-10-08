// File: Circle.java
import java.awt.*;
import java.awt.geom.Ellipse2D;

/**
 * Circle shape class that extends DrawingObject
 * Represents a basic circle that can be drawn and positioned
 * Circle is drawn by using Ellipse2D and setting the w and h parameters equal
 * @author Joanne Micaela Dizo (212126), Dianne Yumol (216474)
 * @date September 2025
 */
class Circle extends DrawingObject {
    private double x, y;    // center
    private int size;       // diameter
    private Color color;
    
    /**
     * Constructor for Circle
     * @param x X position (center)
     * @param y Y position (center)
     * @param size diameter of the circle
     * @param color color of the circle
     */
    public Circle(double x, double y, int size, Color color) {
        this.x = x;
        this.y = y;
        this.size = size;
        this.color = color;
    }
    
    @Override
    public void draw(Graphics2D g2d) {
        g2d.setColor(color);
        Ellipse2D circle = new Ellipse2D.Double(
            x - size / 2.0,
            y - size / 2.0,
            size,
            size
        );
        g2d.fill(circle);
    }
    
    @Override
    public void adjustX(double distance) {
        x += distance;
    }
    
    @Override
    public void adjustY(double distance) {
        y += distance;
    }
    
    @Override
    public double getX() {
        return x;
    }
    
    @Override
    public double getY() {
        return y;
    }
    
    /**
     * Set the color of the circle
     * @param color new color
     */
    public void setColor(Color color) {
        this.color = color;
    }
}
