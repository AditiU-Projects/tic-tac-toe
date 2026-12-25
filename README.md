# Tic-Tac-Toe

**To see the code:** click `src`, then `main`.

## Project Description

Tic-Tac-Toe is a console game written in Java. Two players take turns placing X or O on a 3 x 3 grid. The first to get three in a row wins, and a full board is a draw.

The game has three modes:

- Human vs. human
- Human vs. computer
- Computer vs. computer

Each computer player uses one of two strategies:

- **Random:** picks any empty cell.
- **Smart:** uses the first rule that applies: win, block the opponent, take the center, take a corner, take any empty cell.

### Technologies used

- Java
- Maven
- Git and GitHub
- Object-oriented design: polymorphism, encapsulation and the open-closed principle

The code is split into these files:

| File | Role |
|---|---|
| `Game.java` | Runs the game and keeps track of turns |
| `Board.java` | The 3 x 3 grid, moves and win checks |
| `Player.java` | What all players have in common |
| `HumanPlayer.java` | Reads a move from the keyboard |
| `ComputerPlayer.java` | Picks a move using a strategy |
| `MoveStrategy.java` | The shared interface for strategies |
| `RandomMoveStrategy.java` | Random moves |
| `SmartMoveStrategy.java` | Rule-based moves |
| `StrategyFactory.java` | Creates the chosen strategy |

## Installation Instructions

Requires a Java JDK and Maven.

```bash
git clone https://github.com/AditiU-Projects/tic-tac-toe.git
cd tic-tac-toe
mvn compile
java -cp target/classes com.McMaster.SE2OP3.Game
```

## Usage

1. Choose a game mode.
2. For each computer player, choose the random or smart strategy.
3. Human players enter a move as a row and a column, each from 1 to 3. Row 2, column 3 is the right-hand cell of the middle row.
4. If a move is badly typed, off the board or already taken, the game asks again.
5. When a game ends, you can start a new one.

## Credits

### Course documents

- SFWRENG 2OP3 project instructions, Fall 2026, McMaster University

### Data and tools

- Java, Maven, Git, GitHub

## Thank You

Thank you to the SFWRENG 2OP3 course staff at McMaster University for the course materials and guidance.

## Author

[Aditi Umesh](https://github.com/AditiU-Projects)