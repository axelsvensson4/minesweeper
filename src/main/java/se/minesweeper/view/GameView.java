package se.minesweeper.view;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.geometry.Orientation;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.Separator;
import javafx.scene.input.MouseButton;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.util.Duration;
import javafx.util.StringConverter;
import se.minesweeper.controller.GameController;
import se.minesweeper.enums.GameStatus;
import se.minesweeper.model.Board;
import se.minesweeper.model.Game;
import se.minesweeper.model.Square;

import java.util.Arrays;

public class GameView {

    private final Game game;
    private final GameController gameController;
    private Button [][] buttonList;
    private GridPane gridPane;
    private Label score;
    private Label status;
    private ComboBox<Integer> boardSize;
    private Timeline timeline;
    private Label time;

    public GameView(Game game, GameController gameController) {
        this.game = game;
        this.gameController = gameController;
    }

    public VBox createView() throws Exception {

        VBox title = title();
        title.setAlignment(Pos.CENTER);

        HBox menu = new HBox(30, minesLeft(), separator(), headMenu(), separator(), time());
        menu.setAlignment(Pos.CENTER);
        menu.getStyleClass().setAll("HBox", "menu");

        GridPane gridPane = createGrid();
        gridPane.setAlignment(Pos.CENTER);
        gridPane.getStyleClass().add("grid-layout");

        return new VBox(10, title, menu, gridPane);
    }

    private VBox title() {
        Label title = new Label("Minesweeper");
        title.getStyleClass().add("title");

        status = new Label("New Game");
        status.setAlignment(Pos.CENTER);
        status.getStyleClass().add("game-status");
        status.getStyleClass().add("status-new");

        return new VBox(title, status);
    }

    private Separator separator() {
        return new Separator(Orientation.VERTICAL);
    }


    private GridPane createGrid() {
        gridPane = new GridPane();
        placeButtons();
        return gridPane;
    }

    private void rebuildGrid() {
        gridPane.getChildren().clear();
        placeButtons();
    }

    private VBox minesLeft() {
        Label minesLeft = new Label("Mines");
        minesLeft.setAlignment(Pos.CENTER);
        minesLeft.getStyleClass().add("label-mines-title");
        score = new Label(String.valueOf(game.getBoard().getNumberOfMines()-game.getNumberOfFlags()));
        score.setAlignment(Pos.CENTER);
        score.getStyleClass().add("label-mines");

        return new VBox(0, minesLeft, score);

    }

    private VBox time() {
        Label timeLabel = new Label("Time");
        timeLabel.setAlignment(Pos.CENTER);
        timeLabel.getStyleClass().add("label-time-title");
        time = new Label("00:00");
        time.setAlignment(Pos.CENTER);
        time.getStyleClass().add("label-time");

        this.timeline = new Timeline(new KeyFrame(Duration.seconds(1), e -> updateTime()));
        timeline.setCycleCount(Timeline.INDEFINITE);
        timeline.play();

        return new VBox(0, timeLabel, time);
    }

    private VBox headMenu() {

        Button newGameButton = new Button("New Game");
        newGameButton.setOnAction(e -> gameController.startNewGame(boardSize.getValue()) );
        newGameButton.getStyleClass().add("game-button");

        HBox settings = new HBox(5, settingsMenu(), newGameButton);
        settings.setAlignment(Pos.CENTER);

        return new VBox(settings);
    }

    private void boardSizeConverter() {
        boardSize.setConverter(new StringConverter<>() {
            @Override
            public String toString(Integer object) {
                if (object == null) {
                    return "";
                }
                return "%sx%s".formatted(object, object);
            }

            @Override
            public Integer fromString(String string) {
                String[] parts = string.split("x");
                return Integer.parseInt(parts[0]);
            }
        });
    }

    private HBox settingsMenu() {
        boardSize = new ComboBox<>();
        boardSize.getItems().addAll(6, 9, 12);
        boardSize.setValue(9);
        boardSizeConverter();
        boardSize.getStyleClass().add("board-size");

        return new HBox (boardSize);
    }

    private void placeButtons() {
        this.buttonList = new Button[game.getBoard().getRowsAndCols()][game.getBoard().getRowsAndCols()];
        Board board = game.getBoard();
        for (int row = 0; row < board.getRowsAndCols(); row++) {
            for (int col = 0; col < board.getRowsAndCols(); col++) {
                Button button = createSquareButton(row, col);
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

        for (int row = 0; row < game.getBoard().getRowsAndCols(); row++) {
            for (int col = 0; col < game.getBoard().getRowsAndCols(); col++) {
                Square square = game.getBoard().getSquare(row, col);
                Button button = getSquareButton(row, col);
                updateSquare(button, square, game.getGameStatus());
            }
        }
        updateStats();
    }


    private void updateStats() {
        int mineScore = game.getBoard().getNumberOfMines()-game.getNumberOfFlags();
        score.setText(String.valueOf(mineScore));
        status.setText(game.getGameStatus().getDisplayName());
        updateTime();

        status.getStyleClass().remove("status-new");
        status.getStyleClass().remove("status-lost");
        status.getStyleClass().remove("status-win");
        status.getStyleClass().remove("status-active");

        if (game.getGameStatus() == GameStatus.NEW_GAME) {
            status.getStyleClass().add("status-new");
        } else if (game.getGameStatus() == GameStatus.ACTIVE) {
            status.getStyleClass().add("status-active");
        } else if (game.getGameStatus() == GameStatus.WIN) {
            status.getStyleClass().add("status-win");
        } else if (game.getGameStatus() == GameStatus.LOST) {
            status.getStyleClass().add("status-lost");
        }
    }

    private Button createSquareButton(int row, int col) {
        Button button = new Button(" ");
        button.setMinSize(40,40);
        button.getStyleClass().addAll("button", "square-hidden");
        button.setOnMouseClicked(e -> gameController.handleClick(row, col, e.getButton() == MouseButton.PRIMARY)
        );
        return button;
    }

    private Button getSquareButton(int row, int col) {
        return buttonList[row][col];
    }

    private void updateSquare(Button button, Square square, GameStatus gameStatus) {

        button.setText("");
        button.setMinSize(40,40);
        button.getStyleClass().setAll("button", "square-hidden");

        if (gameStatus == GameStatus.WIN || gameStatus == GameStatus.LOST) {
            if (square.hasMine()) {
                button.setText("💣");
                if (square.isFlagged()) {
                    button.getStyleClass().setAll("button", "square-green");
                } else {
                    button.getStyleClass().setAll("button", "square-red");
                }
            } else if (square.isFlagged()) {
                button.setText("⚑");
                button.getStyleClass().setAll("button", "square-flag");
                if (square.hasMine()) {
                    button.getStyleClass().setAll("button", "square-green");
                } else {
                    button.getStyleClass().setAll("button", "square-red");
                }

            }

        } else if (square.isFlagged()) {
            button.setText("⚑");
            button.getStyleClass().setAll("button", "square-flag");
        }

        if (square.isRevealed() && !square.hasMine()) {
            int nearbyMinesNumber = square.getNumberOfNearbyMines();
            String numbersLabel = nearbyMinesNumber == 0 ? "" : String.valueOf(nearbyMinesNumber);
            button.setText(numbersLabel);
            button.getStyleClass().setAll("button", "square-revealed");
        }
    }

    private void updateTime() {
        long gameTimeSeconds = game.getGameTime();
        long minutes = gameTimeSeconds / 60;
        long seconds = gameTimeSeconds % 60;

        time.setText(String.format("%02d:%02d", minutes, seconds));
    }

}
