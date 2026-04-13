package model;

/**
 * Represents a single cell on the Tic Tac Toe board.
 * Encapsulates position and state — external code cannot directly mutate the grid.
 */
public class Cell {

    private final int row;
    private final int col;
    private CellState state;

    public Cell(int row, int col) {
        this.row = row;
        this.col = col;
        this.state = CellState.EMPTY;
    }

    // ── Getters ──────────────────────────────────────────────

    public int getRow() {
        return row;
    }

    public int getCol() {
        return col;
    }

    public CellState getState() {
        return state;
    }

    // ── Behaviour ────────────────────────────────────────────

    /**
     * @return true if this cell has not been claimed by any player.
     */
    public boolean isEmpty() {
        return state == CellState.EMPTY;
    }

    /**
     * Updates the cell state.
     * Should only be called through {@link Board#applyMove} which enforces validation.
     *
     * @param state the new state for this cell
     */
    public void setState(CellState state) {
        this.state = state;
    }

    @Override
    public String toString() {
        return state.toString();
    }
}
