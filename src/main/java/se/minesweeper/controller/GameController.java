package se.minesweeper.controller;

import se.minesweeper.enums.GameStatus;
import se.minesweeper.model.Board;
import se.minesweeper.model.Game;
import se.minesweeper.view.GameView;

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

    public void handleClick(int row, int col, Boolean leftClick) {
        Board board = game.getBoard();

        if (leftClick) {
            if (game.getGameStatus() == GameStatus.NEW_GAME) {
                board.placeMines(row, col);

                for (int i = 0; i < board.getRows(); i++) {
                    for (int j = 0; j < board.getCols(); j++) {
                        board.calculateNearbyMines(i,j);
                    }
                }
                revealSquare(row, col);
                game.setGameStatus(GameStatus.ACTIVE);

            } else {
                revealSquare(row, col);
            }

        } else {
            toogleFlag(row, col);
        }

        onGameChanged.run();

    }

    public void revealSquare(int row, int col) {
        Board board = game.getBoard();

        board.reveal(row, col);

        if(board.getSquaresList()[row][col].hasMine()) {
            game.setGameStatus(GameStatus.LOST);
        }
    }


    public void toogleFlag(int row, int col) {
        this.game.getBoard().getSquaresList()[row][col].toogleFlag();

    }

    public void startNewGame() {
        game.startGame(9,9,10);
        onGameChanged.run();
    }

}
