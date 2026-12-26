package lld.problems.elevator;

import java.util.ArrayDeque;
import java.util.Queue;

public class Elevator {
    private int currentFloor = 0;
    private Direction direction = Direction.IDLE;
    private final Queue<Integer> requestList = new ArrayDeque<>();

    public int getCurrentFloor() {
        return currentFloor;
    }

    public Direction getDirection() {
        return direction;
    }

    public void addRequest(int floor) {
        if (floor == currentFloor) {
            return;
        }

        requestList.add(floor);
        updateDirection();

    }

    private void updateDirection() {
        if (requestList.isEmpty()) {
            direction = Direction.IDLE;
        } else if (requestList.peek() > currentFloor) {
            direction = Direction.UP;
        } else {
            direction = Direction.DOWN;
        }

    }

    public void step() {
        if (direction == Direction.IDLE) {
            return;
        }

        if (direction == Direction.UP) {
            currentFloor++;
        } else {
            currentFloor--;
        }

        while (!requestList.isEmpty() && requestList.peek() == currentFloor) {
            requestList.poll();
        }

        updateDirection();
    }
}
