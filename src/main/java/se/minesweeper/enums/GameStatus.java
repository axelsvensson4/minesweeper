package se.minesweeper.enums;

public enum GameStatus {
    NEW_GAME ("New Game"),
    ACTIVE ("Active"),
    LOST ("Game Over"),
    WIN ("Win");

    private final String displayName;

    GameStatus(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return this.displayName;
    }
}
