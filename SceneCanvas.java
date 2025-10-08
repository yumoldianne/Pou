// File: SceneCanvas.java
import java.awt.*;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.util.ArrayList;
import javax.swing.*;

/**
 * Renders the game interface including top UI bar, bottom action buttons, and status HUD
 * Manages multiple rooms (bathroom, bedroom, kitchen, garden) that can be navigated
 * Handles mouse interactions for buttons and direct Pou interaction
 * Maintains game state including coins, room ownership, and visual effects
 * Provides a shop system where players can purchase new rooms and customize Pou
 * Implements a feeding system with multiple food types that affect Pou's stats
 * Displays real-time status bars for Hunger, Energy, Cleanliness, and Health
 * Animates visual effects like bubbles (cleaning), hearts (happiness), and particle effects
 * Updates Pou's position, stats, and appearance continuously via game loop
 * @author Joanne Micaela Dizo (212126), Dianne Yumol (216474)
 * @date September 2025
 * https://docs.oracle.com/javase/8/docs/api/javax/swing/JOptionPane.html
 * https://docs.oracle.com/javase/tutorial/java/nutsandbolts/switch.html
 */
class SceneCanvas extends JComponent implements MouseListener {
    private ArrayList<DrawingObject> gameObjects;
    private Pou pou;
    private Room currentRoom;
    private ArrayList<Room> rooms;
    private ArrayList<UIButton> topButtons;
    private ArrayList<UIButton> bottomButtons;
    private ArrayList<UIButton> navButtons;   
    private ArrayList<Circle> bubbles;
    private ArrayList<Circle> hearts;
    private int coins;
    private int currentRoomIndex;
    private long lastCoinTick = System.currentTimeMillis();
    private boolean ownsKitchen = false;
    private boolean ownsGarden = false;

    public SceneCanvas() {
        setPreferredSize(new Dimension(800, 600));

        gameObjects = new ArrayList<>();
        bubbles = new ArrayList<>();
        hearts = new ArrayList<>();
        rooms = new ArrayList<>();
        coins = 200;
        currentRoomIndex = 0;

        setupRooms();

        pou = new Pou(400, 350);

        setupUIButtons();

        addMouseListener(this);
    }


    private void setupRooms() {
        rooms.add(new Room("bathroom"));
        rooms.add(new Room("bedroom"));
        currentRoomIndex = 0;
        currentRoom = rooms.get(0);
    }

    /**
     * Setup UI buttons:
     * - topButtons: top bar
     * - navButtons: Prev/Next
     * - bottomButtons: actions (shower, soap, shop, eat, play, sleep)
     */
    private void setupUIButtons() {
        topButtons = new ArrayList<>();
        bottomButtons = new ArrayList<>();
        navButtons = new ArrayList<>();

        // Prev/Next nav buttons
        navButtons.add(new UIButton(60, 200, 80, 50, new Color(230, 230, 230), "PREV"));
        navButtons.add(new UIButton(620, 200, 80, 50, new Color(230, 230, 230), "NEXT"));

        // Bottom action buttons
        bottomButtons.add(new UIButton(40, 520, 90, 60, new Color(255, 255, 100), "SHOWER"));   // index 0
        bottomButtons.add(new UIButton(166, 520, 90, 60, new Color(150, 150, 255), "SOAP"));     // index 1
        bottomButtons.add(new UIButton(292, 520, 90, 60, new Color(255, 100, 100), "SHOP"));     // index 2
        bottomButtons.add(new UIButton(418, 520, 90, 60, new Color(100, 255, 100), "EAT"));     // index 3
        bottomButtons.add(new UIButton(544, 520, 90, 60, new Color(255, 200, 100), "PLAY"));     // index 4
        bottomButtons.add(new UIButton(660, 520, 90, 60, new Color(200, 150, 255), "SLEEP"));    // index 5
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        if (currentRoom != null) currentRoom.draw(g2d);

        for (Circle bubble : bubbles) bubble.draw(g2d);
        for (Circle heart : hearts) heart.draw(g2d);

        pou.draw(g2d);

        drawTopUI(g2d);

        drawStatusHUD(g2d);

        drawBottomUI(g2d);
    }

    private void drawTopUI(Graphics2D g2d) {
        g2d.setColor(new Color(100, 200, 255));
        g2d.fillRect(0, 0, 800, 60);

        g2d.setColor(new Color(255, 215, 0));
        g2d.fillOval(20, 15, 30, 30);
        g2d.setColor(Color.BLACK);
        g2d.setFont(new Font("Arial", Font.BOLD, 14));
        g2d.drawString("" + coins, 55, 35);

        g2d.setColor(Color.WHITE);
        g2d.fillOval(750, 15, 30, 30);
        g2d.setColor(Color.BLACK);
        g2d.drawOval(750, 15, 30, 30);
        g2d.drawString("0", 762, 35);

        for (UIButton b : topButtons) b.draw(g2d);

        for (UIButton b : navButtons) b.draw(g2d);

        g2d.setColor(Color.BLACK);
        g2d.setFont(new Font("Arial", Font.BOLD, 20));
        String roomName = currentRoom != null ? currentRoom.getRoomType().toUpperCase() : "";
        FontMetrics fm = g2d.getFontMetrics();
        int tx = (800 - fm.stringWidth(roomName)) / 2;
        g2d.drawString(roomName, tx, 235);
    }

    private void drawBottomUI(Graphics2D g2d) {
        g2d.setColor(new Color(0, 150, 200));
        g2d.fillRect(0, 500, 800, 100);

        for (UIButton b : bottomButtons) b.draw(g2d);
    }

    private void drawStatusHUD(Graphics2D g2d) {
        int hudW = 220;
        int hudH = 110;
        int hudX = 800 - hudW - 12;
        int hudY = 8;

        g2d.setColor(new Color(0, 0, 0, 100));
        g2d.fillRoundRect(hudX, hudY, hudW, hudH, 14, 14);

        g2d.setColor(new Color(255, 255, 255, 240));
        g2d.fillRoundRect(hudX + 4, hudY + 4, hudW - 8, hudH - 8, 10, 10);

        g2d.setColor(Color.DARK_GRAY);
        g2d.setFont(new Font("Arial", Font.BOLD, 12));
        g2d.drawString("POU STATUS", hudX + 12, hudY + 20);

        int barX = hudX + 12;
        int barY = hudY + 32;
        int barW = hudW - 36;
        int barH = 12;
        int gap = 6;

        drawLabeledBar(g2d, "Hunger", pou.getHunger(), barX, barY, barW, barH);
        drawLabeledBar(g2d, "Energy", pou.getEnergy(), barX, barY + (barH + gap) * 1, barW, barH);
        drawLabeledBar(g2d, "Clean", pou.getCleanliness(), barX, barY + (barH + gap) * 2, barW, barH);
        drawLabeledBar(g2d, "Health", pou.getHealth(), barX, barY + (barH + gap) * 3, barW, barH);
    }

    private void drawLabeledBar(Graphics2D g2d, String label, int value, int x, int y, int w, int h) {
        g2d.setColor(Color.DARK_GRAY);
        g2d.setFont(new Font("Arial", Font.PLAIN, 11));
        g2d.drawString(label, x, y - 2);

        g2d.setColor(new Color(220, 220, 220));
        g2d.fillRoundRect(x, y, w, h, h, h);

        double pct = Math.max(0, Math.min(100, value)) / 100.0;
        int fillW;
        Color fillColor;
        if (label.equals("Hunger")) {
            fillW = (int)(w * (1 - pct));
            // fillW = (int)(w * - pct);
            fillColor = new Color(220, 60, 60);
        } else if (label.equals("Energy")) {
            fillW = (int)(w * pct);
            fillColor = new Color(120, 200, 255);
        } else if (label.equals("Clean")) {
            fillW = (int)(w * pct);
            fillColor = new Color(180, 255, 180);
        } else { // Health
            fillW = (int)(w * pct);
            fillColor = new Color(255, 200, 0);
        }

        g2d.setColor(fillColor);
        g2d.fillRoundRect(x, y, Math.max(2, fillW), h, h, h);

        String pctText = value + "%";
        g2d.setColor(Color.DARK_GRAY);
        g2d.setFont(new Font("Arial", Font.BOLD, 11));
        int tw = g2d.getFontMetrics().stringWidth(pctText);
        g2d.drawString(pctText, x + w - tw, y + h - 2);
    }

    @Override
    public void mouseClicked(MouseEvent e) {
        int mouseX = e.getX();
        int mouseY = e.getY();

        if (navButtons.get(0).contains(mouseX, mouseY)) {
            currentRoomIndex = (currentRoomIndex - 1 + rooms.size()) % rooms.size();
            currentRoom = rooms.get(currentRoomIndex);
            return;
        }

        if (navButtons.get(1).contains(mouseX, mouseY)) {
            currentRoomIndex = (currentRoomIndex + 1) % rooms.size();
            currentRoom = rooms.get(currentRoomIndex);
            return;
        }

        for (int i = 0; i < bottomButtons.size(); i++) {
            if (bottomButtons.get(i).contains(mouseX, mouseY)) {
                handleBottomButtonClick(i);
                return;
            }
        }

       
        double distance = Math.sqrt(Math.pow(mouseX - pou.getX(), 2) + Math.pow(mouseY - pou.getY(), 2));
        if (distance < 60) {
            pou.startJump();
            hearts.add(new Circle(mouseX, mouseY, 15, new Color(255, 150, 200, 200)));
        }
    }

    private void handleBottomButtonClick(int buttonIndex) {
        switch (buttonIndex) {
            case 0:
                pou.addClean(10);
                coins += 10;
                for (int i = 0; i < 6; i++) {
                    bubbles.add(new Circle(
                        pou.getX() + (Math.random() - 0.5) * 60,
                        pou.getY() + (Math.random() - 0.5) * 30,
                        (int)(Math.random() * 10 + 6),
                        new Color(255,255,255,180)
                    ));
                }
                break;
            case 1:
                pou.addClean(10);
                pou.addHealth(5);
                coins += 5;
                for (int i = 0; i < 4; i++) {
                    hearts.add(new Circle(
                        pou.getX() + (Math.random() - 0.5) * 40,
                        pou.getY() - 30 + (Math.random() - 0.5) * 20,
                        10, new Color(200, 230, 255, 200)
                    ));
                }
                break;
            case 2: 
                openShop(); 
                break;
            case 3: 
                showFoodSelectorAndFeed();
                break;
            case 4: 
                pou.addEnergy(-5);
                coins += 10;
                pou.startJump();
                for (int i = 0; i < 5; i++) {
                    bubbles.add(new Circle(
                        pou.getX() + (Math.random() - 0.5) * 100,
                        pou.getY() + (Math.random() - 0.5) * 100,
                        15, new Color(255, 255, 100, 150)
                    ));
                }
                break;
            case 5:
                pou.sleep();
                break;
        }
    }

    private void openShop() {
        ArrayList<String> options = new ArrayList<>();
        if (!ownsKitchen) options.add("Buy Kitchen (100 coins)");
        if (!ownsGarden)  options.add("Buy Garden (100 coins)");
        options.add("Change Pou's Color (50 coins)");
        options.add("Close");

        String[] opts = options.toArray(new String[0]);
        int choice = JOptionPane.showOptionDialog(this,
                "Welcome to the Shop!",
                "Shop",
                JOptionPane.DEFAULT_OPTION,
                JOptionPane.PLAIN_MESSAGE,
                null, opts, opts[0]);

        if (choice < 0 || choice >= opts.length - 1) return;

        String selection = opts[choice];

        if (selection.contains("Kitchen") && !ownsKitchen) {
            if (coins >= 100) {
                coins -= 100;
                ownsKitchen = true;
                rooms.add(new Room("kitchen"));
                JOptionPane.showMessageDialog(this, "Kitchen unlocked!");
            } else {
                JOptionPane.showMessageDialog(this, "Not enough coins.");
            }
        } 
        else if (selection.contains("Garden") && !ownsGarden) {
            if (coins >= 100) {
                coins -= 100;
                ownsGarden = true;
                rooms.add(new Room("garden"));
                JOptionPane.showMessageDialog(this, "Garden unlocked!");
            } else {
                JOptionPane.showMessageDialog(this, "Not enough coins.");
            }
        } 
        else if (selection.contains("Color")) {
            if (coins >= 50) {
                coins -= 50;
                pou.changeColor();
                SwingUtilities.invokeLater(this::repaint); 
                JOptionPane.showMessageDialog(this, "Pou’s color has changed!");
            } else {
                JOptionPane.showMessageDialog(this, "Not enough coins to change color.");
            }
        }
    }

    private void showFoodSelectorAndFeed() {
        String[] options = {
            "Apple (10 coins)",
            "Pizza (20 coins)",
            "Cake (15 coins)",
            "Candy (8 coins)",
            "Broccoli (5 coins)",
            "Cancel"
        };

        int choice = JOptionPane.showOptionDialog(this,
                "Choose a food to feed Pou:",
                "Feed Pou",
                JOptionPane.DEFAULT_OPTION,
                JOptionPane.PLAIN_MESSAGE,
                null,
                options,
                options[0]);

        if (choice < 0 || choice >= options.length - 1) return;

        FoodType selectedFood;
        int cost;
        switch (choice) {
            case 0: selectedFood = FoodType.APPLE; cost = 10; break;
            case 1: selectedFood = FoodType.PIZZA; cost = 20; break;
            case 2: selectedFood = FoodType.CAKE;  cost = 15; break;
            case 3: selectedFood = FoodType.CANDY; cost = 8;  break;
            case 4: selectedFood = FoodType.BROCCOLI; cost = 5; break;
            default: return;
        }

        if (coins < cost) {
            JOptionPane.showMessageDialog(this, "Not enough coins to buy that food.");
            return;
        }

        coins -= cost;
        pou.feed(selectedFood);

        Color foodColor = Color.RED;
        int size = 12;
        switch (selectedFood) {
            case APPLE: foodColor = Color.RED; size = 12; break;
            case PIZZA: foodColor = new Color(255, 180, 80); size = 14; break;
            case CAKE:  foodColor = new Color(255, 150, 200); size = 14; break;
            case CANDY: foodColor = new Color(200, 100, 255); size = 10; break;
            case BROCCOLI: foodColor = new Color(80, 200, 80); size = 12; break;
        }

        bubbles.add(new Circle(pou.getX() + (Math.random() - 0.5) * 20,
                               pou.getY() - 40 + (Math.random() - 0.5) * 10,
                               size, new Color(foodColor.getRed(), foodColor.getGreen(), foodColor.getBlue(), 220)));

        for (int i = 0; i < 3; i++) {
            hearts.add(new Circle(pou.getX() + (Math.random() - 0.5) * 60,
                                 pou.getY() - 30 + (Math.random() - 0.5) * 30,
                                 12, new Color(255, 100, 150, 200)));
        }
    }

    public void playWithPou() {
        pou.play();
        pou.startJump();
        coins -= 5;
        for (int i = 0; i < 5; i++) {
            bubbles.add(new Circle(pou.getX() + (Math.random() - 0.5) * 100,
                                  pou.getY() + (Math.random() - 0.5) * 100,
                                  15, new Color(255, 255, 100, 150)));
        }
    }

    public void cleanPou() {
        pou.clean();
        coins -= 8;
        for (int i = 0; i < 8; i++) {
            bubbles.add(new Circle(pou.getX() + (Math.random() - 0.5) * 80,
                                  pou.getY() + (Math.random() - 0.5) * 80,
                                  (int)(Math.random() * 12 + 6),
                                  new Color(255, 255, 255, 180)));
        }
    }

    public void updateGame() {
        pou.updateJump();
        pou.updateStats();

        for (Circle bubble : bubbles) {
            bubble.adjustY(-2);
            bubble.adjustX(Math.sin(System.currentTimeMillis() * 0.01) * 0.5);
        }
        for (Circle heart : hearts) {
            heart.adjustY(-1.5);
        }
        bubbles.removeIf(bubble -> bubble.getY() < 0);
        hearts.removeIf(heart -> heart.getY() < 0);

        long now = System.currentTimeMillis();
        long elapsed = now - lastCoinTick;
        if (elapsed >= 1000) {
            int seconds = (int)(elapsed / 1000);
            coins += seconds * 1;
            lastCoinTick += seconds * 1000L;
        }
    }

    @Override
    public void mousePressed(MouseEvent e) {
        int mx = e.getX(), my = e.getY();
        boolean found = false;

        for (UIButton b : topButtons) {
            if (!found && b.contains(mx, my)) { b.setPressed(true); found = true; }
            else b.setPressed(false);
        }
        for (UIButton b : navButtons) {
            if (!found && b.contains(mx, my)) { b.setPressed(true); found = true; }
            else b.setPressed(false);
        }
        for (UIButton b : bottomButtons) {
            if (!found && b.contains(mx, my)) { b.setPressed(true); found = true; }
            else b.setPressed(false);
        }
        repaint();
    }

    @Override
    public void mouseReleased(MouseEvent e) {
        for (UIButton b : topButtons) b.setPressed(false);
        for (UIButton b : navButtons) b.setPressed(false);
        for (UIButton b : bottomButtons) b.setPressed(false);
        repaint();
    }

    @Override public void mouseEntered(MouseEvent e) {}
    @Override public void mouseExited(MouseEvent e) {}
}
