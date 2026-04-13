package strategy;

import model.Board;
import model.Move;

/**
 * Strategy interface for checking win conditions.
 * <p>
 * Each implementation inspects a different axis (row, column, diagonal).
 * The Game class holds a list of strategies and checks all of them
 * after every move — a textbook application of the Strategy pattern.
 */
public interface WinningStrategy {

    /**
     * Checks whether the last move resulted in a win along this strategy's axis.
     *
     * @param board    the current board state
     * @param lastMove the most recent move made
     * @return true if the player who made the move has won via this axis
     */
    boolean checkWin(Board board, Move lastMove);
}
