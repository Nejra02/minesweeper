package gui;

import javax.swing.SwingUtilities;

/**
 * Klasa koja služi za pokretanje igre putem grafičkog korisničkog interfejsa.
 */

public class GuiMain {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new MinesweeperFrame();
        });
    }
}
