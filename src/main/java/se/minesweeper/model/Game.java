package se.minesweeper.model;

import se.minesweeper.enums.GameStatus;

public class Game {
    private Board board;
    private GameStatus gameStatus;

    public Game(Board board) {
        this.board = board;
        this.gameStatus = GameStatus.NEW_GAME;
    }

    public void StartGame() {

        board.placeMines(10);

    }

    public Board getBoard() {
        return board;
    }

    public GameStatus getGameStatus() {
        return gameStatus;
    }
}
