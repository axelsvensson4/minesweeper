package se.minesweeper.controller;

import se.minesweeper.model.Game;
import se.minesweeper.view.GameView;

public class GameController {
    private Game game;

    public GameController(Game game) {
        this.game = game;
    }

    public void handleClick(int row, int col, Boolean leftClick) {
        System.out.printf("Row: %s | Col: %s | Mus: %s \n", row, col, leftClick ? "Vänster": "Höger");

        if (leftClick) {
            revealSquare(row, col);
        } else {
            toogleFlag(row, col);
        }
    }

    public void revealSquare(int row, int col) {
        this.game.getBoard().reveal(row, col);
    }


    public void toogleFlag(int row, int col) {
        this.game.getBoard().getSquaresList()[row][col].toogleFlag();

    }

}
