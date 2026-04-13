package model;

/**
 * Represents the possible states of a cell on the board.
 * A cell can be EMPTY, or occupied by X or O.
 */
public enum CellState {
    EMPTY(' '),
    X('X'),
    O('O');

    private final char symbol;

    CellState(char symbol) {
        this.symbol = symbol;
    }

    public char getSymbol() {
        return symbol;
    }

    @Override
    public String toString() {
        return String.valueOf(symbol);
    }
}
