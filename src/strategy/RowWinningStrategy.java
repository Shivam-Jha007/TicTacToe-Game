package strategy;

import model.Board;
import model.CellState;
import model.Move;

/**
 * Checks if all cells in the row of the last move
 * belong to the same player.
 */
public class RowWinningStrategy implements WinningStrategy {

    @Override
    public boolean checkWin(Board board, Move lastMove) {
        int row = lastMove.getRow();
        CellState symbol = lastMove.getPlayer().getSymbol();
        int size = board.getSize();

        for (int col = 0; col < size; col++) {
            if (board.getCell(row, col).getState() != symbol) {
                return false;
            }
        }
        return true;
    }
}
