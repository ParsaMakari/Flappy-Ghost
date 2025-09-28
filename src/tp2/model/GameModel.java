package tp2.model;

import javafx.scene.image.Image;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class GameModel {
    private final Ghost ghost = new Ghost();
    private final List<Obstacle> obstacles = new ArrayList<>();
    private int score = 0;
    private int passedObstacles = 0;
    private double ghostSpeed = 120;
    private double spawnTimer = 0;
    private double cameraX = 0;

    private final Random random = new Random();
    private final Image[] obstacleImages;

    public GameModel(Image[] obstacleImages) {
        this.obstacleImages = obstacleImages;
    }

    public void update(double dt, boolean debugMode) {
        ghost.update(dt);
        cameraX += ghostSpeed * dt; 

        spawnTimer += dt;
        if (spawnTimer > 3) {
            spawnObstacle();
            spawnTimer = 0;
        }

        obstacles.removeIf(o -> o.getX() + o.getRadius() * 2 < cameraX - 100);

        for (Obstacle o : obstacles) {
            o.update(dt, 0); 
            if (o.getX() + o.getRadius() * 2 < cameraX && !o.isCounted()) {
                score += 5;
                passedObstacles++;
                o.setCounted(true);
                if (passedObstacles % 2 == 0) {
                    ghostSpeed += 15;
                    ghost.increaseGravity();
                }
            }
        }
    }

    public boolean checkCollisions(boolean debug) {
        for (Obstacle o : obstacles) {
            if (o.collidesWith(cameraX, ghost.getY(), Ghost.RADIUS) && !debug) {
                return true;
            }
        }
        return false;
    }

    private void spawnObstacle() {
        double y = 50 + random.nextDouble() * 300;
        double radius = 10 + random.nextDouble() * 35;
        ObstacleType type = ObstacleType.values()[random.nextInt(3)];
        Image image = obstacleImages[random.nextInt(obstacleImages.length)];
        obstacles.add(new Obstacle(cameraX + 640, y, radius, type, image)); 
    }

    public void reset() {
        obstacles.clear();
        score = 0;
        passedObstacles = 0;
        ghostSpeed = 120;
        cameraX = 0;
        ghost.reset();
    }

    public Ghost getGhost() { return ghost; }
    public List<Obstacle> getObstacles() { return obstacles; }
    public int getScore() { return score; }
    public double getGhostSpeed() { return ghostSpeed; }
    public double getCameraX() { return cameraX; }
}
