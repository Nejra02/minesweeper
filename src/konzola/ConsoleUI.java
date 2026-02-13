package konzola;

import java.util.Scanner;
import logika.*;

/**
 * Klasa koja predstavlja konzolni korisnički interfejs igre.
 * Omogućava igranje igre putem tekstualnog unosa i ispisa u konzoli.
 */

public class ConsoleUI {

    private Game game;
    private Scanner scanner = new Scanner(System.in);

    /**
     * Pokreće konzolnu verziju igre.
     * Obrađuje korisničke komande unesene putem konzole i izvršava odgovarajuće poteze u igri.
     */
    public void start() {
        System.out.println("MINESWEEPER (KONZOLA)");

        game = new Game(9, 9, 10);

        while (true) {
            printBoard();
            System.out.println("Preostale mine: " + game.getRemainingMines());
            
            if (game.getState() == GameState.RUNNING) {
                System.out.println("Komanda: o r c (open) | f r c (flag) | c r c (chord) | r (restart) | q (quit)");
            } else {
                System.out.println("KRAJ IGRE: " + game.getState());
                System.out.println("Unesite 'r' za novu igru ili 'q' za izlaz.");
            }

            String cmd = scanner.next();

            if (cmd.equalsIgnoreCase("q")) {
                System.out.println("Izlaz.");
                return;
            }

            if (cmd.equalsIgnoreCase("r")) {
                game.reset(9, 9, 10);
                continue;
            }

            if (game.getState() != GameState.RUNNING) {
                System.out.println("Igra nije aktivna.");
                continue;
            }

            try {
                int r = scanner.nextInt();
                int c = scanner.nextInt();

                if (!game.getBoard().inBounds(r, c)) {
                    System.out.println("Koordinate van ploče!");
                    continue;
                }

                if (cmd.equalsIgnoreCase("o")) {
                    game.openCell(r, c);

                } else if (cmd.equalsIgnoreCase("f")) {
                    game.toggleFlag(r, c);

                } else if (cmd.equalsIgnoreCase("c")) {
                    game.chordOpen(r, c);

                } else {
                    System.out.println("Nepoznata komanda.");
                }

            } catch (Exception e) {
                System.out.println("Pogrešan unos!");
                scanner.nextLine(); // očisti buffer
            }
        }
    }

    /**
     * Ispisuje trenutno stanje ploče u konzoli.
     */
    private void printBoard() {
        Board board = game.getBoard();

        System.out.print("   ");
        for (int c = 0; c < board.getCols(); c++) {
            System.out.print(c + " ");
        }
        System.out.println();

        for (int r = 0; r < board.getRows(); r++) {
            System.out.print(r + " | ");
            for (int c = 0; c < board.getCols(); c++) {
                Cell cell = board.getCell(r, c);

                if (cell.isOpened()) {
                    if (cell.isMine()) {
                        System.out.print("* ");
                    } else {
                        System.out.print(cell.getAdjacentMines() + " ");
                    }
                } else if (cell.isFlagged()) {
                    System.out.print("F ");
                } else {
                    System.out.print("# ");
                }
            }
            System.out.println();
        }
    }
}
