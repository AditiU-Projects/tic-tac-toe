package com.McMaster.SE2OP3;

import java.util.Scanner;

public class Game {
    private final Board board;
    private final Scanner scanner;

    private Player[] players;
    private Player currentPlayer;

    public Game() {
        board = new Board();
        scanner = new Scanner(System.in);
    }

    public void start() {
        System.out.println("Welcome to Tic-Tac-Toe!");

        boolean continuePlaying = true;

        while (continuePlaying) {
            board.initializeBoard();
            selectGameMode();
            playGame();
            continuePlaying = playAgain();
        }

        System.out.println("Thanks for playing!");
    }

    private void selectGameMode() {
        int gameMode = getGameModeChoice();

        players = new Player[2];

        if (gameMode == 1) {
            players[0] = new HumanPlayer("Player 1", 'X', scanner);
            players[1] = new HumanPlayer("Player 2", 'O', scanner);

        } else if (gameMode == 2) {
            players[0] = new HumanPlayer("Player 1", 'X', scanner);
            players[1] = createComputerPlayer("Computer", 'O');

        } else {
            players[0] = createComputerPlayer("Computer 1", 'X');
            players[1] = createComputerPlayer("Computer 2", 'O');
        }

        currentPlayer = players[0];
    }

    private int getGameModeChoice() {
        while (true) {
            System.out.println("\nChoose a game mode:");
            System.out.println("1. Human vs. Human");
            System.out.println("2. Human vs. Computer");
            System.out.println("3. Computer vs. Computer");

            String input = scanner.nextLine().trim();

            try {
                int choice = Integer.parseInt(input);

                if (choice >= 1 && choice <= 3) {
                    return choice;
                }

                System.out.println("Please choose 1, 2, or 3.");

            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Enter a number.");
            }
        }
    }

    private ComputerPlayer createComputerPlayer(String name, char symbol) {
        MoveStrategy strategy = StrategyFactory.chooseStrategy(scanner);
        return new ComputerPlayer(name, symbol, strategy);
    }

    
    private void playGame() {
        int movesPlayed = 0;
        boolean gameOver = false;

        board.displayBoard();

        while (!gameOver) {
            int[] move = currentPlayer.chooseMove(board);
            board.placeMarker(move[0], move[1], currentPlayer.getSymbol());

            movesPlayed++;
            System.out.println("\n=========================");
            board.displayBoard();

            if (hasCurrentPlayerWon()) {
                System.out.println("\n" + currentPlayer.getName() + " wins!");
                gameOver = true;

            } else if (movesPlayed == 9) {
                System.out.println("\nThe game is a draw!");
                gameOver = true;

            } else {
                switchTurn();
            }
        }
    }


    private boolean hasCurrentPlayerWon() {
        return board.checkWin(currentPlayer.getSymbol());
    }

    private void switchTurn() {
        if (currentPlayer == players[0]) {
            currentPlayer = players[1];
        } else {
            currentPlayer = players[0];
        }
    }

    private boolean playAgain() {
        while (true) {
            System.out.print("\nWould you like to play again? (yes/no): ");

            String answer = scanner.nextLine().trim();

            if (answer.equalsIgnoreCase("yes") || answer.equalsIgnoreCase("y")) {
                return true;
            }

            if (answer.equalsIgnoreCase("no") || answer.equalsIgnoreCase("n")) {
                return false;
            }

            System.out.println("Invalid input. Enter yes or no.");
        }
    }

    public static void main(String[] args) {
        Game game = new Game();
        game.start();
    }
}
