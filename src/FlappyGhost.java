/**
 * Joseph Soufsaf, Parsa Makari
 * 30-07-2025
 * IFT1025
 */
import tp2.controller.GameController;
import javafx.application.Application;
import javafx.application.Platform;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.stage.Stage;
import tp2.model.GameModel;
import tp2.view.GameView;


/**
 * Ce fichier est le point d'entree de notre application. Il s'agit du 
 * flappy Ghost, une prise moderne sur le jeu flappy bird. 
 * La classe utilise les classes GameModel, GameView, GameController, qui definissent notre
 * jeu en utilisant l'architechture MVC.
 */

public class FlappyGhost extends Application {
    @Override
    public void start(Stage stage) {
        stage.setTitle("Flappy Ghost");
        stage.setResizable(false);
        stage.getIcons().add(new Image("file:resources/ghost.png"));

        Image bg = new Image("file:resources/bg.png");
        Image ghostImg = new Image("file:resources/ghost.png");
        Image[] obstacleImgs = new Image[27];
        for (int i = 0; i < 27; i++) {
            obstacleImgs[i] = new Image("file:resources/" + i + ".png");
        }

        GameModel model = new GameModel(obstacleImgs);
        GameView view = new GameView(bg, ghostImg);
        Scene scene = new Scene(view.getRoot(), 640, 440);

        Platform.runLater(() -> view.getCanvas().requestFocus());
        scene.setOnMouseClicked(e -> view.getCanvas().requestFocus());

        new GameController(model, view, scene);

        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}
