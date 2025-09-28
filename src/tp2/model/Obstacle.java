package tp2.model;

import javafx.scene.image.Image;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import java.util.Random;

public class Obstacle {
    private double x, y, radius;
    private final ObstacleType type;
    private final Image image;
    private final double initialY;
    private double time;
    private boolean counted = false;
    private boolean collides = false;
    private double teleportTimer = 0;
    private final Random rand = new Random();

    public Obstacle(double x, double y, double radius, ObstacleType type, Image image) {
        this.x = x;
        this.y = y;
        this.radius = radius;
        this.type = type;
        this.image = image;
        this.initialY = y;
        this.time = 0;
    }

    public void update(double dt, double ghostSpeed) {
        x -= ghostSpeed * dt;

        switch (type) {
            case SINUS -> {
                time += dt;
                y = initialY + 50 * Math.sin(time * 2);
            }
            case QUANTIQUE -> {
                teleportTimer += dt;
                if (teleportTimer >= 0.2) {
                    x += rand.nextInt(61) - 30;
                    y += rand.nextInt(61) - 30;
                    teleportTimer = 0;
                }
            }
        }
    }

    public void draw(GraphicsContext gc, boolean debug, double cameraX) {
        double drawX = x - cameraX + 320; // 100 = position fixe du fantôme
        if (debug) {
            gc.setFill(collides ? Color.RED : Color.YELLOW);
            gc.fillOval(drawX - radius, y - radius, radius * 2, radius * 2);
        } else {
            gc.drawImage(image, drawX - radius, y - radius, radius * 2, radius * 2);
        }
    }

    public boolean collidesWith(double ghostX, double ghostY, double ghostRadius) {
        double dx = (x - ghostX);
        double dy = (y - ghostY);
        double distance = Math.sqrt(dx * dx + dy * dy);
        collides = distance < (radius + ghostRadius);
        return collides;
    }

    public boolean isCounted() { return counted; }
    public void setCounted(boolean counted) { this.counted = counted; }
    public double getX() { return x; }
    public double getRadius() { return radius; }
}
