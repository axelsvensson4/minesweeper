package se.minesweeper.model;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Board {
    private Square [][] squaresList;
    private int rows;
    private int cols;
    private int numberOfMines;

    protected Board(int rows, int cols, int numberOfMines) {
        this.rows = rows;
        this.cols = cols;
        this.squaresList = new Square[rows][cols];
        this.numberOfMines = numberOfMines;

        createSqauresList();
    }

    public Square [][] getSquaresList(){
        return squaresList;
    }

    private void createSqauresList(){
        for (int row = 0; row < this.rows; row++) {
            for (int col = 0; col < this.cols; col++) {
                squaresList[row][col] = new Square();
            }
        }
    }

    public int getRows() {
        return rows;
    }

    public int getCols() {
        return cols;
    }

    public int getNumberOfMines() {
        return numberOfMines;
    }

    /* Funktioner från uppgfiten */

    public void placeMines(int row, int col) {

        if (this.numberOfMines > (this.rows*this.cols)) {
            throw new IllegalArgumentException("Du kan inte placera mer minor än fältet.");
        }

        Random random = new Random();

        for (int i = 0; i < this.numberOfMines;) {
            int tempRow = random.nextInt(0, this.rows);
            int tempCol = random.nextInt(0, this.cols);


            if (!squaresList[tempRow][tempCol].hasMine() && !(tempCol == col && tempRow == row)) {
                squaresList[tempRow][tempCol].addMine();
                i++;
            }
        }
    }

    private List<Square> getAdjacentSquares(int row, int col) {

        if (row < 0 || row > rows || col < 0 || col > cols ) {
            throw new ArrayIndexOutOfBoundsException();
        }

        List<Square> listOfAdjacentSquares = new ArrayList<>();

        for (int i = -1; i <= 1; i++) {
            for (int j = -1; j <= 1; j++) {
                if ((row+i >= 0 && row+i < rows) && (col+j >= 0 && col+j < cols)) {
                    if (i != 0 || j != 0) {
                        listOfAdjacentSquares.add(squaresList[row+i][col+j]);
                    }
                }
            }
        }
        return listOfAdjacentSquares;
    }

    private List<Position> getAdjacentPositions(int row, int col) {

        if (row < 0 || row > rows || col < 0 || col > cols ) {
            throw new ArrayIndexOutOfBoundsException();
        }

        List<Position> listOfAdjacentPositions = new ArrayList<>();

        for (int i = -1; i <= 1; i++) {
            for (int j = -1; j <= 1; j++) {
                if ((row+i >= 0 && row+i < rows) && (col+j >= 0 && col+j < cols)) {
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
