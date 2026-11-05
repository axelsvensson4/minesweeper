package se.minesweeper.view;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.input.MouseButton;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import se.minesweeper.controller.GameController;
import se.minesweeper.model.Game;

public class GameView {

    private Game game;
    private GameController gameController;
    private Button [][] buttonList;

    public GameView(Game game, GameController gameController) {
        this.game = game;
        this.gameController = gameController;
        this.buttonList = new Button[game.getBoard().getCols()][game.getBoard().getRows()];
    }

    public VBox createView() throws Exception {

        GridPane gridPane = createGrid();
        VBox score = createMenu();

        VBox root = new VBox(10, score, gridPane);

        return root;
    }

    private VBox createMenu() {


        Label score = new Label("Poäng: 0");

        return new VBox(20, score);


    }


    private GridPane createGrid() {
        GridPane gridPane = new GridPane();

        for (int i = 0; i < game.getBoard().getCols(); i++) {
            for (int j = 0; j < game.getBoard().getRows(); j++) {
                String s = game.getBoard().getSquaresList()[j][i].hasMine() ? "\uD83D\uDCA3" : "O";
                Button button = new Button(s);
                int clickedCol = i;
                int clickedRow = j;
                button.setOnMouseClicked(e -> gameController.handleClick(clickedRow, clickedCol, e.getButton() == MouseButton.PRIMARY)
                );
                gridPane.add(button, i , j);
                buttonList[j][i] = button;
            }
        }

        return gridPane;
    }

    public void updateBoard() {

    }


}
