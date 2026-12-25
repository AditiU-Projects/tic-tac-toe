package com.McMaster.SE2OP3;

public class ComputerPlayer extends Player {
    private MoveStrategy strategy;

    public ComputerPlayer(String name, char symbol, MoveStrategy strategy) {
        super(name, symbol);
        setStrategy(strategy);
    }

    @Override
    public int[] chooseMove(Board board) {
        return strategy.chooseMove(board, getSymbol());
    }

    public void setStrategy(MoveStrategy strategy) {
        if (strategy == null) {
            throw new IllegalArgumentException("Strategy cannot be null.");
        }

        this.strategy = strategy;
    }
}
