package services;
import models.Rental;
import java.util.ArrayList;
import java.util.List;
import java.util.HashMap;
import java.util.Map;
import java.sql.Timestamp;
public class RentalService {
    private BikeService bikeService = new BikeService();
    private static List<Rental> rentals = new ArrayList<>();
    private static int nextId = 1;
    public boolean createRental(Rental rental) {
        try {
            rental.setId(nextId++);
            rental.setRentalDate(new Timestamp(System.currentTimeMillis()));
            rentals.add(rental);
            bikeService.updateBikeAvailability(rental.getBikeId(), false);
            return true;
        } catch (Exception e) {
            System.err.println("Error creating rental: " + e.getMessage());
            return false;
        }
    }
    public boolean completeRental(int rentalId) {
        try {
            Rental rental = getRentalById(rentalId);
            if (rental != null) {
                rental.setStatus("completed");
                rental.setReturnDate(new Timestamp(System.currentTimeMillis()));
                bikeService.updateBikeAvailability(rental.getBikeId(), true);
                return true;
            }
        } catch (Exception e) {
            System.err.println("Error completing rental: " + e.getMessage());
        }
        return false;
    }
    public Rental getRentalById(int rentalId) {
        try {
            for (Rental rental : rentals) {
                if (rental.getId() == rentalId) {
                    return rental;
                }
            }
        } catch (Exception e) {
            System.err.println("Error getting rental: " + e.getMessage());
        }
        return null;
    }
    public List<Rental> getAllRentals() {
        return new ArrayList<>(rentals);
    }
    public List<Rental> getActiveRentalsByUser(int userId) {
        List<Rental> activeRentals = new ArrayList<>();
        try {
            for (Rental rental : rentals) {
                if (rental.getUserId() == userId && "active".equals(rental.getStatus())) {
                    activeRentals.add(rental);
                }
            }
        } catch (Exception e) {
            System.err.println("Error getting user rentals: " + e.getMessage());
        }
        return activeRentals;
    }
    public double getTotalRevenue() {
        double revenue = 0.0;
        try {
            for (Rental rental : rentals) {
                if ("completed".equals(rental.getStatus())) {
                    revenue += rental.getTotalCost();
                }
            }
        } catch (Exception e) {
            System.err.println("Error getting total revenue: " + e.getMessage());
        }
        return revenue;
    }
    public int getTotalRentalCount() {
        return rentals.size();
    }
    public Map<String, Integer> getBikePopularity() {
        Map<String, Integer> popularity = new HashMap<>();
        try {
            for (Rental rental : rentals) {
                String bikeModel = rental.getBikeModel();
                if (bikeModel != null) {
                    popularity.put(bikeModel, popularity.getOrDefault(bikeModel, 0) + 1);
                }
            }
        } catch (Exception e) {
            System.err.println("Error getting bike popularity: " + e.getMessage());
        }
        return popularity;
    }
}