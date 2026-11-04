package se.minesweeper.model;

import java.util.List;

public class Board {

    private Square [][] squaresList;
    private int rows;
    private int cols;

    public Board(int rows, int cols) {
        this.rows = rows;
        this.cols = cols;
        this.squaresList = new Square[rows][cols];

        for (int i = 0; i < this.rows; i++) {
            for (int j = 0; j < this.cols; j++) {
                squaresList[i][j] = new Square();
            }
        }
    }

    public Square [][] getSquaresList(){
        return squaresList;
    }

    public int getRows() {
        return rows;
    }

    public int getCols() {
        return cols;
    }
    
}
