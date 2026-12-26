package lld.problems.elevator.demo;

import lld.problems.elevator.Elevator;
import lld.problems.elevator.ElevatorController;

import java.util.List;

public class ElevatorDemo {
    public static void main(String[] args) {
        Elevator elevator1 = new Elevator();
        Elevator elevator2 = new Elevator();

        ElevatorController controller = new ElevatorController(List.of(elevator1, elevator2));

        // Request elevator from floor 3
        Elevator elevator = controller.requestElevator(3);

        for (int i = 0; i < 3; i++) {
            controller.step();
        }

        System.out.println("Picked up at floor: " + elevator.getCurrentFloor());

        // Select destination floor 8
        elevator.addRequest(8);

        for (int i = 0; i < 5; i++) {
            controller.step();
        }

        System.out.println("Reached floor: " + elevator.getCurrentFloor());

    }
}
