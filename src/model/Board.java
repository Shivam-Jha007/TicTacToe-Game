package model;

import exception.InvalidMoveException;

/**
 * Represents the NxN game board.
 * <p>
 * The board's internal grid is fully encapsulated — all access goes through
 * validated methods, ensuring no illegal state can be reached from outside.
 */
public class Board {

    private final int size;
    private final Cell[][] grid;
    private int filledCells;

    /**
     * Creates a new board of the given size, initialized with empty cells.
     *
     * @param size the dimension of the board (size × size)
     * @throws IllegalArgumentException if size < 3
     */
    public Board(int size) {
        if (size < 3) {
            throw new IllegalArgumentException("Board size must be at least 3. Got: " + size);
        }
        this.size = size;
        this.grid = new Cell[size][size];
        this.filledCells = 0;
        initializeGrid();
    }

    /** Convenience constructor for the classic 3x3 board. */
    public Board() {
        this(3);
    }

    // ── Initialization ───────────────────────────────────────

    private void initializeGrid() {
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                grid[i][j] = new Cell(i, j);
            }
        }
    }

    // ── Getters ──────────────────────────────────────────────

    public int getSize() {
        return size;
    }

    /**
     * Returns the cell at (row, col).
     *
     * @throws IllegalArgumentException if coordinates are out of bounds
     */
    public Cell getCell(int row, int col) {
        validateBounds(row, col);
        return grid[row][col];
    }

    // ── Behaviour ────────────────────────────────────────────

    /**
     * Applies a move to the board.
     *
     * @param move the move to apply
     * @throws InvalidMoveException if the cell is out of bounds or already occupied
     */
    public void applyMove(Move move) throws InvalidMoveException {
        int row = move.getRow();
        int col = move.getCol();

        // Bounds check
        if (row < 0 || row >= size || col < 0 || col >= size) {
            throw new InvalidMoveException(
                "Move (" + row + ", " + col + ") is out of bounds. "
                + "Valid range: 0 to " + (size - 1) + "."
            );
        }

        // Occupancy check
        Cell cell = grid[row][col];
        if (!cell.isEmpty()) {
            throw new InvalidMoveException(
                "Cell (" + row + ", " + col + ") is already occupied by " + cell.getState() + "."
            );
        }

        cell.setState(move.getPlayer().getSymbol());
        filledCells++;
    }

    /**
     * @return true if every cell on the board has been filled.
     */
    public boolean isFull() {
        return filledCells == size * size;
    }

    // ── Display ──────────────────────────────────────────────

    /**
     * Prints a formatted representation of the board to stdout.
     */
    public void display() {
        // Column headers
        System.out.print("    ");
        for (int col = 0; col < size; col++) {
            System.out.print(" " + col + "  ");
            if (col < size - 1) System.out.print(" ");
        }
        System.out.println();

        for (int i = 0; i < size; i++) {
            // Row label + cells
            System.out.print(" " + i + "  ");
            for (int j = 0; j < size; j++) {
                System.out.print(" " + grid[i][j] + " ");
                if (j < size - 1) System.out.print("|");
            }
            System.out.println();

            // Separator line
            if (i < size - 1) {
                System.out.print("    ");
                for (int j = 0; j < size; j++) {
                    System.out.print("---");
                    if (j < size - 1) System.out.print("+");
                }
                System.out.println();
            }
        }
        System.out.println();
    }

    // ── Internal ─────────────────────────────────────────────

    private void validateBounds(int row, int col) {
        if (row < 0 || row >= size || col < 0 || col >= size) {
            throw new IllegalArgumentException(
                "Position (" + row + ", " + col + ") is out of bounds. "
                + "Valid range: 0 to " + (size - 1) + "."
            );
        }
    }
}
