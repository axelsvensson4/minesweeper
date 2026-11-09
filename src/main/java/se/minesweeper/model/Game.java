package se.minesweeper.model;

import se.minesweeper.enums.GameStatus;

public class Game {
    private Board board;
    private GameStatus gameStatus;

    public Game(int rowAndCols) {
        startGame(rowAndCols);
    }

    public Board getBoard() {
        return board;
    }

    public void startGame(int rowsAndCols) {
        int numberOfMines = switch (rowsAndCols) {
            case 6 -> 5;
            case 9 -> 10;
            case 12 -> 16;
            default -> 8;
        };

        this.board = new Board(rowsAndCols, numberOfMines);
        this.gameStatus = GameStatus.NEW_GAME;
    }

    public void revealSquare(int row, int col) {
        Square square = board.getSquare(row, col);

        if (isGameOver() || square.isFlagged()) {
            return;
        }

        if (gameStatus.equals(GameStatus.NEW_GAME)) {
            board.initializeBoard(row, col);
            setGameStatus(GameStatus.ACTIVE);
        }

        boolean squareRevealed = board.reveal(row, col);

        if (squareRevealed && square.hasMine()) {
            setGameStatus(GameStatus.LOST);
        }
        checkGameStatus();
    }


    public void toggleFlag(int row, int col) {
        if (isGameOver()) {
            return;
        }

        board.toggleFlag(row, col);
    }

    public boolean isGameOver() {
        return gameStatus.equals(GameStatus.LOST) || gameStatus.equals(GameStatus.WIN);

    }

    public void checkGameStatus(){

        if (getRemainingSafeSquares() == 0 && !isGameOver()) {
            this.gameStatus = GameStatus.WIN;
        }

        System.out.println("Säkra rutor kvar: " + getRemainingSafeSquares());
    }

    public int getRemainingSafeSquares() {
        return board.getRemainingSafeSquares();
    }

    public int getNumberOfFlags(){
        return board.getNumberOfFlags();
    }


    public GameStatus getGameStatus() {
        return gameStatus;
    }

    public void setGameStatus(GameStatus gameStatus) {
        this.gameStatus = gameStatus;
    }
}
