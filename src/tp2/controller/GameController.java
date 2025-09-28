package tp2.controller;

import javafx.application.Platform;
import javafx.scene.Scene;
import javafx.scene.input.KeyCode;
import javafx.animation.AnimationTimer;
import tp2.model.GameModel;
import tp2.view.GameView;

public class GameController {
    private final GameModel model;
    private final GameView view;
    private boolean paused = false;
    private boolean gameOver = false;
    private boolean debug = false;
    private boolean allowRestart = false;
    private long lastTime = 0;
    private long startTime;

    public GameController(GameModel model, GameView view, Scene scene) {
        this.model = model;
        this.view = view;
        this.startTime = System.nanoTime();

        view.getPauseButton().setOnAction(e -> {
            paused = !paused;
            view.getPauseButton().setText(paused ? "Resume" : "Pause");
        });

        view.getDebugCheckBox().setOnAction(e -> debug = view.getDebugCheckBox().isSelected());

        scene.setOnKeyPressed(e -> {
            if (e.getCode() == KeyCode.SPACE && !paused && !gameOver) {
                model.getGhost().jump();
            } else if (e.getCode() == KeyCode.ESCAPE) {
                Platform.exit();
            } else if (e.getCode() == KeyCode.SPACE && gameOver && allowRestart) {
                model.reset();
                gameOver = false;
                allowRestart = false;
                startTime = System.nanoTime();
            }
        });

        new AnimationTimer() {
            public void handle(long now) {
                if (lastTime == 0) {
                    lastTime = now;
                    return;
                }
                double dt = (now - lastTime) / 1e9;
                lastTime = now;

                if (!paused && !gameOver) {
                    model.update(dt, debug);
                    gameOver = model.checkCollisions(debug);
                    if (gameOver) allowRestart = true;
                }

                long elapsed = (System.nanoTime() - startTime) / 1_000_000_000;
                view.getTimerLabel().setText("Time: " + elapsed + "s");
                view.render(model, debug, gameOver);
            }
        }.start();
    }
}

