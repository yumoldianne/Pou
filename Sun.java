// File: Sun.java
import java.awt.*;

/**
 * Sun composite shape class extending DrawingObject
 * Used Circle (center) and multiple Line rays
 * @author Joanne Micaela Dizo (212126), Dianne Yumol (216474)
 * @date September 2025
 */
class Sun extends DrawingObject {
    private double x, y;   // center of the sun
    private int radius;    // radius of the sun's center circle
    private int rayLength; // length of rays
    private Color color;

    public Sun(double x, double y, int radius, int rayLength, Color color) {
        this.x = x;
        this.y = y;
        this.radius = radius;
        this.rayLength = rayLength;
        this.color = color;
    }

    @Override
    public void draw(Graphics2D g2d) {
        for (int angle = 0; angle < 360; angle += 30) {
            double rad = Math.toRadians(angle);
            double x1 = x + Math.cos(rad) * radius;
            double y1 = y + Math.sin(rad) * radius;
            double x2 = x + Math.cos(rad) * (radius + rayLength);
            double y2 = y + Math.sin(rad) * (radius + rayLength);

            Line ray = new Line((int)x1, (int)y1, (int)x2, (int)y2, 3, new Color(255, 220, 80));
            ray.draw(g2d);
        }

        Circle core = new Circle(x, y, radius * 2, color);
        core.draw(g2d);
    }

    @Override public void adjustX(double d) { x += d; }
    @Override public void adjustY(double d) { y += d; }
    @Override public double getX() { return x; }
    @Override public double getY() { return y; }
}
