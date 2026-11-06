package se.minesweeper.model;

import se.minesweeper.enums.GameStatus;

public class Game {
    private Board board;
    private GameStatus gameStatus;

    public Game() {
        startGame(9,9,10);
    }

    public void startGame(int rows, int cols, int numberOfMines) {
        this.board = new Board(rows,cols, numberOfMines);
        this.gameStatus = GameStatus.NEW_GAME;
    }

    public void checkGameStatus(){

    }

    public Board getBoard() {
        return board;
    }

    public GameStatus getGameStatus() {
        return gameStatus;
    }

    public void setGameStatus(GameStatus gameStatus) {
        this.gameStatus = gameStatus;
    }
}
