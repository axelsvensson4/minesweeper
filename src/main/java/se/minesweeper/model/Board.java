package se.minesweeper.model;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Board {
    private Square [][] squaresList;
    private int rowsAndCols;
    private int numberOfMines;

    protected Board(int rowsAndCols, int numberOfMines) {
        this.rowsAndCols = rowsAndCols;
        this.squaresList = new Square[rowsAndCols][rowsAndCols];
        this.numberOfMines = numberOfMines;

        createSquareList();
    }

    public Square [][] getSquaresList(){
        return squaresList;
    }

    public void createSquareList() {
        for (int row = 0; row < this.rowsAndCols; row++) {
            for (int col = 0; col < this.rowsAndCols; col++) {
                squaresList[row][col] = new Square();
            }
        }
    }

    public int getRowsAndCols() {
        return rowsAndCols;
    }

    public void setRowsAndCols(int rowsAndCols){
        this.rowsAndCols = rowsAndCols;
    }


    public int getNumberOfMines() {
        return numberOfMines;
    }

    /* Funktioner från uppgfiten */

    public void placeMines(int row, int col) {

        if (this.numberOfMines > (this.rowsAndCols*this.rowsAndCols)) {
            throw new IllegalArgumentException("Du kan inte placera mer minor än fältet.");
        }

        Random random = new Random();

        for (int i = 0; i < this.numberOfMines;) {
            int tempRow = random.nextInt(0, this.rowsAndCols);
            int tempCol = random.nextInt(0, this.rowsAndCols);


            if (!squaresList[tempRow][tempCol].hasMine() && !(tempCol == col && tempRow == row)) {
                squaresList[tempRow][tempCol].addMine();
                i++;
            }
        }
    }

    private List<Square> getAdjacentSquares(int row, int col) {

        if (row < 0 || row > rowsAndCols || col < 0 || col > rowsAndCols ) {
            throw new ArrayIndexOutOfBoundsException();
        }

        List<Square> listOfAdjacentSquares = new ArrayList<>();

        for (int i = -1; i <= 1; i++) {
            for (int j = -1; j <= 1; j++) {
                if ((row+i >= 0 && row+i < rowsAndCols) && (col+j >= 0 && col+j < rowsAndCols)) {
                    if (i != 0 || j != 0) {
                        listOfAdjacentSquares.add(squaresList[row+i][col+j]);
                    }
                }
            }
        }
        return listOfAdjacentSquares;
    }

    private List<Position> getAdjacentPositions(int row, int col) {

        if (row < 0 || row > rowsAndCols || col < 0 || col > rowsAndCols ) {
            throw new ArrayIndexOutOfBoundsException();
        }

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

    public void calculateNearbyMines(int row, int col) {

        int numberOfMines = 0;
        for (Square square : getAdjacentSquares(row, col)) {
            if (square.hasMine()) {
                numberOfMines++;
            }
        }
        System.out.println("Row: " + row +
                " Col: " + col +
                " Mines: " + numberOfMines);
        squaresList[row][col].setNumberOfNearbyMines(numberOfMines);
    }

    public void reveal(int row, int col) {
        Square square = squaresList[row][col];
        if (square.isRevealed() || square.isFlagged()) {
            return;
        }
        square.setRevealed();
        if (square.getNumberOfNearbyMines() == 0) {
            List<Position> adjacentPositions =
                    getAdjacentPositions(row, col);
            for (Position position : adjacentPositions) {
                reveal(position.row(), position.col());
            }
        }
    }
}
