package logika;

import java.util.Random;

/**
 * Klasa koja predstavlja model ploče igre.
 * Zadužena je za strukturu i stanje svih polja na ploči.
 */
public class Board {
    private int rows;
    private int cols;
    private int mines;
    private Cell[][] grid;

    public Board(int rows, int cols, int mines) {
        this.rows = rows;
        this.cols = cols;
        this.mines = mines;
        initEmptyBoard();
    }

    private void initEmptyBoard() {
        grid = new Cell[rows][cols];
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                grid[r][c] = new Cell();
            }
        }
    }

    public Cell getCell(int r, int c) {
        return grid[r][c];
    }

    public boolean inBounds(int r, int c) {
        return r >= 0 && r < rows && c >= 0 && c < cols;
    }

    public int getRows() {
        return rows;
    }

    public int getCols() {
        return cols;
    }
    
    public int getMines() {
        return mines;
    }

    /**
     * Nasumično postavlja mine na ploču uz garanciju da prvo kliknuto polje ne sadrži minu.
     * Nakon postavljanja mina izračunava broj susjednih mina za svako polje.
     *
     * @param safeRow red prvog kliknutog polja
     * @param safeCol kolona prvog kliknutog polja
     */
    public void placeMinesSafe(int safeRow, int safeCol) {
        Random rand = new Random();
        int placed = 0;

        while (placed < mines) {
            int r = rand.nextInt(rows);
            int c = rand.nextInt(cols);

            // ne stavljaj minu na polje gdje je vec mina
            if (grid[r][c].isMine()) continue;
            // ne stavljaj minu na prvo kliknuto polje
            if (r == safeRow && c == safeCol) continue;

            grid[r][c].setMine(true);
            placed++;
        }

        calculateAdjacentMines();
    }
    
    /**
     * Računa broj susjednih mina za svako polje na ploči i upisuje taj broj u odgovarajuće polje.
     */
    private void calculateAdjacentMines() {
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
            	// ako je mina ne moramo brojati susjede
                if (grid[r][c].isMine()) continue;

                int count = 0;
                // idi -1 +1 od trenutnih koordinata polja i broj susjede
                for (int dr = -1; dr <= 1; dr++) {
                    for (int dc = -1; dc <= 1; dc++) {
                        if (dr == 0 && dc == 0) continue;
                        int nr = r + dr;
                        int nc = c + dc;
                        if (inBounds(nr, nc) && grid[nr][nc].isMine()) {
                            count++;
                        }
                    }
                }
                grid[r][c].setAdjacentMines(count);
            }
        }
    }

}
