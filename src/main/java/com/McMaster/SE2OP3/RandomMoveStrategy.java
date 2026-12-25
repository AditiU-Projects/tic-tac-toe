package com.McMaster.SE2OP3;

import java.util.ArrayList;
import java.util.Random;

public class RandomMoveStrategy implements MoveStrategy {
    private final Random random = new Random();

    @Override
    public int[] chooseMove(Board board, char computerSymbol) {
        ArrayList<int[]> availableMoves = new ArrayList<>();

        for (int row = 1; row <= 3; row++) {
            for (int col = 1; col <= 3; col++) {
                if (board.isCellEmpty(row, col)) {
                    availableMoves.add(new int[]{row, col});
                }
            }
        }

        if (availableMoves.isEmpty()) {
            throw new IllegalStateException("No available moves.");
        }

        int randomIndex = random.nextInt(availableMoves.size());

        return availableMoves.get(randomIndex);
    }
}
