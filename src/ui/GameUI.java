package ui;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

import engine.Game;
import exception.InvalidMoveException;
import model.CellState;
import model.GameState;
import model.Move;
import model.Player;
import strategy.RowWinningStrategy;
import strategy.ColumnWinningStrategy;
import strategy.DiagonalWinningStrategy;

/**
 * Swing-based GUI for the Tic Tac Toe engine.
 * Reuses the existing Game engine — only replaces the console controller.
 */
public class GameUI extends JFrame {

    private Game game;
    private final int boardSize;
    private JButton[][] buttons;
    private JLabel statusLabel;
    private JPanel boardPanel;

    // ── Colors ───────────────────────────────────────────────
    private static final Color BG_DARK       = new Color(30, 30, 46);
    private static final Color PANEL_BG      = new Color(45, 45, 65);
    private static final Color CELL_BG       = new Color(55, 55, 80);
    private static final Color CELL_HOVER    = new Color(70, 70, 100);
    private static final Color X_COLOR       = new Color(243, 139, 168);
    private static final Color O_COLOR       = new Color(137, 180, 250);
    private static final Color TEXT_COLOR    = new Color(205, 214, 244);
    private static final Color WIN_GLOW      = new Color(166, 227, 161);
    private static final Color DRAW_COLOR    = new Color(249, 226, 175);

    public GameUI(int boardSize) {
        this.boardSize = boardSize;
        initGame();
        initUI();
    }

    // ── Game Setup ───────────────────────────────────────────

    private void initGame() {
        game = new Game.Builder()
                .boardSize(boardSize)
                .addPlayer(new Player("Player X", CellState.X))
                .addPlayer(new Player("Player O", CellState.O))
                .addWinningStrategy(new RowWinningStrategy())
                .addWinningStrategy(new ColumnWinningStrategy())
                .addWinningStrategy(new DiagonalWinningStrategy())
                .build();
    }

    // ── UI Setup ─────────────────────────────────────────────

    private void initUI() {
        setTitle("Tic Tac Toe");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
        getContentPane().setBackground(BG_DARK);
        setLayout(new BorderLayout(0, 12));

        // ── Status bar (top) ─────────────────────────────────
        statusLabel = new JLabel(getStatusText(), SwingConstants.CENTER);
        statusLabel.setFont(new Font("Segoe UI", Font.BOLD, 20));
        statusLabel.setForeground(TEXT_COLOR);
        statusLabel.setOpaque(true);
        statusLabel.setBackground(BG_DARK);
        statusLabel.setBorder(BorderFactory.createEmptyBorder(16, 0, 4, 0));
        add(statusLabel, BorderLayout.NORTH);

        // ── Board grid (center) ──────────────────────────────
        boardPanel = new JPanel(new GridLayout(boardSize, boardSize, 6, 6));
        boardPanel.setBackground(BG_DARK);
        boardPanel.setBorder(BorderFactory.createEmptyBorder(8, 16, 8, 16));

        buttons = new JButton[boardSize][boardSize];
        for (int i = 0; i < boardSize; i++) {
            for (int j = 0; j < boardSize; j++) {
                buttons[i][j] = createCellButton(i, j);
                boardPanel.add(buttons[i][j]);
            }
        }
        add(boardPanel, BorderLayout.CENTER);

        // ── Restart button (bottom) ──────────────────────────
        JButton restartBtn = new JButton("New Game");
        restartBtn.setFont(new Font("Segoe UI", Font.BOLD, 15));
        restartBtn.setForeground(BG_DARK);
        restartBtn.setBackground(O_COLOR);
        restartBtn.setFocusPainted(false);
        restartBtn.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));
        restartBtn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        restartBtn.addActionListener(e -> resetGame());

        // Hover effect on restart button
        restartBtn.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) {
                restartBtn.setBackground(X_COLOR);
            }
            public void mouseExited(MouseEvent e) {
                restartBtn.setBackground(O_COLOR);
            }
        });

        JPanel bottomPanel = new JPanel(new BorderLayout());
        bottomPanel.setBackground(BG_DARK);
        bottomPanel.setBorder(BorderFactory.createEmptyBorder(0, 16, 16, 16));
        bottomPanel.add(restartBtn, BorderLayout.CENTER);
        add(bottomPanel, BorderLayout.SOUTH);

        // ── Window ───────────────────────────────────────────
        int cellSize = 120;
        int windowWidth  = boardSize * cellSize + 44;
        int windowHeight = boardSize * cellSize + 140;
        setSize(windowWidth, windowHeight);
        setLocationRelativeTo(null);
    }

    // ── Cell Button Factory ──────────────────────────────────

    private JButton createCellButton(int row, int col) {
        JButton btn = new JButton("");
        btn.setFont(new Font("Segoe UI", Font.BOLD, 42));
        btn.setFocusPainted(false);
        btn.setBackground(CELL_BG);
        btn.setForeground(TEXT_COLOR);
        btn.setBorder(BorderFactory.createLineBorder(BG_DARK, 2));
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        // Hover effects
        btn.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) {
                if (btn.getText().isEmpty() && game.getState() == GameState.IN_PROGRESS) {
                    btn.setBackground(CELL_HOVER);
                }
            }
            public void mouseExited(MouseEvent e) {
                if (btn.getText().isEmpty()) {
                    btn.setBackground(CELL_BG);
                }
            }
        });

        // Click handler
        btn.addActionListener(e -> handleCellClick(row, col));

        return btn;
    }

    // ── Game Logic ───────────────────────────────────────────

    private void handleCellClick(int row, int col) {
        if (game.getState() != GameState.IN_PROGRESS) return;

        Player current = game.getCurrentPlayer();
        Move move = new Move(row, col, current);

        try {
            GameState result = game.makeMove(move);

            // Update the clicked button
            JButton btn = buttons[row][col];
            String symbol = current.getSymbol().toString();
            btn.setText(symbol);
            btn.setForeground(current.getSymbol() == CellState.X ? X_COLOR : O_COLOR);
            btn.setBackground(CELL_BG);
            btn.setCursor(Cursor.getDefaultCursor());

            // Update status
            if (result == GameState.WIN) {
                statusLabel.setText(current.getName() + " wins!");
                statusLabel.setForeground(WIN_GLOW);
                highlightWinningCells(current.getSymbol());
            } else if (result == GameState.DRAW) {
                statusLabel.setText("It's a draw!");
                statusLabel.setForeground(DRAW_COLOR);
            } else {
                statusLabel.setText(getStatusText());
                statusLabel.setForeground(
                    game.getCurrentPlayer().getSymbol() == CellState.X ? X_COLOR : O_COLOR
                );
            }

        } catch (InvalidMoveException ex) {
            // Cell already occupied — just ignore the click
        }
    }

    private void highlightWinningCells(CellState symbol) {
        // Highlight all cells belonging to the winner
        for (int i = 0; i < boardSize; i++) {
            for (int j = 0; j < boardSize; j++) {
                if (game.getBoard().getCell(i, j).getState() == symbol) {
                    buttons[i][j].setBackground(new Color(55, 80, 55));
                    buttons[i][j].setForeground(WIN_GLOW);
                }
                buttons[i][j].setCursor(Cursor.getDefaultCursor());
            }
        }
    }

    private void resetGame() {
        initGame();
        for (int i = 0; i < boardSize; i++) {
            for (int j = 0; j < boardSize; j++) {
                buttons[i][j].setText("");
                buttons[i][j].setBackground(CELL_BG);
                buttons[i][j].setForeground(TEXT_COLOR);
                buttons[i][j].setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
            }
        }
        statusLabel.setText(getStatusText());
        statusLabel.setForeground(X_COLOR);
    }

    private String getStatusText() {
        Player p = game.getCurrentPlayer();
        return p.getName() + "'s turn (" + p.getSymbol() + ")";
    }
}
