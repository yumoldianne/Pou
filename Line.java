// File: Line.java
import java.awt.*;

/**
 * Line shape class that extends DrawingObject
 * Represents a basic line that can be drawn between two points
 * @author Joanne Micaela Dizo (212126), Dianne Yumol (216474)
 * @date September 2025
 */
class Line extends DrawingObject {
    private double x1, y1, x2, y2;
    private int thickness;
    private Color color;
    
    /**
     * Constructor for Line
     * @param x1 starting X position
     * @param y1 starting Y position
     * @param x2 ending X position
     * @param y2 ending Y position
     * @param thickness thickness of the line
     * @param color color of the line
     */
    public Line(double x1, double y1, double x2, double y2, int thickness, Color color) {
        this.x1 = x1;
        this.y1 = y1;
        this.x2 = x2;
        this.y2 = y2;
        this.thickness = thickness;
        this.color = color;
    }
    
    @Override
    public void draw(Graphics2D g2d) {
        g2d.setColor(color);
        g2d.setStroke(new BasicStroke(thickness));
        g2d.drawLine((int)x1, (int)y1, (int)x2, (int)y2);
    }
    
    @Override
    public void adjustX(double distance) {
        x1 += distance;
        x2 += distance;
    }
    
    @Override
    public void adjustY(double distance) {
        y1 += distance;
        y2 += distance;
    }
    
    @Override
    public double getX() {
        return x1;
    }
    
    @Override
    public double getY() {
        return y1;
    }
}