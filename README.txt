# 2048 (Java Swing)

A desktop implementation of the 2048 sliding-tile puzzle game, built with Java Swing/AWT. Supports arrow-key movement, undo, and save/load-to-file persistence, all rendered on a custom-painted `JPanel` board.

## Features

- **Classic 2048 gameplay** on a 4×4 grid: slide tiles in one of four directions with the arrow keys, merge equal-value tiles, and try to reach the 2048 tile.
- **Score tracking**: running score plus a persisted high score, shown in a status label under the board.
- **Undo**: up to 5 moves of undo history (board + score snapshots), via the `U` key or an Undo button.
- **Save / Load to file**: press `S` to save the current game state (score, high score, win/game-over flags, and full board) to `save.txt`; press `L` to reload it. The game also auto-saves after every valid move, and auto-loads on startup so progress persists across sessions.
- **Win/loss detection**: detects reaching the 2048 tile and detects game-over (no empty cells and no adjacent equal tiles left to merge).
- **Custom rendering**: hand-painted tiles with the standard 2048 color ramp (2 → 2048), rounded corners, and centered value labels via `Graphics2D`.
- **Instructions dialog** and **Reset** button in the control panel.

## Requirements

- Java 17+ (uses Java `switch` expressions/arrow syntax and pattern-friendly `switch` on `KeyEvent` codes)
- No external dependencies — pure `java.awt` / `javax.swing`

## Project Structure

```
src/main/java/org/cis1200/
├── Game.java                    # top-level entry point (main)
└── Game2048/
    ├── RunGame2048.java         # builds the JFrame, control panel, and instructions dialog
    ├── GameBoard.java           # JPanel: key handling, tile rendering, status label updates
    └── Game2048.java            # game engine: board state, move/merge logic, undo, save/load
```

## Running

If using Maven/a build tool with this package layout:
```bash
mvn compile exec:java -Dexec.mainClass="org.cis1200.Game"
```

Or compile and run directly:
```bash
javac -d out $(find . -name "*.java")
java -cp out org.cis1200.Game
```

## Controls

| Key / Button | Action |
|---|---|
| Arrow keys | Slide tiles left/right/up/down |
| `U` / Undo button | Undo the last move (up to 5 moves) |
| `S` | Save current game to `save.txt` |
| `L` | Load game from `save.txt` |
| Reset button | Start a new game |
| Instructions button | Open the how-to-play dialog |

## How the Engine Works

- The board is a `4×4 int[][]`, with `0` representing an empty cell.
- All four directions are implemented in terms of a single `moveLeftInternal()` operation: `moveRight`/`moveUp`/`moveDown` rotate the board 180°/left/right, apply the left-move, then rotate back — so the merge logic only has to be written once.
- Each row is compressed (empties removed), then merged left-to-right, doubling equal adjacent tiles and adding the merged value to the score.
- A move only counts (spawns a new tile, saves undo state, checks win/game-over, and persists to file) if the board actually changed — pressing a direction that doesn't move anything is a no-op.
- New tiles spawn as `2` (90% chance) or `4` (10% chance) in a random empty cell, matching the standard 2048 spawn distribution.

## Known Limitations

- `save.txt` is a relative path, so the save file's location depends on the working directory the game is launched from.
- Save/load uses a simple whitespace-delimited text format with no versioning — a manually edited or corrupted `save.txt` will fail to parse and is silently ignored (`catch (IOException | NoSuchElementException ignored)`), falling back to a fresh game.
- Undo history is capped at 5 moves and is not persisted across save/load — reloading a saved game starts with an empty undo stack.
- Single save slot: saving overwrites `save.txt` each time, so there's no support for multiple save files or named saves.