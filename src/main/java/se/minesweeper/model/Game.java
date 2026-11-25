package se.minesweeper.model;

import se.minesweeper.enums.GameStatus;

public class Game {
    private Board board;
    private GameStatus gameStatus;
    private long startTime;
    private long endTime;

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
            default -> throw new IllegalArgumentException("Unsupported board size.");
        };

        this.board = new Board(rowsAndCols, numberOfMines);
        this.gameStatus = GameStatus.NEW_GAME;
        this.startTime = 0;
        this.endTime = 0;
    }

    public void revealSquare(int row, int col) {
        Square square = board.getSquare(row, col);

        if (isGameOver() || square.isFlagged()) {
            return;
        }

        if (gameStatus == GameStatus.NEW_GAME) {
            board.initializeBoard(row, col);
            setGameStatus(GameStatus.ACTIVE);
            startTime = System.nanoTime();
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
        return gameStatus == GameStatus.LOST || gameStatus == GameStatus.WIN;

    }

    private void checkGameStatus(){

        if (getRemainingSafeSquares() == 0 && !isGameOver()) {
            setGameStatus(GameStatus.WIN);
        }

    }

    private void setGameStatus(GameStatus newStatus) {

        if (this.gameStatus == GameStatus.ACTIVE && (newStatus == GameStatus.LOST || newStatus == GameStatus.WIN)) {
            this.endTime = System.nanoTime();
        }

        this.gameStatus = newStatus;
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


    public long getGameTime() {

        if (gameStatus == GameStatus.NEW_GAME) {
            return 0;
        } else if (isGameOver()) {
            return (endTime-startTime) / 1_000_000_000;
        }

        return (System.nanoTime() - this.startTime) / 1_000_000_000;

    }
}

