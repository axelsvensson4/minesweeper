package se.minesweeper.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Board {
    private final Square [][] squares;
    private final int rowsAndCols;
    private final int numberOfMines;
    private boolean initialized;

    protected Board(int rowsAndCols, int numberOfMines) {

        if (rowsAndCols < 2) {
            throw new IllegalArgumentException("The grid needs to contain at least a 2x2 grid");
        }
        if (numberOfMines <= 0 || numberOfMines > (rowsAndCols*rowsAndCols)-1) {
            throw new IllegalArgumentException("The grid can not contain zero or a negative number of mines, or more mines that squares in the grid minus one.");
        }

        this.rowsAndCols = rowsAndCols;
        this.squares = new Square[rowsAndCols][rowsAndCols];
        this.numberOfMines = numberOfMines;
        this.initialized = false;

        createSquareList();
    }

    public Square getSquare(int row, int col){
        if (!isCoordinatesValid(row, col)) {
            throw new IllegalArgumentException("Invalid coordinates");
        }

        return squares[row][col];
    }

    private void createSquareList() {
        for (int row = 0; row < this.rowsAndCols; row++) {
            for (int col = 0; col < this.rowsAndCols; col++) {
                squares[row][col] = new Square();
            }
        }
    }

    public int getRowsAndCols() {
        return rowsAndCols;
    }


    public int getNumberOfMines() {
        return numberOfMines;
    }

    public void toggleFlag(int row, int col) {
        Square square = getSquare(row, col);
        square.toggleFlag();
    }

    private void placeMines(int row, int col) {
        Random random = new Random();

        for (int i = 0; i < this.numberOfMines;) {
            int tempRow = random.nextInt(0, this.rowsAndCols);
            int tempCol = random.nextInt(0, this.rowsAndCols);


            if (!squares[tempRow][tempCol].hasMine() && !(tempCol == col && tempRow == row)) {
                squares[tempRow][tempCol].placeMine();
                i++;
            }
        }
    }

    private List<Square> getAdjacentSquares(int row, int col) {
        List<Square> listOfAdjacentSquares = new ArrayList<>();

        for (Position position : getAdjacentPositions(row, col)) {
            listOfAdjacentSquares.add(getSquare(position.row(), position.col()));
        }
        return listOfAdjacentSquares;
    }

    private List<Position> getAdjacentPositions(int row, int col) {
        List<Position> listOfAdjacentPositions = new ArrayList<>();

        for (int i = -1; i <= 1; i++) {
            for (int j = -1; j <= 1; j++) {
                if ((row+i >= 0 && row+i < rowsAndCols) && (col+j >= 0 && col+j < rowsAndCols)) {
                    if (i != 0 || j != 0) {
                        listOfAdjacentPositions.add(new Position(row+i, col+j));
                    }
                }
            }
        }
        return listOfAdjacentPositions;
    }

    public void initializeBoard(int row, int col) {

        if (!isCoordinatesValid(row, col)) {
            throw new IllegalArgumentException("Row and col can not be negative or outside the board.");
        }

        if (!initialized) {
            placeMines(row, col);
            for (int i = 0; i < getRowsAndCols(); i++) {
                for (int j = 0; j < getRowsAndCols(); j++) {
                    calculateNearbyMines(i, j);
                }
            }
            this.initialized = true;
        }
    }

    private void calculateNearbyMines(int row, int col) {
        int numberOfMines = 0;
        for (Square square : getAdjacentSquares(row, col)) {
            if (square.hasMine()) {
                numberOfMines++;
            }
        }
        squares[row][col].setNumberOfNearbyMines(numberOfMines);
    }

    public boolean reveal(int row, int col) {

        if (!initialized) {
            return false;
        }

        Square square = getSquare(row, col);

        if (!square.reveal()) {
            return false;
        }

        if (square.getNumberOfNearbyMines() == 0 && !square.hasMine()) {
            List<Position> adjacentPositions =
                    getAdjacentPositions(row, col);
            for (Position position : adjacentPositions) {
                reveal(position.row(), position.col());
            }
        }
        return true;
    }

    public int getNumberOfFlags(){
        int numberOfFlags = 0;
        for (int row = 0; row < getRowsAndCols(); row++) {
            for (int col = 0; col < getRowsAndCols(); col++) {
                if(getSquare(row, col).isFlagged()) {
                    numberOfFlags++;
                }
            }
        }
        return numberOfFlags;
    }

    public int getRemainingSafeSquares() {
        int numberOfSafeSquares = 0;
        for (int row = 0; row < getRowsAndCols(); row++) {
            for (int col = 0; col < getRowsAndCols(); col++) {
                if(!getSquare(row, col).isRevealed() && !getSquare(row, col).hasMine()) {
                    numberOfSafeSquares++;
                }
            }
        }
        return numberOfSafeSquares;
    }

    private boolean isCoordinatesValid(int row, int col) {
        return (row >= 0 && row < rowsAndCols) && (col >= 0 && col < rowsAndCols);
    }
}
