package se.minesweeper.view;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.input.MouseButton;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import se.minesweeper.controller.GameController;
import se.minesweeper.enums.GameStatus;
import se.minesweeper.model.Board;
import se.minesweeper.model.Game;
import se.minesweeper.model.Square;

public class GameView {

    private Game game;
    private GameController gameController;
    private Button [][] buttonList;

    public GameView(Game game, GameController gameController) {
        this.game = game;
        this.gameController = gameController;
        this.buttonList = new Button[game.getBoard().getRows()][game.getBoard().getCols()];
    }

    public VBox createView() throws Exception {

        GridPane gridPane = createGrid();
        VBox score = createMenu();

        VBox root = new VBox(10, score, gridPane);

        return root;
    }

    private VBox createMenu() {
        Label score = new Label("Poäng: 0");
        Button newGameButton = new Button("Nytt spel");

        newGameButton.setOnAction(e -> gameController.startNewGame());

        return new VBox(20, score, newGameButton);

    }

    private GridPane createGrid() {
        GridPane gridPane = new GridPane();

        for (int i = 0; i < game.getBoard().getCols(); i++) {
            for (int j = 0; j < game.getBoard().getRows(); j++) {
                Button button = new Button(" ");
                int clickedCol = i;
                int clickedRow = j;
                button.setMinSize(35,35);
                button.setOnMouseClicked(e -> gameController.handleClick(clickedRow, clickedCol, e.getButton() == MouseButton.PRIMARY)
                );
                gridPane.add(button, i , j);
                buttonList[j][i] = button;
            }
        }
        return gridPane;
    }


    public void updateBoard() {

        Board board = game.getBoard();

        for (int col = 0; col < game.getBoard().getCols(); col++) {
            for (int row = 0; row < game.getBoard().getRows(); row++) {
                Square square = board.getSquaresList()[row][col];
                Button button = buttonList[row][col];
                if (square.isFlagged()) {
                    button.setText("🚩");
                } else if (square.hasMine() && game.getGameStatus() != GameStatus.ACTIVE) {
                    button.setText("💣");
                } else if (square.isRevealed()) {
                    int nearbyMinesNumber = square.getNumberOfNearbyMines();
                    String numbersLabel = nearbyMinesNumber == 0 ? "" : String.valueOf(nearbyMinesNumber);
                    button.setText(numbersLabel);
                    button.setStyle("-fx-background-color: #d4d4d8;");
                }
            }
        }


    }


}
