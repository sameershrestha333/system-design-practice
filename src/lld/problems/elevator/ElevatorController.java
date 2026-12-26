package lld.problems.elevator;

import java.util.List;

public class ElevatorController {
    private final List<Elevator> elevatorList;

    public ElevatorController(List<Elevator> elevatorList) {
        this.elevatorList = elevatorList;
    }

    public Elevator requestElevator(int floor) {
        Elevator nearest = elevatorList.get(0);
        int minDistance = Integer.MAX_VALUE;

        for (Elevator elevator : elevatorList) {
            int distance = Math.abs(elevator.getCurrentFloor() - floor);

            if (distance < minDistance) {
                nearest = elevator;
                minDistance = distance;
            }
        }

        nearest.addRequest(floor);

        return nearest;

    }

    public void step() {
        for (Elevator elevator : elevatorList) {
            elevator.step();
        }
    }
}
