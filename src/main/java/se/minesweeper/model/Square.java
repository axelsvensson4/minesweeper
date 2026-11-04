package se.minesweeper.model;

public class Square {
    private boolean mine;
    private boolean flag;
    private boolean isOpen;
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

    public boolean hasFlag(){
        return !flag;
    }

    public boolean isOpen() {
        return isOpen;
    }

    public void setOpen(boolean open) {
        isOpen = open;
    }

    public int getNumberOfNearbyMines() {
        return numberOfNearbyMines;
    }

    public void setNumberOfNearbyMines(int numberOfNearbyMines) {
        this.numberOfNearbyMines = numberOfNearbyMines;
    }
}
