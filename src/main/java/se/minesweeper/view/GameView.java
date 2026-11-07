package se.minesweeper.view;
import javafx.collections.ObservableList;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.input.MouseButton;
import javafx.scene.layout.*;
import se.minesweeper.controller.GameController;
import se.minesweeper.enums.GameStatus;
import se.minesweeper.model.Board;
import se.minesweeper.model.Game;
import se.minesweeper.model.Square;

import java.util.List;

public class GameView {

    private Game game;
    private GameController gameController;
    private Button [][] buttonList;
    private ComboBox<Integer> boardSize;
    private GridPane gridPane;
    private int numberOfMines;

    Label score;
    Label status;

    public GameView(Game game, GameController gameController) {
        boardSize = new ComboBox<>();
        boardSize.getItems().addAll(6, 9, 12);
        boardSize.setValue(9);
        this.gameController = gameController;
        this.game = game;
        this.buttonList = new Button[boardSize.getValue()][boardSize.getValue()];
        this.gridPane = new GridPane();
    }

    public VBox createView() throws Exception {
        HBox score = createMenu();
        HBox settingsMenu = settingsMenu();
        gridPane = createGrid();
        BorderPane grid = new BorderPane(gridPane);
        grid.centerProperty();


        VBox root = new VBox(10, settingsMenu, score, grid);

        return root;
    }

    private HBox settingsMenu() {
        return new HBox(20, boardSize);
    }

    private HBox createMenu() {
        score = new Label("Minor kvar:" + (game.getBoard().getNumberOfMines()-game.getNumberOfFlags()));
        Button newGameButton = new Button("Nytt spel");
        status = new Label(game.getGameStatus().toString());

        newGameButton.setOnAction(e -> gameController.startNewGame(boardSize.getValue(), boardSize.getValue(), numberOfMines));

        return new HBox(20, score, newGameButton, status);
    }

    private GridPane createGrid() {
        for (int row = 0; row < game.getBoard().getRows(); row++) {
            for (int col = 0; col < game.getBoard().getCols(); col++) {
                Button button = new Button(" ");
                int clickedCol = col;
                int clickedRow = row;
                button.setMinSize(40,40);
                button.setStyle(
                        "-fx-background-color: #9ca3af;" +
                                "-fx-border-color: #6b7280;" +
                                "-fx-border-width: 2px;" +
                                "-fx-background-radius: 0;"
                );
                button.setOnMouseClicked(e -> gameController.handleClick(clickedRow, clickedCol, e.getButton() == MouseButton.PRIMARY)
                );
                gridPane.add(button, col , row);
                buttonList[row][col] = button;
            }
        }

        return gridPane;
    }

    private GridPane rebuildGrid() {
        Board board = game.getBoard();
        int rows = board.getRows();
        int cols = board.getCols();

        gridPane.getChildren().clear();
        buttonList = new Button[rows][cols];

        for (int row = 0; row < rows; row++) {
            for (int col = 0; col < cols; col++) {
                Button button = new Button(" ");
                int clickedCol = col;
                int clickedRow = row;
                button.setMinSize(40,40);
                button.setStyle(
                        "-fx-background-color: #9ca3af;" +
                                "-fx-border-color: #6b7280;" +
                                "-fx-border-width: 2px;" +
                                "-fx-background-radius: 0;"
                );
                button.setOnMouseClicked(e -> gameController.handleClick(clickedRow, clickedCol, e.getButton() == MouseButton.PRIMARY)
                );
                gridPane.add(button, col , row);
                buttonList[row][col] = button;
            }
        }
        return gridPane;
    }

    public void updateBoard() {

        Board board = game.getBoard();

        if (buttonList[0].length != board.getCols()) {
            rebuildGrid();
        }


        if (game.getGameStatus() == GameStatus.NEW_GAME) {
            updateBoardNewGame(board);
        }

        if (game.getGameStatus() == GameStatus.ACTIVE) {
            updateBoardActiveGame(board);
        }

        if (game.getGameStatus() == GameStatus.LOST) {
            updateBoardLostGame(board);
        }

        if (game.getGameStatus() == GameStatus.WIN) {
            updateBoardLostGame(board);
        }

        updateStats();
    }

    private void updateBoardActiveGame(Board board) {
        for (int row = 0; row < game.getBoard().getRows(); row++) {
            for (int col = 0; col < game.getBoard().getCols(); col++) {
                Square square = board.getSquaresList()[row][col];
                Button button = buttonList[row][col];
                if (square.isFlagged()) {
                    button.setText("🚩");
                    /* Remove this mine */
                } else if (square.hasMine()) {
                    button.setText("💣");
                } else if (square.isRevealed()) {
                    int nearbyMinesNumber = square.getNumberOfNearbyMines();
                    String numbersLabel = nearbyMinesNumber == 0 ? "" : String.valueOf(nearbyMinesNumber);
                    button.setText(numbersLabel);
                    button.setStyle(
                            "-fx-background-color: #e5e7eb;" +
                                    "-fx-border-color: #9ca3af;" +
                                    "-fx-border-width: 1px;" +
                                    "-fx-background-radius: 0;"
                    );
                } else if (!square.isFlagged() && !square.isRevealed()) {
                    button.setText("");
                }
            }
        }
    }

    private void updateBoardLostGame(Board board) {
        for (int row = 0; row < game.getBoard().getRows(); row++) {
            for (int col = 0; col < game.getBoard().getCols(); col++) {
                Square square = board.getSquaresList()[row][col];
                Button button = buttonList[row][col];
                if (square.isFlagged() && square.hasMine()) {
                    button.setText("X");
                } else if (square.hasMine()) {
                    button.setText("💣");
                } else if (square.isRevealed()) {
                    int nearbyMinesNumber = square.getNumberOfNearbyMines();
                    String numbersLabel = nearbyMinesNumber == 0 ? "" : String.valueOf(nearbyMinesNumber);
                    button.setText(numbersLabel);
                    button.setStyle(
                            "-fx-background-color: #e5e7eb;" +
                                    "-fx-border-color: #9ca3af;" +
                                    "-fx-border-width: 1px;" +
                                    "-fx-background-radius: 0;"
                    );
                }

            }
        }
    }

    private void updateBoardNewGame(Board board) {
        for (int row = 0; row < game.getBoard().getRows(); row++) {
            for (int col = 0; col < game.getBoard().getCols(); col++) {
                Square square = game.getBoard().getSquaresList()[row][col];
                Button button = buttonList[row][col];
                if (square.isFlagged()) {
                    button.setText("🚩");
                } else {
                    button.setText("");
                }
                button.setStyle(
                        "-fx-background-color: #9ca3af;" +
                                "-fx-border-color: #6b7280;" +
                                "-fx-border-width: 2px;" +
                                "-fx-background-radius: 0;"
                );

            }
        }
    }

    private void updateStats() {
        int mineScore = game.getBoard().getNumberOfMines()-game.getNumberOfFlags();
        score.setText("Minor kvar: " + mineScore);
        status.setText(game.getGameStatus().toString());
    }




}
