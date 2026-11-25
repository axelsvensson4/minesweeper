package se.minesweeper.controller;

import se.minesweeper.model.Game;
import java.util.Objects;

public class GameController {
    private final Game game;
    private Runnable onGameChanged;

    public GameController(Game game) {
        this.game = Objects.requireNonNull(game, "Game cant be null");
        this.onGameChanged = () -> {};
    }

    public void setOnGameChanged(Runnable callback) {

        onGameChanged = Objects.requireNonNull(callback, "Callback cant be null.");
    }

    public void handleClick(int row, int col, boolean leftClick) {
        if (leftClick) {
            game.revealSquare(row, col);
        } else {
            game.toggleFlag(row, col);
        }
        onGameChanged.run();
    }

    public void startNewGame(int rowsAndCols) {
        game.startGame(rowsAndCols);
        onGameChanged.run();
    }

}
