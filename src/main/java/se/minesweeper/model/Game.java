package se.minesweeper.model;

import se.minesweeper.enums.GameStatus;

public class Game {
    private Board board;
    private GameStatus gameStatus;

    public Game(int rowAndCols, int numberOfMines) {
        startGame(rowAndCols, numberOfMines);
    }

    public Board getBoard() {
        return board;
    }

    public void startGame(int rowsAndCols, int numberOfMines) {
        this.board = new Board(rowsAndCols, numberOfMines);
        this.gameStatus = GameStatus.NEW_GAME;
    }

    public void checkGameStatus(){

        if (getNumberOfSafeSquares() == 0) {
            this.gameStatus = GameStatus.WIN;
        }

        System.out.println("Säkra rutor kvar: " + getNumberOfSafeSquares());
    }

    public int getNumberOfSafeSquares(){
        int numberOfSafeSquares = 0;
        for (int row = 0; row < board.getRowsAndCols(); row++) {
            for (int col = 0; col < board.getRowsAndCols(); col++) {
                if(!board.getSquaresList()[row][col].isRevealed() && !board.getSquaresList()[row][col].hasMine()) {
                    numberOfSafeSquares++;
                }
            }
        }
        return numberOfSafeSquares;
    }

    public int getNumberOfFlags(){
        int numberOfFlags = 0;
        for (int row = 0; row < board.getRowsAndCols(); row++) {
            for (int col = 0; col < board.getRowsAndCols(); col++) {
                if(board.getSquaresList()[row][col].isFlagged()) {
                    numberOfFlags++;
                }
            }
        }
        return numberOfFlags;
    }


    public GameStatus getGameStatus() {
        return gameStatus;
    }

    public void setGameStatus(GameStatus gameStatus) {
        this.gameStatus = gameStatus;
    }
}
