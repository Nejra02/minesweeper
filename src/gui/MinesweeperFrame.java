package gui;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;

import logika.Board;
import logika.Cell;
import logika.Game;
import logika.GameState;

/**
 * Klasa koja predstavlja grafički korisnički interfejs igre.
 * Realizovana pomoću Swing biblioteke.
 * Omogućava interakciju korisnika sa igrom kroz prikaz ploče, dugmad i oznake.
 */

public class MinesweeperFrame extends JFrame {

    private Game game;
    private JButton[][] buttons;
    private JPanel boardPanel;
    private JLabel minesLabel;
    private JLabel counterLabel;
    // timer
    private JLabel timerLabel;
    private javax.swing.Timer timer;
    private int secondsElapsed;


    private static final int ROWS = 9;
    private static final int COLS = 9;
    private static final int MINES = 10;
    
    // paleta boja
    private static final Color BG_COLOR = Color.decode("#F6CF71"); // pozadina
    private static final Color CELL_BORDER = Color.decode("#F89C74"); // resetke
    private static final Color BUTTON_COLOR = Color.decode("#F89C74"); // dugme za nova igra
    private static final Color CELL_FLAGGED = Color.decode("#B3B3B3"); // siva za flag
    private static final Color CELL_CLOSED = Color.decode("#E4E4E4");
    private static final Color CELL_OPEN = new Color(245, 245, 245); // otvoreno polje
    private static final Color MINE_COLOR = Color.decode("#7A7A7A"); // boja M slova



    public MinesweeperFrame() {
        setTitle("Minesweeper");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        getContentPane().setBackground(BG_COLOR);


        game = new Game(ROWS, COLS, MINES);

        minesLabel = new JLabel("Minesweeper");
        minesLabel.setFont(new Font("Monospaced", Font.BOLD, 18));
        counterLabel = new JLabel();
        counterLabel.setFont(new Font("Monospaced", Font.PLAIN, 13));
        counterLabel.setForeground(Color.BLACK);
        timerLabel = new JLabel("Vrijeme: 0 s");
        timerLabel.setFont(new Font("Monospaced", Font.PLAIN, 13));
        timerLabel.setForeground(Color.BLACK);


        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setBackground(BG_COLOR);
        topPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        JPanel titlePanel = new JPanel();
        titlePanel.setLayout(new GridLayout(3, 1));
        titlePanel.setBackground(BG_COLOR);

        titlePanel.add(minesLabel);
        titlePanel.add(counterLabel);
        titlePanel.add(timerLabel);


        topPanel.add(titlePanel, BorderLayout.WEST);


        JButton restartBtn = new JButton("Nova igra");
        restartBtn.setFont(new Font("Monospaced", Font.PLAIN, 13));
        restartBtn.setBackground(BUTTON_COLOR);
        restartBtn.setForeground(Color.BLACK);

        restartBtn.setOpaque(true);
        restartBtn.setContentAreaFilled(true);
        restartBtn.setFocusPainted(false);

        restartBtn.setUI(new javax.swing.plaf.basic.BasicButtonUI());
        restartBtn.setRolloverEnabled(false);
        restartBtn.setPressedIcon(null);

        restartBtn.setBorder(
        	    BorderFactory.createCompoundBorder(
        	        BorderFactory.createLineBorder(CELL_BORDER, 1),     // vanjski border
        	        BorderFactory.createEmptyBorder(8, 18, 8, 18)       // UNUTRAŠNJI PADDING
        	    )
        	);


        restartBtn.addActionListener(e -> {
        	timer.stop();
        	secondsElapsed = 0;
        	timerLabel.setText("Vrijeme: 0 s");
            game.reset(ROWS, COLS, MINES);
            updateBoard();
        });

        topPanel.add(restartBtn, BorderLayout.EAST);

        add(topPanel, BorderLayout.NORTH);

        boardPanel = new JPanel(new GridLayout(ROWS, COLS));
        buttons = new JButton[ROWS][COLS];
        initButtons();
        secondsElapsed = 0;

        timer = new javax.swing.Timer(1000, e -> {
            secondsElapsed++;
            timerLabel.setText("Vrijeme: " + secondsElapsed + " s");
        });

        JPanel boardWrapper = new JPanel(new BorderLayout());
        boardWrapper.setBackground(BG_COLOR);
        boardWrapper.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        boardWrapper.add(boardPanel, BorderLayout.CENTER);

        add(boardWrapper, BorderLayout.CENTER);


        pack();
        setLocationRelativeTo(null);
        setVisible(true);
        updateCounter();
    }

    /**
     * Inicijalizuje dugmad koja predstavljaju polja na ploči
     * Registruje MouseListener za obradu korisničkih akcija.
     */
    private void initButtons() {
        for (int r = 0; r < ROWS; r++) {
            for (int c = 0; c < COLS; c++) {
                JButton btn = new JButton();
                btn.setPreferredSize(new Dimension(40, 40));
                btn.setFont(new Font("Arial", Font.BOLD, 14));
                btn.setOpaque(true);
                btn.setFocusPainted(false);
                btn.setContentAreaFilled(true);


                final int row = r;
                final int col = c;

                btn.addMouseListener(new MouseAdapter() {
                    @Override
                    public void mousePressed(MouseEvent e) {
                    	if (game.getState() != GameState.RUNNING) {
                    	    return;
                    	}

                    	Cell cell = game.getBoard().getCell(row, col);

                    	if (cell.isOpened()) {
                    	    if (SwingUtilities.isLeftMouseButton(e)) {
                    	        game.chordOpen(row, col);
                    	        updateBoard();
                    	    }
                    	    return;
                    	}
       
                        if (SwingUtilities.isLeftMouseButton(e)) {
                        	if (game.getState() == GameState.RUNNING && !timer.isRunning()) {
                        	    timer.start();
                        	}
                            game.openCell(row, col);
                        } else if (SwingUtilities.isRightMouseButton(e)) {
                            game.toggleFlag(row, col);
                        }
                        updateBoard();
                    }
                });
                btn.setText("");
                btn.setBackground(CELL_CLOSED);
                btn.setBorder(BorderFactory.createLineBorder(CELL_BORDER, 1));
                btn.setForeground(Color.BLACK);
                buttons[r][c] = btn;
                boardPanel.add(btn);
            }
        }
    }
    
    /**
     * Ažurira grafički prikaz ploče na osnovu trenutnog stanja igre
     * Provjerava da li je igra završena pobjedom ili porazom.
     */
    private void updateBoard() {
        Board board = game.getBoard();

        for (int r = 0; r < board.getRows(); r++) {
            for (int c = 0; c < board.getCols(); c++) {
                Cell cell = board.getCell(r, c);
                JButton btn = buttons[r][c];

                if (cell.isOpened()) {
                    btn.setEnabled(true);
                    btn.setOpaque(true);
                    btn.setBackground(Color.WHITE);
                    btn.setBorder(BorderFactory.createLineBorder(CELL_BORDER, 1));

                    if (cell.isMine()) {
                        btn.setText("M");
                        btn.setForeground(MINE_COLOR);
                    } else {
                        int n = cell.getAdjacentMines();
                        btn.setText(n == 0 ? "" : String.valueOf(n));
                        btn.setForeground(numberColor(n));
                    }

                } else if (cell.isFlagged()) {
                	btn.setText("F");
                	btn.setForeground(Color.BLACK);
                	btn.setBackground(CELL_FLAGGED);
                	btn.setBorder(BorderFactory.createLineBorder(CELL_BORDER, 1));

                } else {
                	btn.setText("");
                	btn.setOpaque(true);
                	btn.setEnabled(true);
                	btn.setBackground(CELL_CLOSED);
                	btn.setBorder(BorderFactory.createLineBorder(CELL_BORDER, 1));
                }

            }
        }



        if (game.getState() == GameState.WIN) {
        	timer.stop();
        	JOptionPane.showMessageDialog(this, "Bravo! Pobjeda! ");
        	revealMines();
        } else if (game.getState() == GameState.LOSE) {
        	timer.stop();
            JOptionPane.showMessageDialog(this, "PORAZ :(");
            revealMines();
        }
        
        updateCounter();
    }

    /**
     * Otkriva sva polja koja sadrže mine 
     * Onemogućava dalju interakciju sa pločom nakon poraza.
     */
    private void revealMines() {
        Board board = game.getBoard();
        for (int r = 0; r < board.getRows(); r++) {
            for (int c = 0; c < board.getCols(); c++) {
                Cell cell = board.getCell(r, c);
                if (cell.isMine()) {
                    buttons[r][c].setText("M");
                    buttons[r][c].setForeground(MINE_COLOR);
                    buttons[r][c].setEnabled(false);
                }
            }
        }
    }
    
    private Color numberColor(int n) {
        switch (n) {
            case 1: return Color.BLUE;
            case 2: return new Color(0, 128, 0);
            case 3: return Color.RED;
            case 4: return new Color(0, 0, 128);
            case 5: return new Color(128, 0, 0);
            case 6: return Color.CYAN;
            case 7: return Color.BLACK;
            case 8: return Color.GRAY;
            default: return Color.BLACK;
        }
    }
    
    private void updateCounter() {
        counterLabel.setText(
            "Preostalo mina: " + game.getRemainingMines()
        );
    }



}

