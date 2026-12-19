package lld.problems.snakeandladder;

import java.util.List;

public class Game {
    private final List<Player> players;
    private final Dice dice;
    private final Board board;

    public Game(List<Player> players, Dice dice, Board board) {
        if (players.size() < 2) {
            throw new IllegalArgumentException("Minimum 2 player required.");
        }

        this.players = players;
        this.dice = dice;
        this.board = board;
    }

    public void start() {
        System.out.println("Game start....");
        while (true) {
            for (Player player : players) {
                var roll = dice.roll();
                var currentPosition = player.getCurrentPosition();
                var nextPosition = currentPosition + roll;
                System.out.println(player.getName() + " rolled " + roll);

                if (nextPosition > board.getSize()) {
                    System.out.println("Move Skipped");
                    continue;
                }

                var newPosition = board.getFinalPosition(nextPosition);
                player.setCurrentPosition(newPosition);

                if (newPosition > nextPosition) {
                    System.out.println("Ladder : " + nextPosition + " -> " + newPosition);
                } else if (newPosition < nextPosition) {
                    System.out.println("Snake : " + nextPosition + " -> " + newPosition);
                }

                System.out.println(player.getName() + " moved from  " + currentPosition + " -> " + newPosition);

                if (newPosition == board.getSize()) {
                    System.out.println("Game Over , Winner :: " + player.getName());
                    return;
                }
                System.out.println("Next player Turn..\n");

            }
        }

    }
}
