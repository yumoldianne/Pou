// File: Oval.java
import java.awt.*;
import java.awt.geom.Ellipse2D;

/**
 * Oval shape class that extends DrawingObject
 * Represents an oval that can be drawn and positioned relative to its center
 * Uses Ellipse2D for construction 
 * @author Joanne Micaela Dizo (212126), Dianne Yumol (216474)
 * @date September 2025
 */
class Oval extends DrawingObject {
    private double x, y;        // center
    private int width, height;  // full dimensions
    private Color color;
    
    /**
     * Constructor for Oval
     * @param x X position (center)
     * @param y Y position (center)
     * @param width width of the oval
     * @param height height of the oval
     * @param color color of the oval
     */
    public Oval(double x, double y, int width, int height, Color color) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
        this.color = color;
    }
    
    @Override
    public void draw(Graphics2D g2d) {
        g2d.setColor(color);
        Ellipse2D oval = new Ellipse2D.Double(
            x - width / 2.0,
            y - height / 2.0,
            width,
            height
        );
        g2d.fill(oval);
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
}
