package lld.problems.parkinglot;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

public class ParkingLot {
    private final List<ParkingSpot> parkingSpots;
    private final Map<String, Ticket> activeTicketsMap = new HashMap<>();
    private final int hourlyRate;

    public ParkingLot(List<ParkingSpot> parkingSpots, int hourlyRate) {
        this.parkingSpots = parkingSpots;
        this.hourlyRate = hourlyRate;
    }

    public Ticket parkVehicle(Vehicle vehicle) {
        for (ParkingSpot parkingSpot : parkingSpots) {
            if (parkingSpot.canPark(vehicle)) {
                parkingSpot.setAvailable(false);

                String ticketId = UUID.randomUUID().toString();
                Ticket ticket = new Ticket(ticketId, vehicle, System.currentTimeMillis(), parkingSpot);

                activeTicketsMap.put(ticketId, ticket);
                return ticket;
            }
        }

        throw new IllegalArgumentException("No compatible parking spot available");
    }

    // Calculate the parking fee and release the spot
    public int exitVehicle(String ticketId) {
        Ticket ticket = activeTicketsMap.get(ticketId);
        if (ticket == null) {
            throw new IllegalArgumentException("Invalid or used ticket");
        }

        long duration = System.currentTimeMillis() - ticket.entryTime();
        int hours = (int) Math.ceilDiv(duration, 3_600_000L);

        ticket.spot().setAvailable(true);
        activeTicketsMap.remove(ticketId);

        return hours * hourlyRate;
    }

}
