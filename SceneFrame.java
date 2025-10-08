// File: SceneFrame.java
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;

/**
 * Main class for the Pou Pet Care Game
 * This class contains the main method to start the animated scene game
 * @author Joanne Micaela Dizo (212126), Dianne Yumol (216474)
 * @date September 2025
 */
class SceneFrame extends JFrame {
    private SceneCanvas canvas;
    private Timer gameTimer;
    
    /**
     * Constructor for SceneFrame
     */
    public SceneFrame() {
        canvas = new SceneCanvas();
        setupEventHandlers();
    }
    
    /**
     * Set up event handlers
     */
    private void setupEventHandlers() {
        // Game timer for continuous animation
        gameTimer = new Timer(50, new GameUpdateListener());
        gameTimer.start();
    }
    
    /**
     * Set up the GUI
     */
    public void setUpGUI() {
        setTitle("Project 1 - Dizo - Yumol - Pou");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
        
        add(canvas);
        
        pack();
        setLocationRelativeTo(null);
        setVisible(true);
    }
    
    /**
     * Inner class for game update timer listener
     */
    private class GameUpdateListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            canvas.updateGame();
            canvas.repaint();
        }
    }
}