package se.minesweeper.app;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import se.minesweeper.controller.GameController;
import se.minesweeper.model.Game;
import se.minesweeper.view.GameView;

public class MinesweeperApplication extends Application {

    @Override
    public void start(Stage stage) throws Exception {

        Game game = new Game(9);
        GameController gameController = new GameController(game);
        GameView gameView = new GameView(game, gameController);
        gameController.setOnGameChanged(gameView::updateBoard);

        VBox root = gameView.createView();

        Scene scene = new Scene(root, 500, 560);

        scene.getStylesheets().add("/styles/minesweeper.css");

        stage.setTitle("Minesweeper");
        stage.setScene(scene);
        stage.setResizable(false);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }


}
