package strategy;

import model.Board;
import model.CellState;
import model.Move;

/**
 * Checks if all cells along the main diagonal and/or anti-diagonal
 * belong to the same player — but only when the last move lies on
 * one of those diagonals.
 */
public class DiagonalWinningStrategy implements WinningStrategy {

    @Override
    public boolean checkWin(Board board, Move lastMove) {
        int size = board.getSize();
        CellState symbol = lastMove.getPlayer().getSymbol();
        int row = lastMove.getRow();
        int col = lastMove.getCol();

        // Check main diagonal (top-left → bottom-right) if the move is on it
        if (row == col) {
            boolean mainWin = true;
            for (int i = 0; i < size; i++) {
                if (board.getCell(i, i).getState() != symbol) {
                    mainWin = false;
                    break;
                }
            }
            if (mainWin) return true;
        }

        // Check anti-diagonal (top-right → bottom-left) if the move is on it
        if (row + col == size - 1) {
            boolean antiWin = true;
            for (int i = 0; i < size; i++) {
                if (board.getCell(i, size - 1 - i).getState() != symbol) {
                    antiWin = false;
                    break;
                }
            }
            if (antiWin) return true;
        }

        return false;
    }
}
