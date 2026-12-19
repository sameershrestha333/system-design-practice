package lld.problems.snakeandladder;

import java.util.HashMap;
import java.util.Map;

public class Board {
    private final int size = 100;
    private final Map<Integer, Integer> jumps = new HashMap<>();

    public Board() {
        // Ladders
        jumps.put(9, 31);
        jumps.put(28, 84);
        jumps.put(51, 67);

        // Snakes
        jumps.put(17, 7);
        jumps.put(54, 34);
        jumps.put(98, 79);
    }

    public int getSize() {
        return size;
    }

    public int getFinalPosition(int position) {
        return jumps.getOrDefault(position, position);
    }


}
