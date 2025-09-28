package tp2.view;

import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.paint.Color;
import tp2.model.GameModel;
import tp2.model.Ghost;
import tp2.model.Obstacle;

public class GameView {
    private final Canvas canvas;
    private final Label scoreLabel;
    private final Label timerLabel;
    private final CheckBox debugCheckBox;
    private final Button pauseButton;
    private final BorderPane root;
    private final GraphicsContext gc;
    private final Image background;
    private final Image ghostImg;

    private double bgOffset = 0;
    private static final int VIEW_WIDTH = 640;
    private static final int VIEW_HEIGHT = 400;

    
    private boolean flipped = false;
    private boolean wasOnGroundLastFrame = false;

    public GameView(Image background, Image ghostImg) {
        this.background = background;
        this.ghostImg = ghostImg;
        this.canvas = new Canvas(VIEW_WIDTH, VIEW_HEIGHT);
        this.gc = canvas.getGraphicsContext2D();

        pauseButton = new Button("Pause");
        //Button restartButton = new Button("Restart");
        debugCheckBox = new CheckBox("Debug Mode");
        scoreLabel = new Label("Score: 0");
        timerLabel = new Label("Time: 0s");
        Label title = new Label("Flappy Ghost");
        title.setStyle("-fx-font-size: 18px; -fx-font-weight: bold;");


        HBox top = new HBox(40, title, pauseButton, debugCheckBox, scoreLabel, timerLabel);

        top.setPrefHeight(40);
        top.setStyle("-fx-alignment: center;");

        root = new BorderPane();
        root.setTop(top);
        root.setCenter(canvas);
    }

    public void render(GameModel model, boolean debug, boolean gameOver) {
        double cameraX = model.getCameraX();
        Ghost ghost = model.getGhost();

        boolean isOnGround = ghost.isOnGround();

        
        if (isOnGround && !wasOnGroundLastFrame) {
            flipped = !flipped;
        }
        wasOnGroundLastFrame = isOnGround;

        
        if (flipped) {
            gc.save();
            gc.translate(0, canvas.getHeight());
            gc.scale(1, -1);
        }

        gc.clearRect(0, 0, VIEW_WIDTH, VIEW_HEIGHT);

        
        bgOffset = -cameraX % VIEW_WIDTH;
        gc.drawImage(background, bgOffset, 0, VIEW_WIDTH, VIEW_HEIGHT);
        if (bgOffset + VIEW_WIDTH < VIEW_WIDTH) {
            gc.drawImage(background, bgOffset + VIEW_WIDTH, 0, VIEW_WIDTH, VIEW_HEIGHT);
        }

        
        for (Obstacle o : model.getObstacles()) {
            o.draw(gc, debug, cameraX);
        }

        
        double ghostScreenX = 320;
        if (debug) {
            gc.setFill(Color.BLACK);
            gc.fillOval(ghostScreenX, ghost.getY(), Ghost.RADIUS * 2, Ghost.RADIUS * 2);
        } else {
            gc.drawImage(ghostImg, ghostScreenX, ghost.getY(), Ghost.RADIUS * 2, Ghost.RADIUS * 2);
        }

        
        if (flipped) {
            gc.restore();
        }

        scoreLabel.setText("Score: " + model.getScore());

        if (gameOver) {
            gc.setFill(Color.RED);
            gc.fillText("Game Over - Press SPACE to restart", 200, 200);
        }
    }

    public Canvas getCanvas() { return canvas; }
    public BorderPane getRoot() { return root; }
    public Button getPauseButton() { return pauseButton; }
    public CheckBox getDebugCheckBox() { return debugCheckBox; }
    public Label getTimerLabel() { return timerLabel; }
}
