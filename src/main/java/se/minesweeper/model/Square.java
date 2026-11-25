package se.minesweeper.model;

public class Square {

    private boolean mine;
    private boolean flag;
    private boolean revealed;
    private int numberOfNearbyMines;

    public boolean hasMine() {
        return mine;
    }

    protected void placeMine(){
        this.mine = true;
    }

    protected void toggleFlag() {
        if (this.revealed) {
            return;
        }
        this.flag = !this.flag;
    }

    public boolean isFlagged() {
        return flag;
    }

    public boolean isRevealed() {
        return this.revealed;
    }

    protected boolean reveal() {
        if (this.isFlagged() || this.isRevealed()) {
            return false;
        }
        this.revealed = true;
        return true;
    }

    public int getNumberOfNearbyMines() {
        return numberOfNearbyMines;
    }


    protected void setNumberOfNearbyMines(int numberOfNearbyMines) {

        if (numberOfNearbyMines > 8 || numberOfNearbyMines < 0) {
            throw new IllegalArgumentException("The value needs to be between 0-8.");
        }

        if (this.hasMine()) {
            return;
        }

        this.numberOfNearbyMines = numberOfNearbyMines;
    }
}
