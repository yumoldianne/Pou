// File: Room.java
import java.awt.*;
import java.util.ArrayList;

/**
 * Room class representing different locations/backgrounds
 * Game will consist of 4 rooms but only 2 are visible at the start
 * Player needs to buy the other 2 rooms in the shop
 * Room designs make use of existing classes
 * @author Joanne Micaela Dizo (212126), Dianne Yumol (216474)
 * @date September 2025
 * https://docs.oracle.com/javase/tutorial/java/nutsandbolts/switch.html
 */
class Room extends DrawingObject {
    private double x, y;
    private String roomType;
    private Color backgroundColor;
    private Color floorColor;
    private ArrayList<DrawingObject> decorations;
    
    /**
     * Constructor for Room
     * @param roomType type of room (bathroom, bedroom, kitchen, etc.)
     */
    public Room(String roomType) {
        this.x = 0;
        this.y = 0;
        this.roomType = roomType;
        this.decorations = new ArrayList<>();
        setupRoom();
    }
    
    /**
     * Setup room based on type
     */
    private void setupRoom() {
        switch (roomType) {
            case "bathroom":
                backgroundColor = new Color(0, 200, 255); // Cyan like in image
                floorColor = new Color(0, 150, 200);
                setupBathroom();
                break;
            case "bedroom":
                backgroundColor = new Color(255, 200, 255); // Pink
                floorColor = new Color(200, 150, 200);
                setupBedroom();
                break;
            case "kitchen":
                backgroundColor = new Color(255, 255, 150); // Yellow
                floorColor = new Color(200, 200, 100);
                setupKitchen();
                break;
            case "garden":
                backgroundColor = new Color(150, 255, 150); // Green
                floorColor = new Color(100, 200, 100);
                setupGarden();
                break;
            default:
                backgroundColor = new Color(0, 200, 255);
                floorColor = new Color(0, 150, 200);
                break;
        }
    }
    
    /**
     * Setup bathroom decorations
     */
    private void setupBathroom() {
        decorations.add(new Circle(100, 350, 40, new Color(255, 255, 0))); // Shower head
        decorations.add(new Square(650, 335, 35, new Color(255, 100, 100))); // Shop/towel

        decorations.add(new Oval(400, 150, 600, 220, new Color(255, 255, 255, 35)));

        decorations.add(new Square(575, 120, 90, new Color(210, 230, 255)));
        decorations.add(new Square(580, 125, 80, new Color(240, 250, 255)));

        decorations.add(new Line(560, 210, 680, 210, 6, new Color(180, 180, 180)));
        decorations.add(new Square(620, 215, 40, new Color(255, 220, 220)));

        decorations.add(new Circle(170, 140, 18, new Color(255,255,255,180)));
        decorations.add(new Circle(185, 120, 12, new Color(255,255,255,160)));
        decorations.add(new Circle(200, 108, 8,  new Color(255,255,255,140)));
        decorations.add(new Circle(210, 96,  6,  new Color(255,255,255,120)));

        for (int tx = 60; tx <= 740; tx += 40) {
            decorations.add(new Line(tx, 380, tx, 460, 1, new Color(255,255,255,60)));
        }
        for (int ty = 380; ty <= 460; ty += 20) {
            decorations.add(new Line(60, ty, 740, ty, 1, new Color(255,255,255,60)));
        }

    }
    
    /**
     * Setup bedroom decorations
     */
    private void setupBedroom() {
        // Bed
        decorations.add(new Square(100, 320, 80, new Color(200, 150, 100)));
        // Pillow
        decorations.add(new Circle(125, 320, 30, Color.WHITE));
        decorations.add(new Circle(155, 320, 30, Color.WHITE));
        // Wardrobe
        decorations.add(new Square(650, 380, 90, new Color(139, 69, 19)));
        // Night sky window
        decorations.add(new Square(120, 130, 120, new Color(50, 60, 120)));
        decorations.add(new Square(125, 135, 110, new Color(30, 40, 90)));

        // Stars
        decorations.add(new Star(150, 170, 18, Color.YELLOW));
        decorations.add(new Star(190, 155, 15, Color.YELLOW));
        decorations.add(new Star(195, 185, 16, Color.YELLOW));
        decorations.add(new Star(160, 210, 14, Color.YELLOW));

        // Rug 
        decorations.add(new Oval(400, 420, 220, 70, new Color(255, 230, 240)));

        // Books on a shelf
        decorations.add(new Line(500, 194, 640, 194, 4, new Color(120, 90, 70)));
        decorations.add(new Square(520, 180, 14, new Color(220, 80, 80)));
        decorations.add(new Square(538, 178, 16, new Color(80, 140, 220)));
        decorations.add(new Square(558, 182, 12, new Color(80, 200, 160)));
    }
    
    /**
     * Setup kitchen decorations
     */
    private void setupKitchen() {
        // Stove
        decorations.add(new Square(100, 320, 60, new Color(200, 200, 200)));
        // Fridge
        decorations.add(new Square(650, 380, 90, Color.WHITE));
        // Upper cabinets
        decorations.add(new Square(220, 120, 70, new Color(230, 200, 160)));
        decorations.add(new Square(300, 120, 70, new Color(230, 200, 160)));
        decorations.add(new Square(380, 120, 70, new Color(230, 200, 160)));

        // Handles
        decorations.add(new Line(240, 145, 240, 160, 3, new Color(120, 90, 70)));
        decorations.add(new Line(320, 145, 320, 160, 3, new Color(120, 90, 70)));
        decorations.add(new Line(400, 145, 400, 160, 3, new Color(120, 90, 70)));

        // Hanging utensils
        decorations.add(new Line(460, 165, 620, 165, 4, new Color(120, 90, 70)));
        decorations.add(new Line(480, 165, 480, 188, 3, new Color(160,160,160)));
        decorations.add(new Square(478, 188, 6, new Color(160,160,160)));
        decorations.add(new Line(510, 165, 510, 195, 3, new Color(160,160,160)));
        decorations.add(new Square(508, 195, 6, new Color(160,160,160)));
        decorations.add(new Line(540, 165, 540, 188, 3, new Color(160,160,160)));
        decorations.add(new Square(538, 188, 6, new Color(160,160,160)));

        // Fruit bowl
        decorations.add(new Line(560, 330, 560, 365, 3, new Color(160,160,160)));
        decorations.add(new Oval(560, 330, 110, 30, new Color(200, 170, 120)));
        decorations.add(new Circle(540, 320, 12, new Color(220, 40, 40)));   // apple
        decorations.add(new Circle(556, 318, 10, new Color(240, 180, 60)));  // orange
        decorations.add(new Circle(570, 322, 11, new Color(60, 180, 70)));   // lime
    }
    
    /**
     * Setup garden decorations
     */
    private void setupGarden() {
        // Sun
        decorations.add(new Sun(90, 90, 20, 28, Color.YELLOW));

        // Clouds
        decorations.add(new Cloud(235, 100, 70, 40, new Color(255,255,255,220)));
        decorations.add(new Cloud(535, 115, 70, 40, new Color(255,255,255,220)));

        // Mountains (Triangles) behind trees
        decorations.add(new Triangle(160, 300, 120, new Color(100, 160, 110)));
        decorations.add(new Triangle(240, 305, 140, new Color(90, 150, 100)));
        
        // Trees
        decorations.add(new Triangle(140, 295, 60, new Color(0, 150, 0)));
        decorations.add(new Triangle(140, 325, 60, new Color(0, 150, 0)));
        decorations.add(new Square(130, 355, 20, new Color(139, 69, 19))); // Tree trunk

        // Flowers
        decorations.add(new Flower(600, 420, 0.5));
        decorations.add(new Flower(650, 420, 0.5));
        decorations.add(new Flower(700, 420, 0.5));

        // Path
        decorations.add(new Oval(420, 430, 260, 70, new Color(210, 190, 160)));
    }
    
    @Override
    public void draw(Graphics2D g2d) {
        g2d.setColor(backgroundColor);
        g2d.fillRect(0, 60, 800, 480);
        
        g2d.setColor(floorColor);
        g2d.fillRect(0, 480, 800, 40);
        
        for (DrawingObject decoration : decorations) {
            decoration.draw(g2d);
        }
        
        // Draw room name label
        //g2d.setColor(Color.BLACK);
        //g2d.setFont(new Font("Arial", Font.BOLD, 14));
        //String displayName = roomType.substring(0, 1).toUpperCase() + roomType.substring(1);
        //g2d.drawString(displayName, 350, 90);
    }
    
    @Override
    public void adjustX(double distance) { x += distance; }
    
    @Override
    public void adjustY(double distance) { y += distance; }
    
    @Override
    public double getX() { return x; }
    
    @Override
    public double getY() { return y; }
    
    /**
     * Get room type
     */
    public String getRoomType() {
        return roomType;
    }
}
