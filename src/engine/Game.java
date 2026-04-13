package engine;

import java.util.ArrayList;
import java.util.List;

import exception.InvalidMoveException;
import model.Board;
import model.GameState;
import model.Move;
import model.Player;
import strategy.WinningStrategy;

/**
 * Central game engine — orchestrates the game lifecycle.
 * <p>
 * Responsibilities:
 * <ul>
 *   <li>Manages the board, players, and winning strategies</li>
 *   <li>Applies moves and checks for win/draw after each one</li>
 *   <li>Tracks whose turn it is</li>
 * </ul>
 * <p>
 * This class intentionally does <b>no I/O</b>. All input/output is handled
 * by {@link controller.GameController}, keeping the engine testable and reusable.
 */
public class Game {

    private final Board board;
    private final List<Player> players;
    private final List<WinningStrategy> winningStrategies;
    private final List<Move> moveHistory;
    private int currentPlayerIndex;
    private GameState state;
    private Player winner;

    // ── Builder ──────────────────────────────────────────────

    /**
     * Private constructor — use {@link Builder} to create instances.
     */
    private Game(Board board, List<Player> players, List<WinningStrategy> strategies) {
        this.board = board;
        this.players = players;
        this.winningStrategies = strategies;
        this.moveHistory = new ArrayList<>();
        this.currentPlayerIndex = 0;
        this.state = GameState.IN_PROGRESS;
        this.winner = null;
    }

    // ── Getters ──────────────────────────────────────────────

    public Board getBoard() {
        return board;
    }

    public Player getCurrentPlayer() {
        return players.get(currentPlayerIndex);
    }

    public GameState getState() {
        return state;
    }

    public Player getWinner() {
        return winner;
    }

    public List<Move> getMoveHistory() {
        return List.copyOf(moveHistory);
    }

    // ── Core Logic ───────────────────────────────────────────

    /**
     * Applies a move, checks for win/draw, and advances the turn.
     *
     * @param move the move to make
     * @return the game state after this move
     * @throws InvalidMoveException if the move is illegal
     * @throws IllegalStateException if the game is already over
     */
    public GameState makeMove(Move move) throws InvalidMoveException {
        if (state != GameState.IN_PROGRESS) {
            throw new IllegalStateException("Game is already over. State: " + state);
        }

        board.applyMove(move);
        moveHistory.add(move);

        // Check all winning strategies
        for (WinningStrategy strategy : winningStrategies) {
            if (strategy.checkWin(board, move)) {
                state = GameState.WIN;
                winner = move.getPlayer();
                return state;
            }
        }

        // Check for draw
        if (board.isFull()) {
            state = GameState.DRAW;
            return state;
        }

        // Advance to next player
        switchTurn();
        return state;
    }

    private void switchTurn() {
        currentPlayerIndex = (currentPlayerIndex + 1) % players.size();
    }

    // ══════════════════════════════════════════════════════════
    //  Builder (keeps Game construction clean and validated)
    // ══════════════════════════════════════════════════════════

    /**
     * Fluent builder for constructing a {@link Game} instance.
     * Validates that all required components are provided.
     */
    public static class Builder {

        private int boardSize = 3;
        private final List<Player> players = new ArrayList<>();
        private final List<WinningStrategy> strategies = new ArrayList<>();

        public Builder boardSize(int size) {
            this.boardSize = size;
            return this;
        }

        public Builder addPlayer(Player player) {
            this.players.add(player);
            return this;
        }

        public Builder addWinningStrategy(WinningStrategy strategy) {
            this.strategies.add(strategy);
            return this;
        }

        /**
         * Builds and returns a new Game.
         *
         * @throws IllegalStateException if fewer than 2 players or no strategies
         */
        public Game build() {
            if (players.size() < 2) {
                throw new IllegalStateException("At least 2 players are required.");
            }
            if (strategies.isEmpty()) {
                throw new IllegalStateException("At least one WinningStrategy is required.");
            }

            Board board = new Board(boardSize);
            return new Game(board, players, strategies);
        }
    }
}
