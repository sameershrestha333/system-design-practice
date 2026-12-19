package lld.problems.snakeandladder.demo;

import lld.problems.snakeandladder.Board;
import lld.problems.snakeandladder.Dice;
import lld.problems.snakeandladder.Game;
import lld.problems.snakeandladder.Player;

import java.util.ArrayList;
import java.util.List;

public class SnakeAndLadderDemo {

    public static void main(String[] args) {
        List<Player> players = new ArrayList<>();
        players.add(new Player("Sam"));
        players.add(new Player("Pam"));

        Game game = new Game(players, new Dice(), new Board());
        game.start();

    }
}
