package com.McMaster.SE2OP3;

import java.util.ArrayList;
import java.util.Random;

public class SmartMoveStrategy implements MoveStrategy {
    private final Random random = new Random();

    @Override
    public int[] chooseMove(Board board, char computerSymbol) {
        char opponentSymbol = computerSymbol == 'X' ? 'O' : 'X';

        int[] winningMove = findWinningMove(board, computerSymbol);
        if (winningMove != null) {
            return winningMove;
        }

        int[] blockingMove = findWinningMove(board, opponentSymbol);
        if (blockingMove != null) {
            return blockingMove;
        }

        if (board.isCellEmpty(2, 2)) {
            return new int[]{2, 2};
        }

        int[] cornerMove = chooseRandomCorner(board);
        if (cornerMove != null) {
            return cornerMove;
        }

        return chooseRandomEmptyCell(board);
    }

    private int[] findWinningMove(Board board, char symbol) {
        for (int row = 1; row <= 3; row++) {
            for (int col = 1; col <= 3; col++) {
                if (board.isCellEmpty(row, col)
                        && completesLine(board, row, col, symbol)) {
                    return new int[]{row, col};
                }
            }
        }

        return null;
    }

    private boolean completesLine(Board board, int row, int col, char symbol) {
        int[][][] possibleLines = {
                {{row, 1}, {row, 2}, {row, 3}},
                {{1, col}, {2, col}, {3, col}},
                {{1, 1}, {2, 2}, {3, 3}},
                {{1, 3}, {2, 2}, {3, 1}}
        };

        for (int[][] line : possibleLines) {
            boolean containsMove = false;
            boolean lineCanBeCompleted = true;

            for (int[] cell : line) {
                if (cell[0] == row && cell[1] == col) {
                    containsMove = true;
                } else if (board.getCell(cell[0], cell[1]) != symbol) {
                    lineCanBeCompleted = false;
                    break;
                }
            }

            if (containsMove && lineCanBeCompleted) {
                return true;
            }
        }

        return false;
    }

    private int[] chooseRandomCorner(Board board) {
        ArrayList<int[]> availableCorners = new ArrayList<>();

        int[][] corners = {
                {1, 1}, {1, 3}, {3, 1}, {3, 3}
        };

        for (int[] corner : corners) {
            if (board.isCellEmpty(corner[0], corner[1])) {
                availableCorners.add(corner);
            }
        }

        if (availableCorners.isEmpty()) {
            return null;
        }

        return availableCorners.get(random.nextInt(availableCorners.size()));
    }

    private int[] chooseRandomEmptyCell(Board board) {
        ArrayList<int[]> availableCells = new ArrayList<>();

        for (int row = 1; row <= 3; row++) {
            for (int col = 1; col <= 3; col++) {
                if (board.isCellEmpty(row, col)) {
                    availableCells.add(new int[]{row, col});
                }
            }
        }

        if (availableCells.isEmpty()) {
            throw new IllegalStateException("No available moves.");
        }

        return availableCells.get(random.nextInt(availableCells.size()));
    }
}
