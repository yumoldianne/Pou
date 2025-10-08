// File: Flower.java
import java.awt.*;
import java.awt.geom.AffineTransform;
import java.util.ArrayList;
import java.util.List;

/**
 * Flower composite shape class extending DrawingObject
 * Visible object will be made of a pot (Trapezoid rotated 180), stem (Line),
 * flower center (Circle), and petals (Ovals).
 * Object initialization also supports a uniform scale factor to keep proportions.
 * @author Joanne Micaela Dizo (212126), Dianne Yumol (216474)
 * @date September 2025
 */
class Flower extends DrawingObject {
    private double x, y;      // base position
    private double scale;     // uniform scale

    // Base dimensions
    private static final int BASE_POT_WIDTH   = 40;
    private static final int BASE_POT_HEIGHT  = 30;
    private static final int BASE_STEM_HEIGHT = 80;
    private static final int BASE_PETAL_COUNT = 6;
    private static final int BASE_PETAL_LEN   = 25;
    private static final int BASE_PETAL_WID   = 12;
    private static final int BASE_CENTER_R    = 14;

    private int petalCount;
    private List<Color> petalColors;

    public Flower(double x, double y) {
        this(x, y, 0.7);
    }

    public Flower(double x, double y, double scale) {
        this.x = x;
        this.y = y;
        this.scale = Math.max(0.1, scale);
        this.petalCount = BASE_PETAL_COUNT;

        Color[] palette = {
            Color.YELLOW,
            Color.PINK,
            Color.ORANGE,
            Color.MAGENTA,
            Color.ORANGE,
            new Color(150, 80, 200) // purple
        };

        this.petalColors = new ArrayList<>();
        for (int i = 0; i < petalCount; i++) {
            petalColors.add(palette[i % palette.length]);
        }
    }

    @Override
    public void draw(Graphics2D g2d) {
        int potWidth   = (int)Math.round(BASE_POT_WIDTH   * scale);
        int potHeight  = (int)Math.round(BASE_POT_HEIGHT  * scale);
        int stemHeight = (int)Math.round(BASE_STEM_HEIGHT * scale);
        int petalLen   = (int)Math.round(BASE_PETAL_LEN   * scale);
        int petalWid   = (int)Math.round(BASE_PETAL_WID   * scale);
        int centerR    = (int)Math.round(BASE_CENTER_R    * scale);

        double potCX = x;
        double potCY = y - potHeight / 2.0;

        Trapezoid pot = new Trapezoid(
                potCX, potCY,
                potWidth / 2,   // top width
                potWidth,       // bottom width
                potHeight,
                new Color(180, 100, 50)
        );
        AffineTransform old = g2d.getTransform();
        g2d.rotate(Math.PI, potCX, potCY);
        pot.draw(g2d);
        g2d.setTransform(old);

        Line stem = new Line(
                (int)x, (int)(y - potHeight),
                (int)x, (int)(y - potHeight - stemHeight),
                Math.max(2, (int)Math.round(4 * scale)),
                new Color(0, 150, 0));
        stem.draw(g2d);

        double cx = x;
        double cy = y - potHeight - stemHeight;
        for (int i = 0; i < petalCount; i++) {
            double angle = 2 * Math.PI * i / petalCount;
            double ring = centerR + petalLen / 2.0;
            double px = cx + Math.cos(angle) * ring;
            double py = cy + Math.sin(angle) * ring;

            Color petalColor = petalColors.get(i);

            old = g2d.getTransform();
            g2d.translate(px, py);
            g2d.rotate(angle);

            Oval petal = new Oval(0, 0, petalLen, petalWid, petalColor);
            petal.draw(g2d);

            g2d.setTransform(old);
        }

        Circle center = new Circle(cx, cy, centerR * 2, Color.YELLOW);
        center.draw(g2d);
    }

    @Override public void adjustX(double d) { x += d; }
    @Override public void adjustY(double d) { y += d; }
    @Override public double getX() { return x; }
    @Override public double getY() { return y; }
}
