package com.McMaster.SE2OP3;

import java.util.Scanner;

public class HumanPlayer extends Player {
    private final Scanner scanner;

    public HumanPlayer(String name, char symbol, Scanner scanner) {
        super(name, symbol);
        this.scanner = scanner;
    }

    @Override
    public int[] chooseMove(Board board) {
        while (true) {
            System.out.print(getName() + " (" + getSymbol()
                    + "), enter row and column (e.g. 2 3): ");

            String input = scanner.nextLine().trim();
            String[] positions = input.split("\\s+");

            if (positions.length != 2) {
                System.out.println("Invalid input. Enter two numbers.");
                continue;
            }

            try {
                int row = Integer.parseInt(positions[0]);
                int col = Integer.parseInt(positions[1]);

                if (!board.isCellEmpty(row, col)) {
                    System.out.println("Invalid or occupied position. Try again.");
                    continue;
                }

                return new int[]{row, col};

            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter numbers only.");
            }
        }
    }
}
