package logika;

/**
 * Klasa koja predstavlja jedno polje na ploči i sadrži informacije o stanju tog polja.
 */

public class Cell {
    private boolean mine;
    private boolean opened;
    private boolean flagged;
    private int adjacentMines;

    public boolean isMine() {
        return mine;
    }

    public void setMine(boolean mine) {
        this.mine = mine;
    }

    public boolean isOpened() {
        return opened;
    }

    public void setOpened(boolean opened) {
        this.opened = opened;
    }

    public boolean isFlagged() {
        return flagged;
    }

    /**
     * Postavlja ili uklanja zastavicu sa polja.
     */
    public void toggleFlag() {
        this.flagged = !this.flagged;
    }

    public int getAdjacentMines() {
        return adjacentMines;
    }

    public void setAdjacentMines(int adjacentMines) {
        this.adjacentMines = adjacentMines;
    }
}
