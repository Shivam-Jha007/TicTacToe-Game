package exception;

/**
 * Thrown when a player attempts an invalid move
 * (e.g., out of bounds or cell already occupied).
 */
public class InvalidMoveException extends Exception {

    public InvalidMoveException(String message) {
        super(message);
    }
}
