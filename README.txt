=:=:=:=:=:=:=:=:=:=:=:=:=:=:=:=:=:=:=
CIS 1200 Game Project README
PennKey: [59031690]
=:=:=:=:=:=:=:=:=:=:=:=:=:=:=:=:=:=:=

===================
=: Core Concepts :=
===================

1. 2D Arrays
The game board is represented using a 4×4 2D array, where each element stores the value of a tile. This is an
appropriate use because the game is inherently grid-based, and a 2D array directly models the spatial layout of tiles.
All movement, merging, and updates are performed by iterating through rows and columns of this array.

2. Collections (Stack)
A Stack is used to implement the undo feature by storing previous board states and scores. This is appropriate because
undo functionality follows a last-in-first-out pattern, where the most recent move is reversed first. The stack
structure allows efficient pushing and popping of game states.

3. File I/O
File I/O is used to save and load the full game state, including the board configuration, score, high score, and game
status. This allows the user to resume a game exactly where they left off. The file format is manually structured and
parsed, ensuring full control over how the state is stored and restored.

4. Testable Component
The Game2048 class serves as a fully testable model that contains all core game logic and state, independent of the GUI.
This allows unit tests to directly verify functionality such as movement, merging behavior, scoring, and game-over
conditions without relying on user interaction or graphical components.

===============================
=: File Structure Screenshot :=
===============================
- Included as "file_format" in submission.

=========================
=: Your Implementation :=
=========================

The project follows a separation between game logic and GUI:

- RunGame2048.java
  This class initializes the game window and sets up the main GUI components, including the game board, control buttons,
  and instructions window.

- GameBoard.java
  This class handles user interaction and rendering. It listens for keyboard input, updates the game state accordingly,
  and draws the board and tiles on the screen.

- Game2048.java
  This class contains the core game logic and state. It manages the board, handles tile movement and merging, tracks
  the score, determines win/loss conditions, and implements undo and file I/O functionality.

- Game2048Test.java
  This class contains unit tests that verify the correctness of the game logic, including merging rules, scoring, and
  game-over detection.

---

Stumbling Blocks:

One of the main challenges was implementing correct tile merging behavior, particularly ensuring that tiles merge only
once per move and do not merge multiple times incorrectly. Another challenge was handling game-over detection, since it
required checking both for empty spaces and possible merges between adjacent tiles. Managing undo functionality also
required careful copying of board states to avoid unintended mutations.

---

Design Evaluation:

The design maintains a clear separation between the game logic and the GUI. The Game2048 class encapsulates all state
and logic, while GameBoard is responsible only for input handling and rendering. This separation makes the model easy
to test independently.

Private state is well encapsulated within the Game2048 class, with access provided through getter methods. The GUI does
not directly manipulate internal state, which helps maintain consistency.

If given more time, I would refactor the movement logic to reduce duplication across different directions and
potentially abstract repeated patterns further. I would also improve user feedback in the GUI, such as adding visual
indicators for win or loss states.

========================
=: External Resources :=
========================

No external code or tutorials were used in implementing the core functionality of this project. All game logic was
written independently. Java Swing documentation was referenced for GUI components and layout management.