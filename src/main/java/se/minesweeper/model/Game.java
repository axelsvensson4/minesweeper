package se.minesweeper.model;

import se.minesweeper.enums.GameStatus;

public class Game {
    private Board board;
    private GameStatus gameStatus;

    public Game(int rows, int cols, int numberOfMines) {
        this.board = new Board(rows, cols, numberOfMines);
        this.gameStatus = GameStatus.NEW_GAME;
    }

    public void StartGame() {

    }

    public Board getBoard() {
        return board;
    }

    public GameStatus getGameStatus() {
        return gameStatus;
    }
}
