package strategy;

import model.Board;
import model.CellState;
import model.Move;

/**
 * Checks if all cells in the column of the last move
 * belong to the same player.
 */
public class ColumnWinningStrategy implements WinningStrategy {

    @Override
    public boolean checkWin(Board board, Move lastMove) {
        int col = lastMove.getCol();
        CellState symbol = lastMove.getPlayer().getSymbol();
        int size = board.getSize();

        for (int row = 0; row < size; row++) {
            if (board.getCell(row, col).getState() != symbol) {
                return false;
            }
        }
        return true;
    }
}
