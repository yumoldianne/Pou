// File: Pou.java
import java.awt.*;
import java.awt.geom.Path2D;

/**
 * Pou composite shape class representing the main character
 * Methods defined at the bottom also describes what can happen to Pou
 * These include visual changes in Pou and status updates
 * @author Joanne Micaela Dizo (212126), Dianne Yumol (216474)
 * @date September 2025
 * https://docs.oracle.com/javase/8/docs/api/java/awt/geom/QuadCurve2D.html
 * https://docs.oracle.com/javase/tutorial/java/nutsandbolts/switch.html
 * https://docs.oracle.com/javaee/7/tutorial/cdi-basic010.htm
 */
class Pou extends DrawingObject {
    private double x, y;
    private int happiness;
    private int hunger;
    private int cleanliness;
    private int energy;
    private int health;              
    private boolean isJumping;
    private double jumpOffset;
    private boolean isDirty;
    private boolean isSleeping;
    private long lastBlink;
    private boolean eyesClosed;
    private int colorScheme;
    private boolean isEatingAnim = false;
    private long eatAnimStartMs = 0;
    private static final int EAT_ANIM_MS = 1200;
    private long lastStatUpdateMillis;
    private long lastSleepTickMillis;
    private boolean penalizedLowEnergy = false;
    private boolean penalizedHighHunger = false;
    private boolean penalizedLowClean = false;


    public Pou(double x, double y) {
        this.x = x;
        this.y = y;
        this.happiness = 75;
        this.hunger = 25;
        this.cleanliness = 80;
        this.energy = 90;
        this.health = 100;
        this.isJumping = false;
        this.jumpOffset = 0;
        this.isDirty = false;
        this.isSleeping = false;
        this.lastBlink = System.currentTimeMillis();
        this.eyesClosed = false;
        this.colorScheme = 0;

        this.lastStatUpdateMillis = System.currentTimeMillis();
        this.lastSleepTickMillis = System.currentTimeMillis();

    }

    @Override
    public void draw(Graphics2D g2d) {
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        double currentY = y + jumpOffset;

        g2d.setColor(new Color(0, 0, 0, 20));
        g2d.fillOval((int)(x - 40), (int)(y + 50), 80, 20);

        Color bodyColor = getPouBodyColor();

        drawAuthenticPouBody(g2d, bodyColor, currentY);

        drawPouFace(g2d, currentY);

        if (isDirty) {
            drawDirtSpots(g2d, currentY);
        }

        if (isSleeping) {
            drawSleepEffects(g2d, currentY);
        }
    }

    private void drawAuthenticPouBody(Graphics2D g2d, Color bodyColor, double currentY) {
        Shape pou = createPouBodyPath(x, currentY, 160, 150); 
        g2d.setColor(bodyColor);
        g2d.fill(pou);

        g2d.setColor(bodyColor.darker());
        g2d.setStroke(new BasicStroke(3f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
        g2d.draw(pou);

        g2d.setColor(new Color(230, 200, 160, 90));
        g2d.fillOval((int)(x - 150 * 0.18), (int)(currentY + 170 * 0.05),
                    (int)(150 * 0.36),     (int)(170 * 0.18));
    }

    private Shape createPouBodyPath(double cx, double cy, double w, double h) {
        java.awt.geom.Path2D.Double body = new java.awt.geom.Path2D.Double();
        body.moveTo(-95, 70);                                   
        body.curveTo(-45, 102, 45, 102, 95, 70);                
        body.curveTo(125, 45, 115, -10, 75, -75);               
        body.curveTo(50, -110, 25, -125, 0, -125);              
        body.curveTo(-25, -125, -50, -110, -75, -75);          
        body.curveTo(-115, -10, -125, 45, -95, 70);             
        body.closePath();

        double sx = w / 200.0, sy = h / 190.0;
        java.awt.geom.AffineTransform at = new java.awt.geom.AffineTransform();
        at.translate(cx, cy);
        at.scale(sx, sy);
        return at.createTransformedShape(body);
    }

    private void drawPouFace(Graphics2D g2d, double currentY) {
        double bw = 150, bh = 170; 

        double eyeW = bw * 0.18, eyeH = eyeW * 0.90;
        double eyeY = currentY - bh * 0.28;
        double centerGap = Math.max(bw * 0.15, eyeW * 1.05);
        double leftCx  = x - centerGap / 2.0;
        double rightCx = x + centerGap / 2.0;

        g2d.setColor(Color.WHITE);
        g2d.fillOval((int)(leftCx  - eyeW / 2), (int)eyeY, (int)eyeW, (int)eyeH);
        g2d.fillOval((int)(rightCx - eyeW / 2), (int)eyeY, (int)eyeW, (int)eyeH);

        g2d.setColor(Color.BLACK);
        g2d.setStroke(new BasicStroke(3f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
        g2d.drawOval((int)(leftCx  - eyeW / 2), (int)eyeY, (int)eyeW, (int)eyeH);
        g2d.drawOval((int)(rightCx - eyeW / 2), (int)eyeY, (int)eyeW, (int)eyeH);

        if (!eyesClosed && !isSleeping) {
            double pr = eyeW * 0.26;
            double pY = eyeY + eyeH * 0.30 - pr / 2.0;
            double lpX = leftCx  - pr / 2.0 + eyeW * 0.10;
            double rpX = rightCx - pr / 2.0 + eyeW * 0.10;

            g2d.setColor(Color.BLACK);
            g2d.fillOval((int)lpX, (int)pY, (int)pr, (int)pr);
            g2d.fillOval((int)rpX, (int)pY, (int)pr, (int)pr);

            g2d.setColor(Color.WHITE);
            g2d.fillOval((int)(lpX + pr * 0.35), (int)(pY + pr * 0.10), (int)(pr * 0.25), (int)(pr * 0.25));
            g2d.fillOval((int)(rpX + pr * 0.35), (int)(pY + pr * 0.10), (int)(pr * 0.25), (int)(pr * 0.25));
        } else {
            g2d.setStroke(new BasicStroke(3f));
            g2d.draw(new java.awt.geom.QuadCurve2D.Double(
                    leftCx - eyeW * 0.45,  eyeY + eyeH * 0.55,
                    leftCx,                 eyeY + eyeH * 0.70,
                    leftCx + eyeW * 0.45,  eyeY + eyeH * 0.55));
            g2d.draw(new java.awt.geom.QuadCurve2D.Double(
                    rightCx - eyeW * 0.45, eyeY + eyeH * 0.55,
                    rightCx,                eyeY + eyeH * 0.70,
                    rightCx + eyeW * 0.45, eyeY + eyeH * 0.55));
        }

        g2d.setStroke(new BasicStroke(3f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));

        int mouthYBase = (int)(currentY - bh * 0.08);
        int mouthW = (int)(bw * 0.24);

        if (isEatingAnim) {
            long elapsed = System.currentTimeMillis() - eatAnimStartMs;
            double t = Math.min(1.0, elapsed / (double)EAT_ANIM_MS);
            double chew = 0.5 * (1.0 - Math.cos(t * Math.PI * 2.0)); // 0..1..0..1
            int mouthH = (int)(4 + chew * (bh * 0.08));
            int mouthX = (int)(x - mouthW / 2.0);

            g2d.setColor(Color.BLACK);
            g2d.fillOval(mouthX, mouthYBase, mouthW, mouthH);

            if (mouthH >= bh * 0.06) {
                g2d.setColor(new Color(255, 150, 150));
                int tongueW = (int)(mouthW * 0.6);
                int tongueH = (int)(mouthH * 0.45);
                g2d.fillOval((int)(x - tongueW / 2.0), mouthYBase + mouthH - tongueH, tongueW, tongueH);
            }
            return;
        }

        if (energy > 90) {
            double mouthWidth = bw * 0.32;
            double mouthHeight = bh * 0.12;
            double topY = currentY - bh * 0.10;
            double leftX = x - mouthWidth / 2.0;
            double rightX = x + mouthWidth / 2.0;
            double bottomY = topY + mouthHeight;

            Path2D.Double mouth = new Path2D.Double();
            mouth.moveTo(leftX, topY);                  
            mouth.lineTo(rightX, topY);                  
            mouth.quadTo(x, bottomY + bh * 0.03, leftX, topY);
            mouth.closePath();

            g2d.setColor(Color.BLACK);
            g2d.fill(mouth);

            g2d.setStroke(new BasicStroke(3f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
            g2d.setColor(new Color(40, 20, 20));
            g2d.draw(mouth);

            int tongueW = (int)(mouthWidth * 0.45);
            int tongueH = (int)(mouthHeight * 0.55);
            int tongueX = (int)(x - tongueW / 2.0);
            int tongueY = (int)(topY + mouthHeight - tongueH * 1.45);

            g2d.setColor(new Color(255, 150, 150));
            g2d.fillOval(tongueX, tongueY, tongueW, tongueH);

            return;
        }

        if (energy >= 50) {
            g2d.setColor(new Color(120, 40, 40));
            g2d.draw(new java.awt.geom.QuadCurve2D.Double(
                    x - bw * 0.10, currentY - bh * 0.08,
                    x,              currentY - bh * 0.04,
                    x + bw * 0.10, currentY - bh * 0.08
            ));
            return;
        }

        if (energy >= 30) {
            g2d.setColor(new Color(60, 30, 30));
            g2d.drawLine((int)(x - mouthW / 2.0), mouthYBase,
                        (int)(x + mouthW / 2.0), mouthYBase);
            return;
        }

        g2d.setColor(new Color(100, 50, 50));
        int fW = (int)(bw * 0.26), fH = (int)(bh * 0.10);
        int fX = (int)(x - fW / 2.0);
        int fY = (int)(currentY - bh * 0.05);
        g2d.drawArc(fX, fY, fW, fH, 20, 140);
    }

    public void addClean(int delta) {
        cleanliness = clamp(cleanliness + delta, 0, 100);
    }
    public void addHealth(int delta) {
        health = clamp(health + delta, 0, 100);
    }
    public void addEnergy(int delta) {
        energy = clamp(energy + delta, 0, 100);
    }
    private int clamp(int v, int lo, int hi) { return Math.max(lo, Math.min(hi, v)); }


    private Color getPouBodyColor() {
        Color baseColor;
        switch (colorScheme) {
            case 1: baseColor = new Color(150, 180, 255); break; // Blue
            case 2: baseColor = new Color(255, 180, 200); break; // Pink
            case 3: baseColor = new Color(180, 255, 150); break; // Green
            case 4: baseColor = new Color(255, 220, 120); break; // Yellow
            case 5: baseColor = new Color(200, 160, 255); break; // Purple
            default: baseColor = new Color(200, 150, 100); break; // Brown
        }
        if (happiness < 30) return baseColor.darker().darker();
        if (happiness > 90) return baseColor.brighter();
        return baseColor;
    }

    private void drawDirtSpots(Graphics2D g2d, double currentY) {
        g2d.setColor(new Color(101, 67, 33, 150));
        g2d.fillOval((int)(x - 25), (int)(currentY - 5), 6, 6);
        g2d.fillOval((int)(x + 20), (int)(currentY + 10), 5, 5);
        g2d.fillOval((int)(x - 10), (int)(currentY + 25), 7, 5);
    }

    private void drawSleepEffects(Graphics2D g2d, double currentY) {
        g2d.setColor(new Color(100, 100, 200, 200));
        g2d.setFont(new Font("Arial", Font.BOLD, 20));
        g2d.drawString("Z", (int)(x + 50), (int)(currentY - 50));
        g2d.setFont(new Font("Arial", Font.BOLD, 15));
        g2d.drawString("z", (int)(x + 60), (int)(currentY - 70));
        g2d.setFont(new Font("Arial", Font.BOLD, 12));
        g2d.drawString("z", (int)(x + 65), (int)(currentY - 85));
    }

    @Override
    public void adjustX(double distance) { x += distance; }
    @Override
    public void adjustY(double distance) { y += distance; }
    @Override
    public double getX() { return x; }
    @Override
    public double getY() { return y; }


    public void feed() {
        feed(FoodType.APPLE);
    }

    public void feed(FoodType food) {
        startEatingAnim(); // chew animation
        switch (food) {
            case APPLE:    health = clamp(health + 5, 0, 100); hunger = clamp(hunger - 10, 0, 100); break;
            case PIZZA:    health = clamp(health - 5, 0, 100); hunger = clamp(hunger - 20, 0, 100); break;
            case CAKE:     health = clamp(health - 5, 0, 100); hunger = clamp(hunger - 15, 0, 100); break;
            case CANDY:    health = clamp(health - 3, 0, 100); hunger = clamp(hunger - 8,  0, 100); break;
            case BROCCOLI: health = clamp(health + 3, 0, 100); hunger = clamp(hunger - 5,  0, 100); break;
        }
    }

    public void startEatingAnim() {
        isEatingAnim = true;
        eatAnimStartMs = System.currentTimeMillis();
    }

    public void play() {
        happiness = Math.min(100, happiness + 20);
        hunger = Math.min(100, hunger + 10);
        energy = Math.max(0, energy - 15);
    }

    public void clean() {
        cleanliness = Math.min(100, cleanliness + 40);
        happiness = Math.min(100, happiness + 10);
        isDirty = false;
    }

    public void sleep() {
        isSleeping = !isSleeping;
        if (isSleeping) {
            energy = Math.min(100, energy + 50);
            happiness = Math.min(100, happiness + 5);
        }
    }

    public void changeColor() {
        colorScheme = (colorScheme + 1) % 6;
        happiness = Math.min(100, happiness + 5);
    }

    public void startJump() {
        if (!isJumping) {
            isJumping = true;
            jumpOffset = -50;
        }
    }

    public void updateJump() {
        if (isJumping) {
            jumpOffset += 5;
            if (jumpOffset >= 0) {
                jumpOffset = 0;
                isJumping = false;
            }
        }
    }

    public void updateStats() {
        long now = System.currentTimeMillis();

        // Blink
        if (now - lastBlink > 3000) {
            eyesClosed = true;
            if (now - lastBlink > 3300) {
                eyesClosed = false;
                lastBlink = now;
            }
        }

        if (isSleeping) {
            long sleepElapsed = now - lastSleepTickMillis;
            if (sleepElapsed >= 1000) {
                int secs = (int)(sleepElapsed / 1000);
                energy = clamp(energy + 2 * secs, 0, 100);
                lastSleepTickMillis += secs * 1000L;
            }
        } else {
            lastSleepTickMillis = now;
        }

        long elapsed = now - lastStatUpdateMillis;
        if (elapsed >= 2000) {
            int ticks = (int)(elapsed / 2000);
            lastStatUpdateMillis += ticks * 2000L;

            hunger = clamp(hunger + 1 * ticks, 0, 100);        
            cleanliness = clamp(cleanliness - 1 * ticks, 0, 100);
            if (!isSleeping) {
                energy = clamp(energy - 1 * ticks, 0, 100);
            }
        }

        if (isEatingAnim && System.currentTimeMillis() - eatAnimStartMs > EAT_ANIM_MS) {
            isEatingAnim = false;
        }

        if (energy < 50) {
            if (!penalizedLowEnergy) { health = clamp(health - 20, 0, 100); penalizedLowEnergy = true; }
        } else {
            penalizedLowEnergy = false;
        }

        if (hunger > 50) { 
            if (!penalizedHighHunger) { health = clamp(health - 20, 0, 100); penalizedHighHunger = true; }
        } else {
            penalizedHighHunger = false;
        }

        if (cleanliness < 50) {
            if (!penalizedLowClean) { health = clamp(health - 20, 0, 100); penalizedLowClean = true; }
        } else {
            penalizedLowClean = false;
        }

        isDirty = cleanliness < 50;
    }


    public int getHappiness() { return happiness; }
    public boolean isSleeping() { return isSleeping; }
    public int getHunger() { return hunger; }
    public int getCleanliness() { return cleanliness; }
    public int getEnergy() { return energy; }
    public int getHealth() { return health; }
}
