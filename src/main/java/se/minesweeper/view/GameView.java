package se.minesweeper.view;

import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.input.MouseButton;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import se.minesweeper.controller.GameController;
import se.minesweeper.enums.GameStatus;
import se.minesweeper.model.Board;
import se.minesweeper.model.Game;
import se.minesweeper.model.Square;

public class GameView {

    private final Game game;
    private final GameController gameController;
    private Button [][] buttonList;
    private GridPane gridPane;

    Label score;
    Label status;
    ComboBox<Integer> boardSize;

    public GameView(Game game, GameController gameController) {
        this.game = game;
        this.gameController = gameController;
        this.buttonList = new Button[game.getBoard().getRowsAndCols()][game.getBoard().getRowsAndCols()];
    }

    public VBox createView() throws Exception {

        GridPane gridPane = createGrid();
        HBox score = createMenu();
        HBox settingsMenu = settingsMenu();

        VBox root = new VBox(10, settingsMenu, score, gridPane);

        return root;
    }

    private HBox settingsMenu() {
        boardSize = new ComboBox<>();
        boardSize.getItems().addAll(6, 9, 12);
        boardSize.setValue(9);

        return new HBox(20, boardSize);
    }

    private HBox createMenu() {
        score = new Label("Minor kvar:" + (game.getBoard().getNumberOfMines()-game.getNumberOfFlags()));
        Button newGameButton = new Button("Nytt spel");
        status = new Label(game.getGameStatus().toString());


        newGameButton.setOnAction(e -> gameController.startNewGame(boardSize.getValue()));

        return new HBox(20, score, newGameButton, status);
    }

    private GridPane createGrid() {
        gridPane = new GridPane();
        Board board = game.getBoard();

        for (int row = 0; row < board.getRowsAndCols(); row++) {
            for (int col = 0; col < board.getRowsAndCols(); col++) {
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

    private void rebuildGrid() {
        Board board = game.getBoard();
        int colAndRows = game.getBoard().getRowsAndCols();
        buttonList = new Button[colAndRows][colAndRows];
        gridPane.getChildren().clear();

        for (int row = 0; row < board.getRowsAndCols(); row++) {
            for (int col = 0; col < board.getRowsAndCols(); col++) {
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
    }

    public void updateBoard() {
        Board board = game.getBoard();

        if (board.getRowsAndCols() != buttonList.length ) {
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
        for (int row = 0; row < game.getBoard().getRowsAndCols(); row++) {
            for (int col = 0; col < game.getBoard().getRowsAndCols(); col++) {
                Square square = board.getSquare(row, col);
                Button button = buttonList[row][col];
                if (square.isFlagged()) {
                    button.setText("🚩");
                    /* Remove this mine */
                } /*else if (square.hasMine()) {
                    button.setText("💣");
                }*/ else if (square.isRevealed()) {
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
        for (int row = 0; row < game.getBoard().getRowsAndCols(); row++) {
            for (int col = 0; col < game.getBoard().getRowsAndCols(); col++) {
                Square square = board.getSquare(row, col);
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
        for (int row = 0; row < game.getBoard().getRowsAndCols(); row++) {
            for (int col = 0; col < game.getBoard().getRowsAndCols(); col++) {
                Square square = game.getBoard().getSquare(row, col);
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

    private Button createSquareButton(int row, int col) {
        
    }




}
