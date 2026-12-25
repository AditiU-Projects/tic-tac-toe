package com.McMaster.SE2OP3;

public class Board {
    private static final int BOARD_SIZE = 3;
    private static final char EMPTY_CELL = ' ';

    private char[][] grid;

    public Board() {
        initializeBoard();
    }

    public void initializeBoard() {
        grid = new char[BOARD_SIZE][BOARD_SIZE];

        for (int row = 0; row < BOARD_SIZE; row++) {
            for (int col = 0; col < BOARD_SIZE; col++) {
                grid[row][col] = EMPTY_CELL;
            }
        }
    }

    public boolean isCellEmpty(int row, int col) {
        if (!isValidPosition(row, col)) {
            return false;
        }

        return grid[row - 1][col - 1] == EMPTY_CELL;
    }

    public boolean placeMarker(int row, int col, char marker) {
        if (!isCellEmpty(row, col)) {
            return false;
        }

        grid[row - 1][col - 1] = marker;
        return true;
    }

    public char getCell(int row, int col) {
        if (!isValidPosition(row, col)) {
            throw new IllegalArgumentException("Invalid board position.");
        }

        return grid[row - 1][col - 1];
    }

    public boolean checkWin(char marker) {
        return checkRows(marker)
                || checkColumns(marker)
                || checkDiagonals(marker);
    }

    private boolean checkRows(char marker) {
        for (int row = 0; row < BOARD_SIZE; row++) {
            if (grid[row][0] == marker
                    && grid[row][1] == marker
                    && grid[row][2] == marker) {
                return true;
            }
        }

        return false;
    }

    private boolean checkColumns(char marker) {
        for (int col = 0; col < BOARD_SIZE; col++) {
            if (grid[0][col] == marker
                    && grid[1][col] == marker
                    && grid[2][col] == marker) {
                return true;
            }
        }

        return false;
    }

    private boolean checkDiagonals(char marker) {
        boolean mainDiagonal = grid[0][0] == marker
                && grid[1][1] == marker
                && grid[2][2] == marker;

        boolean oppositeDiagonal = grid[0][2] == marker
                && grid[1][1] == marker
                && grid[2][0] == marker;

        return mainDiagonal || oppositeDiagonal;
    }

    private boolean isValidPosition(int row, int col) {
        return row >= 1 && row <= BOARD_SIZE
                && col >= 1 && col <= BOARD_SIZE;
    }

    public void displayBoard() {
        for (int row = 0; row < BOARD_SIZE; row++) {
            for (int col = 0; col < BOARD_SIZE; col++) {
                System.out.print(grid[row][col]);

                if (col < BOARD_SIZE - 1) {
                    System.out.print(" | ");
                }
            }

            System.out.println();

            if (row < BOARD_SIZE - 1) {
                System.out.println("---------");
            }
        }
    }
}
