// File: Star.java
import java.awt.*;
import java.awt.geom.AffineTransform;

/**
 * Star shape class that extends DrawingObject
 * Used Triangles (arms) and Circle (center)
 * @author Joanne Micaela Dizo (212126), Dianne Yumol (216474)
 * @date September 2025
 */
class Star extends DrawingObject {
    private double x, y;   // center
    private int size;      // radius
    private Color color;
    private boolean drawCenterCircle;

    private static final double INNER_RATIO = 0.38;      // arm base distance from center
    private static final double ARM_NARROW = 0.55;       // squash factor for slim arms
    private static final double CENTER_RATIO = 0.22;     // relative radius of center circle

    public Star(double x, double y, int size, Color color) {
        this(x, y, size, color, true);
    }

    public Star(double x, double y, int size, Color color, boolean drawCenterCircle) {
        this.x = x;
        this.y = y;
        this.size = size;
        this.color = color;
        this.drawCenterCircle = drawCenterCircle;
    }

    @Override
    public void draw(Graphics2D g2d) {
        double outer = size;
        double inner = size * INNER_RATIO;
        double armHeight = outer - inner;
        double armCenterY = -(outer + inner) / 2.0; 

        for (int i = 0; i < 5; i++) {
            double angle = Math.toRadians(-90 + i * 72);
            AffineTransform old = g2d.getTransform();
            g2d.translate(x, y);
            g2d.rotate(angle);
            g2d.scale(ARM_NARROW, 1.0);

            Triangle arm = new Triangle(0, armCenterY, (int)Math.round(armHeight), color);
            arm.draw(g2d);

            g2d.setTransform(old);
        }

        if (drawCenterCircle) {
            int d = (int)(size * 2 * CENTER_RATIO);
            Circle core = new Circle(x, y, d, color.brighter());
            core.draw(g2d);
        }
    }

    @Override public void adjustX(double d) { x += d; }
    @Override public void adjustY(double d) { y += d; }
    @Override public double getX() { return x; }
    @Override public double getY() { return y; }
}
