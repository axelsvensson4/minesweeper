package se.minesweeper.controller;

import se.minesweeper.enums.GameStatus;
import se.minesweeper.model.Board;
import se.minesweeper.model.Game;
import se.minesweeper.model.Square;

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

        if (game.getGameStatus() == GameStatus.LOST || game.getGameStatus() == GameStatus.WIN) {
            return;
        }

        if (leftClick) {
            if (game.getGameStatus() == GameStatus.NEW_GAME) {
                board.placeMines(row, col);

                for (int i = 0; i < board.getRowsAndCols(); i++) {
                    for (int j = 0; j < board.getRowsAndCols(); j++) {
                        board.calculateNearbyMines(i,j);
                    }
                }
                revealSquare(row, col);
                game.setGameStatus(GameStatus.ACTIVE);

            } else {
                revealSquare(row, col);
                System.out.println(game.getNumberOfSafeSquares());
            }

        } else {
            toogleFlag(row, col);
        }

        game.checkGameStatus();
        onGameChanged.run();

    }

    public void revealSquare(int row, int col) {
        Board board = game.getBoard();
        Square square = board.getSquaresList()[row][col];

        if (!square.isFlagged()) {
            board.reveal(row, col);
        }

        if (!square.isFlagged() && square.hasMine()) {
            game.setGameStatus(GameStatus.LOST);
        }
    }

    public void toogleFlag(int row, int col) {
        Board board = this.game.getBoard();
        if (!board.getSquaresList()[row][col].isRevealed()) {
            board.getSquaresList()[row][col].toogleFlag();
        }
    }

    public void startNewGame(int rowsAndCols) {
        int numberofMines = (rowsAndCols*rowsAndCols)/8;
        game.getBoard().setRowsAndCols(rowsAndCols);
        game.startGame(rowsAndCols, numberofMines);
        onGameChanged.run();
    }

}
