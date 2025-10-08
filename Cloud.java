// File: Cloud.java
import java.awt.*;
import java.util.ArrayList;

/**
 * Cloud composite shape class extending DrawingObject
 * Made from multiple Circles and Ovals
 * @author Joanne Micaela Dizo (212126), Dianne Yumol (216474)
 * @date September 2025
 */
class Cloud extends DrawingObject {
    private double x, y;   // center position of the cloud
    private int width, height; // overall bounding box
    private Color color;
    private ArrayList<DrawingObject> parts; // holds the circles/ovals making up the cloud

    public Cloud(double x, double y, int width, int height, Color color) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
        this.color = color;
        this.parts = new ArrayList<>();
        setupCloud();
    }

    /** Setup circles and ovals for cloud */
    private void setupCloud() {
        int baseY = (int) y;
        int baseX = (int) x;

        // Center big oval
        parts.add(new Oval(baseX, baseY, width, height, color));

        // Smaller circles on top
        parts.add(new Circle(baseX - width/4, baseY - height/4, width/3, color));
        parts.add(new Circle(baseX, baseY - height/3, width/3, color));
        parts.add(new Circle(baseX + width/4, baseY - height/4, width/3, color));

        // Extra side fluff
        parts.add(new Circle(baseX - width/3, baseY, width/4, color));
        parts.add(new Circle(baseX + width/3, baseY, width/4, color));
    }

    @Override
    public void draw(Graphics2D g2d) {
        for (DrawingObject p : parts) {
            p.draw(g2d);
        }
    }

    @Override public void adjustX(double d) { x += d; }
    @Override public void adjustY(double d) { y += d; }
    @Override public double getX() { return x; }
    @Override public double getY() { return y; }
}
