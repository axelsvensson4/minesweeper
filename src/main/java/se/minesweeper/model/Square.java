package se.minesweeper.model;

public class Square {

    private int row;
    private int col;
    private boolean mine;
    private boolean flag;
    private boolean revealed;
    private int numberOfNearbyMines;

    public boolean hasMine() {
        return mine;
    }

    public void addMine(){
        this.mine = true;
    }

    public void toogleFlag() {
        this.flag = !this.flag;
    }

    public boolean isFlagged(){
        return !flag;
    }

    public boolean isRevealed() {
        return this.revealed;
    }

    public void setRevealed() {
        this.revealed = true;
    }

    public int getNumberOfNearbyMines() {
        return numberOfNearbyMines;
    }



    public void setNumberOfNearbyMines(int numberOfNearbyMines) {
        this.numberOfNearbyMines = numberOfNearbyMines;
    }
}
