package model;

/**
 * Represents a player in the game.
 * Immutable after construction — name and symbol cannot change mid-game.
 */
public class Player {

    private final String name;
    private final CellState symbol;

    /**
     * Creates a new player.
     *
     * @param name   display name
     * @param symbol the cell state this player claims (X or O)
     * @throws IllegalArgumentException if symbol is EMPTY
     */
    public Player(String name, CellState symbol) {
        if (symbol == CellState.EMPTY) {
            throw new IllegalArgumentException("Player symbol cannot be EMPTY.");
        }
        this.name = name;
        this.symbol = symbol;
    }

    public String getName() {
        return name;
    }

    public CellState getSymbol() {
        return symbol;
    }

    @Override
    public String toString() {
        return name + " (" + symbol + ")";
    }
}
