package lld.problems.parkinglot.demo;

import lld.problems.parkinglot.*;

import java.util.List;
import java.util.UUID;

public class ParkingLotDemo {
    public static void main(String[] args) {

        List<ParkingSpot> parkingSpots = List.of(
                new ParkingSpot(UUID.randomUUID().toString(), VehicleType.MOTORCYCLE),
                new ParkingSpot(UUID.randomUUID().toString(), VehicleType.CAR),
                new ParkingSpot(UUID.randomUUID().toString(), VehicleType.LARGE_VEHICLE),
                new ParkingSpot(UUID.randomUUID().toString(), VehicleType.CAR)
        );
        ParkingLot parkingLot = new ParkingLot(parkingSpots, 10);

        Vehicle motorcycle = new Vehicle("M101", VehicleType.MOTORCYCLE);

        Ticket ticket = parkingLot.parkVehicle(motorcycle);
        System.out.println("License plate: " + motorcycle.getLicensePlate());
        System.out.println("Parking spot: " + ticket.spot().getId());
        System.out.println("Ticket ID: " + ticket.id());

        int fee = parkingLot.exitVehicle(ticket.id());
        System.out.println("Parking fee: $" + fee);
        System.out.println("\n ******************** \n");

        Vehicle motorcycle2 = new Vehicle("M102", VehicleType.MOTORCYCLE);

        Ticket ticket2 = parkingLot.parkVehicle(motorcycle2);
        System.out.println("License plate: " + motorcycle2.getLicensePlate());
        System.out.println("Parking spot: " + ticket2.spot().getId());
        System.out.println("Ticket ID: " + ticket2.id());
        System.out.println("\n ******************** \n");

        Vehicle motorcycle3 = new Vehicle("M103", VehicleType.MOTORCYCLE);

        try {
            parkingLot.parkVehicle(motorcycle3);
        } catch (IllegalArgumentException e) {
            System.out.println("M103: " + e.getMessage());
        }
    }
}
