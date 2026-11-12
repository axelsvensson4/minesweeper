package se.minesweeper.model;

public class Square {

    private boolean mine;
    private boolean flag;
    private boolean revealed;
    private int numberOfNearbyMines;

    public boolean hasMine() {
        return mine;
    }

    public void placeMine(){
        this.mine = true;
    }

    public void toggleFlag() {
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

    public boolean reveal() {
        if (this.isFlagged() || this.isRevealed()) {
            return false;
        }
        this.revealed = true;
        return true;
    }

    public int getNumberOfNearbyMines() {
        return numberOfNearbyMines;
    }


    public void setNumberOfNearbyMines(int numberOfNearbyMines) {

        if (numberOfNearbyMines > 8 || numberOfNearbyMines < 0) {
            throw new IllegalArgumentException("Värdet måste vara mellan 0-8");
        }
        this.numberOfNearbyMines = numberOfNearbyMines;
    }
}
