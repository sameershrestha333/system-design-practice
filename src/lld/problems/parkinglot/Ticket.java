package lld.problems.parkinglot;

public record Ticket(
        String id,
        Vehicle vehicle,
        long entryTime,
        ParkingSpot spot

) {
}
