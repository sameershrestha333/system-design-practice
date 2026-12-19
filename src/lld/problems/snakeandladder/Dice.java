package lld.problems.snakeandladder;

import java.util.Random;

// Dice - generate a random numbers form 1 to 6.
public class Dice {
    private final Random random = new Random();

    public int roll() {
        return random.nextInt(6) + 1;
    }
}
