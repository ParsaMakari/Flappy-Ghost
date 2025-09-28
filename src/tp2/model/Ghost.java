package tp2.model;

public class Ghost {
    public static final double RADIUS = 30;
    private double x = 320;
    private double y = 200;
    private double velocityY = 0;
    private final double jumpStrength = -300;
    private double gravity = 500;

    public void update(double dt) {
        velocityY += gravity * dt;
        velocityY = Math.max(-300, Math.min(300, velocityY));
        y += velocityY * dt;

        if (y < 0) {
            y = 0;
            velocityY = -velocityY;
        } else if (y + RADIUS * 2 > 400) {
            y = 400 - RADIUS * 2;
            velocityY = -velocityY;
        }
    }

    public void jump() {
        velocityY = jumpStrength;
    }

    public void increaseGravity() {
        gravity += 15;
    }

    public double getX() { return x; }
    public double getY() { return y; }
    public double getVelocityY() { return velocityY; }
    public double getGravity() { return gravity; }

    public boolean isOnGround() {
        return y + RADIUS * 2 >= 400;
    }

    public void reset() {
        x = 320;
        y = 200;
        velocityY = 0;
        gravity = 500;
    }
}
