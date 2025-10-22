package services;
import models.Bike;
import java.util.ArrayList;
import java.util.List;
public class BikeService {
    private static List<Bike> bikes = new ArrayList<>();
    private static int nextId = 1;
    static {
        bikes.add(new Bike(nextId++, "Mountain Bike Pro", 150.0, true, "good"));
        bikes.add(new Bike(nextId++, "City Cruiser", 100.0, true, "good"));
        bikes.add(new Bike(nextId++, "Road Racer X", 200.0, true, "good"));
        bikes.add(new Bike(nextId++, "Electric Bike", 250.0, false, "maintenance"));
        bikes.add(new Bike(nextId++, "BMX Stunt", 120.0, true, "good"));
        bikes.add(new Bike(nextId++, "Hybrid Explorer", 130.0, true, "good"));
        bikes.add(new Bike(nextId++, "Fat Tire Beast", 160.0, true, "good"));
        bikes.add(new Bike(nextId++, "Speed Demon", 180.0, true, "good"));
        bikes.add(new Bike(nextId++, "Comfort Rider", 90.0, true, "good"));
        bikes.add(new Bike(nextId++, "Trail Blazer", 170.0, true, "good"));
    }
    public boolean addBike(Bike bike) {
        try {
            bike.setId(nextId++);
            bikes.add(bike);
            return true;
        } catch (Exception e) {
            System.err.println("Error adding bike: " + e.getMessage());
            return false;
        }
    }
    public boolean updateBike(Bike bike) {
        try {
            for (int i = 0; i < bikes.size(); i++) {
                if (bikes.get(i).getId() == bike.getId()) {
                    bikes.set(i, bike);
                    return true;
                }
            }
            return false;
        } catch (Exception e) {
            System.err.println("Error updating bike: " + e.getMessage());
            return false;
        }
    }
    public boolean deleteBike(int bikeId) {
        try {
            return bikes.removeIf(bike -> bike.getId() == bikeId);
        } catch (Exception e) {
            System.err.println("Error deleting bike: " + e.getMessage());
            return false;
        }
    }
    public List<Bike> getAllBikes() {
        return new ArrayList<>(bikes);
    }
    public List<Bike> getAvailableBikes() {
        List<Bike> availableBikes = new ArrayList<>();
        for (Bike bike : bikes) {
            if (bike.isAvailable() && "good".equals(bike.getMaintenanceStatus())) {
                availableBikes.add(bike);
            }
        }
        return availableBikes;
    }
    public Bike getBikeById(int bikeId) {
        for (Bike bike : bikes) {
            if (bike.getId() == bikeId) {
                return bike;
            }
        }
        return null;
    }
    public boolean updateBikeAvailability(int bikeId, boolean available) {
        try {
            Bike bike = getBikeById(bikeId);
            if (bike != null) {
                bike.setAvailable(available);
                return true;
            }
            return false;
        } catch (Exception e) {
            System.err.println("Error updating bike availability: " + e.getMessage());
            return false;
        }
    }
}