# Tic Tac Toe Engine

A modular, OOP-based Tic Tac Toe system built in Java, showcasing clean architecture and design patterns.

## OOP Concepts Demonstrated

| Concept | Where |
|---------|-------|
| **Encapsulation** | `Board` protects its `Cell[][] grid` — all access goes through validated methods |
| **Abstraction** | `Game` engine has zero I/O; `GameController` handles all user interaction |
| **Polymorphism** | `WinningStrategy` interface with 3 interchangeable implementations |
| **Builder Pattern** | `Game.Builder` provides fluent, validated construction |
| **Single Responsibility** | Each class has exactly one job |

## Project Structure

```
src/
├── app/
│   └── Main.java              # Entry point — wires everything up
├── engine/
│   └── Game.java              # Game lifecycle orchestrator + Builder
├── model/
│   ├── Board.java             # NxN grid with move validation
│   ├── Cell.java              # Single cell (position + state)
│   ├── CellState.java         # Enum: EMPTY, X, O
│   ├── GameState.java         # Enum: IN_PROGRESS, WIN, DRAW
│   ├── Move.java              # Immutable value object (row, col, player)
│   └── Player.java            # Immutable (name + symbol)
├── strategy/
│   ├── WinningStrategy.java   # Interface: checkWin(Board, Move)
│   ├── RowWinningStrategy.java
│   ├── ColumnWinningStrategy.java
│   └── DiagonalWinningStrategy.java
├── controller/
│   └── GameController.java    # Handles console I/O and game loop
└── exception/
    └── InvalidMoveException.java
```

## How to Compile & Run

```bash
# Compile
javac -d out -sourcepath src src/app/Main.java

# Run
java -cp out app.Main
```

## Gameplay

```
╔════════════════════════════════════╗
║        TIC  TAC  TOE  ENGINE      ║
║     OOP Design  ·  Strategy Pattern║
╚════════════════════════════════════╝

     0    1    2
 0     |   |
    ---+---+---
 1     |   |
    ---+---+---
 2     |   |

>> Player 1's turn (X)
   Enter row: 0
   Enter col: 0
```

- Enter row and column (0-indexed) when prompted
- The game validates all input (bounds, occupied cells)
- Detects wins (row, column, diagonal) and draws automatically

## Extending the System

### Add a new winning strategy
1. Create a class implementing `WinningStrategy`
2. Add it in `Main.java`: `.addWinningStrategy(new MyStrategy())`

### Variable board size
Change `boardSize(3)` to any value ≥ 3 in `Main.java`.

### Add more players
Call `.addPlayer(...)` additional times in the Builder.

### Future extensions (no core changes needed)
- AI player (implement as a `Player` subclass)
- Undo/Redo (use the `moveHistory` in `Game`)
- GUI (replace `GameController` with a Swing/JavaFX controller)
- Score tracking (wrap `Game` in a `Tournament` class)






To run The game use:

javac -d out -sourcepath src src/app/MainGUI.java                                                                          


java -cp out app.MainGUI
