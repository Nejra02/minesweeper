package logika;

/**
 * Centralna klasa logike igre.
 * Zadužena je za upravljanje tokom igre i primjenu pravila.
 * Povezuje ploču igre sa korisničkim interfejsima.
 * Predstavlja jedinu tačku komunikacije sa logikom igre.
 */

public class Game {

    private Board board;
    private GameState state;
    private boolean firstMove;
    private int flagsPlaced;

    public Game(int rows, int cols, int mines) {
        reset(rows, cols, mines);
    }
    
    /**
     * Inicijalizuje novu igru sa zadanim dimenzijama ploče i brojem mina.
     * Postavlja početno stanje igre, resetuje ploču i brojače.
     *
     * @param rows broj redova ploče
     * @param cols broj kolona ploče
     * @param mines ukupan broj mina
     * @throws IllegalArgumentException ako parametri nisu u dozvoljenom rasponu
     */

    public void reset(int rows, int cols, int mines) {
    	// validacija ulaznih parametara iako su postavljeni fiksno
    	if (rows < 5 || rows > 50) {
            throw new IllegalArgumentException(
                "Broj redova R mora biti u rasponu 5–50."
            );
        }
    	if (cols < 5 || cols > 50) {
            throw new IllegalArgumentException(
                "Broj kolona C mora biti u rasponu 5–50."
            );
        }
    	if (mines < Math.min(rows, cols)) {
            throw new IllegalArgumentException(
                "Broj mina B mora biti veci ili jednak min(R, C)."
            );
        }
    	if (mines > (rows * cols * 8) / 10) {
            throw new IllegalArgumentException(
                "Broj mina B ne smije prelaziti 80% ukupnog broja polja."
            );
        }
        board = new Board(rows, cols, mines);
        state = GameState.RUNNING;
        firstMove = true;
        flagsPlaced = 0;
    }

    public GameState getState() {
        return state;
    }

    public Board getBoard() {
        return board;
    }
    
    /**
     * Otvara polje na zadanim koordinatama.
     * Osigurava da prvo otvoreno polje ne sadrži minu.
     * Ako polje nema susjednih mina, vrši rekurzivno otvaranje susjednih polja (flood fill).
     *
     * @param r indeks reda polja
     * @param c indeks kolone polja
     */

    public void openCell(int r, int c) {
        if (state != GameState.RUNNING) return;

        Cell cell = board.getCell(r, c);

        if (cell.isOpened() || cell.isFlagged()) return;

        if (firstMove) {
            board.placeMinesSafe(r, c);
            firstMove = false;
        }

        cell.setOpened(true);

        if (cell.isMine()) {
            state = GameState.LOSE;
            return;
        }

        if (cell.getAdjacentMines() == 0) {
            floodFill(r, c);
        }

        checkWin();
    }
    
    /**
     * Rekurzivno otvara susjedna polja počevši od zadatog polja.
     * Poziva se kada otvoreno polje nema susjednih mina.
     * 
     * @param r indeks reda polja
     * @param c indeks kolone polja
     */

    private void floodFill(int r, int c) {
        for (int dr = -1; dr <= 1; dr++) {
            for (int dc = -1; dc <= 1; dc++) {
                int nr = r + dr;
                int nc = c + dc;
                
                if (!board.inBounds(nr, nc)) continue;

                Cell neighbour = board.getCell(nr, nc);
                if (neighbour.isMine()) continue;
                if (neighbour.isOpened() || neighbour.isFlagged()) continue;

                neighbour.setOpened(true);
                // rekurzivno pozovi susjede od susjeda
                if (neighbour.getAdjacentMines() == 0) {
                    floodFill(nr, nc);
                }
            }
        }
    }
    
    private void checkWin() {
        for (int r = 0; r < board.getRows(); r++) {
            for (int c = 0; c < board.getCols(); c++) {
                Cell cell = board.getCell(r, c);
                if (!cell.isMine() && !cell.isOpened()) {
                    return;
                }
            }
        }
        state = GameState.WIN;
    }
    
    /**
     * Postavlja ili uklanja zastavicu sa odabranog polja.
     * Zastavica se može postaviti samo ako polje nije otvoreno i ako je igra u toku.
     *
     * @param r indeks reda polja
     * @param c indeks kolone polja
     */


    public void toggleFlag(int r, int c) {
        if (state != GameState.RUNNING) return;

        Cell cell = board.getCell(r, c);

        if (cell.isOpened()) return;

        cell.toggleFlag();

        if (cell.isFlagged()) {
            flagsPlaced++;
        } else {
            flagsPlaced--;
        }
    }

    public int getRemainingMines() {
        return board.getMines() - flagsPlaced;
    }
    
    /**
     * Implementira chord (both-click) funkcionalnost.
     * Ako je polje otvoreno i broj postavljenih zastavica u njegovom
     * susjedstvu odgovara broju susjednih mina, automatski otvara
     * sva preostala susjedna polja.
     *
     * @param r indeks reda polja
     * @param c indeks kolone polja
     */


    public void chordOpen(int r, int c) {
        Cell cell = board.getCell(r, c);

        if (!cell.isOpened()) return;
        if (cell.getAdjacentMines() <= 0) return;

        int flags = 0;

        for (int dr = -1; dr <= 1; dr++) {
            for (int dc = -1; dc <= 1; dc++) {
                int nr = r + dr;
                int nc = c + dc;

                if (!board.inBounds(nr, nc)) continue;

                if (board.getCell(nr, nc).isFlagged()) {
                    flags++;
                }
            }
        }

        if (flags == cell.getAdjacentMines()) {
            for (int dr = -1; dr <= 1; dr++) {
                for (int dc = -1; dc <= 1; dc++) {
                    int nr = r + dr;
                    int nc = c + dc;

                    if (!board.inBounds(nr, nc)) continue;

                    openCell(nr, nc);
                }
            }
        }
    }



}
