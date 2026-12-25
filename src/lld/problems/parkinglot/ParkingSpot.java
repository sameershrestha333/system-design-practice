package lld.problems.parkinglot;

public class ParkingSpot {
    private final String id;
    private final VehicleType vehicleType;
    private boolean available = true;

    public ParkingSpot(String id, VehicleType vehicleType) {
        this.id = id;
        this.vehicleType = vehicleType;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    public String getId() {
        return id;
    }

    public boolean canPark(Vehicle vehicle) {
        return (available && vehicleType == vehicle.getVehicleType());
    }
}
