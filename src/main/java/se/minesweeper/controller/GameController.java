package se.minesweeper.controller;

import se.minesweeper.model.Board;
import se.minesweeper.model.Game;

public class GameController {
    private Game game;
    private Runnable onGameChanged;

    public GameController(Game game) {
        this.game = game;
        this.onGameChanged = () -> {};
    }

    public void setOnGameChanged(Runnable callback) {
        onGameChanged = callback;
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
