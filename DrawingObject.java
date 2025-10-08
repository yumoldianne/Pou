// File: DrawingObject.java
import java.awt.Graphics2D;

/**
 * Abstract base class for all drawable objects in the scene
 * Provides common functionality for positioning and drawing
 * DrawingObject represents a piece of the program used in the game context.
 * @author Joanne Micaela Dizo (212126), Dianne Yumol (216474)
 * @date September 2025
 */

abstract class DrawingObject {
    /**
     * Abstract method to draw the object
     * @param g2d Graphics2D context for drawing
     */
    public abstract void draw(Graphics2D g2d);
    
    /**
     * Abstract method to adjust X position
     * @param distance amount to move in X direction
     */
    public abstract void adjustX(double distance);
    
    /**
     * Abstract method to get X position
     * @return current X position
     */
    public abstract double getX();
    
    /**
     * Abstract method to get Y position
     * @return current Y position
     */
    public abstract double getY();
    
    /**
     * Abstract method to adjust Y position
     * @param distance amount to move in Y direction
     */
    public abstract void adjustY(double distance);
}
