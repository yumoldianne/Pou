// File: Triangle.java
import java.awt.*;
import java.awt.geom.Path2D;

/**
 * Triangle shape class that extends DrawingObject
 * Represents a basic triangle that can be drawn and positioned
 * @author Joanne Micaela Dizo (212126), Dianne Yumol (216474)
 * @date September 2025
 */
class Triangle extends DrawingObject {
    private double x, y;   // center
    private int size;      // base width and height
    private Color color;

    /**
     * Constructor for Triangle
     * @param x X position (center)
     * @param y Y position (center)
     * @param size size of the triangle
     * @param color color of the triangle
     */
    public Triangle(double x, double y, int size, Color color) {
        this.x = x;
        this.y = y;
        this.size = size;
        this.color = color;
    }

    @Override
    public void draw(Graphics2D g2d) {
        g2d.setColor(color);

        // Isosceles triangle
        double half = size / 2.0;
        double topX = x;
        double topY = y - half;
        double leftX = x - half;
        double leftY = y + half;
        double rightX = x + half;
        double rightY = y + half;

        Path2D triangle = new Path2D.Double();
        triangle.moveTo(topX, topY);
        triangle.lineTo(leftX, leftY);
        triangle.lineTo(rightX, rightY);
        triangle.closePath();

        g2d.fill(triangle);
    }

    @Override
    public void adjustX(double distance) { x += distance; }

    @Override
    public void adjustY(double distance) { y += distance; }

    @Override
    public double getX() { return x; }

    @Override
    public double getY() { return y; }
}
