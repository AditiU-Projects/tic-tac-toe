package com.McMaster.SE2OP3;

import java.util.Scanner;

public class StrategyFactory {

    public static MoveStrategy chooseStrategy(Scanner scanner) {
        while (true) {
            System.out.println("\nChoose computer strategy:");
            System.out.println("1. Random");
            System.out.println("2. Smart");

            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    return new RandomMoveStrategy();

                case "2":
                    return new SmartMoveStrategy();

                default:
                    System.out.println("Invalid choice. Enter 1 or 2.");
            }
        }
    }
}
