
/*
 * Problem 6: Intelligent Hotel Booking Fallback Engine
 * Industry: Travel
 * Difficulty: Medium
 * Functional concepts: Optional, map(), flatMap(), filter(), orElseGet(), Stream API
 * Scenario: A travel booking platform searches hotels in a city. If the preferred hotel is unavailable
 * or unsuitable, search alternatives based on customer's requirements.
 *
 * All inputs are taken from the user via Scanner.
 */

package main.java.java_optional_interface;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;

// Hotel class
class Hotel {
    private final String hotelId;
    private final String name;
    private final String city;
    private final String roomType;
    private final double pricePerNight;
    private final int availableRooms;
    private final double rating;

    public Hotel(String hotelId, String name, String city, String roomType,
                 double pricePerNight, int availableRooms, double rating) {
        this.hotelId = hotelId;
        this.name = name;
        this.city = city;
        this.roomType = roomType;
        this.pricePerNight = pricePerNight;
        this.availableRooms = availableRooms;
        this.rating = rating;
    }

    public String getHotelId() { return hotelId; }
    public String getName() { return name; }
    public String getCity() { return city; }
    public String getRoomType() { return roomType; }
    public double getPricePerNight() { return pricePerNight; }
    public int getAvailableRooms() { return availableRooms; }
    public double getRating() { return rating; }

    @Override
    public String toString() {
        return name + " (" + city + ") - " + pricePerNight + " per night, Rating: " + rating;
    }
}

// Repository to find hotel by ID using Optional
class HotelRepository {
    private final List<Hotel> hotels = new ArrayList<>();

    public void addHotel(Hotel hotel) {
        hotels.add(hotel);
    }

    public Optional<Hotel> findById(String hotelId) {
        return hotels.stream()
                .filter(h -> h.getHotelId().equals(hotelId))
                .findFirst();
    }

    public List<Hotel> getAllHotels() {
        return new ArrayList<>(hotels);
    }
}

// Customer request data model
class HotelRequest {
    private final String preferredHotelId;
    private final String city;
    private final double maximumBudget;
    private final double minimumRating;
    private final String requiredRoomType;

    public HotelRequest(String preferredHotelId, String city, double maximumBudget,
                        double minimumRating, String requiredRoomType) {
        this.preferredHotelId = preferredHotelId;
        this.city = city;
        this.maximumBudget = maximumBudget;
        this.minimumRating = minimumRating;
        this.requiredRoomType = requiredRoomType;
    }

    public String getPreferredHotelId() { return preferredHotelId; }
    public String getCity() { return city; }
    public double getMaximumBudget() { return maximumBudget; }
    public double getMinimumRating() { return minimumRating; }
    public String getRequiredRoomType() { return requiredRoomType; }
}

public class IntelligentHotelBookingFallbackEngine {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        HotelRepository repo = new HotelRepository();

        // Pre-populate sample hotels
        repo.addHotel(new Hotel("H101", "Grand Palace", "Chennai", "DELUXE", 6000, 0, 4.8));
        repo.addHotel(new Hotel("H102", "Royal Stay", "Chennai", "DELUXE", 4500, 5, 4.5));
        repo.addHotel(new Hotel("H103", "Comfort Inn", "Chennai", "DELUXE", 4000, 3, 4.5));
        repo.addHotel(new Hotel("H104", "Sea View", "Mumbai", "DELUXE", 3500, 8, 4.9));

        System.out.println("========== HOTEL RECOMMENDATION ==========\n");

        System.out.print("Enter preferred hotel ID: ");
        String preferredHotelId = scanner.nextLine();
        System.out.print("Enter city: ");
        String city = scanner.nextLine();
        System.out.print("Enter maximum budget: ");
        double maxBudget = scanner.nextDouble();
        System.out.print("Enter minimum rating: ");
        double minRating = scanner.nextDouble();
        scanner.nextLine(); // Consume newline
        System.out.print("Enter required room type: ");
        String roomType = scanner.nextLine();

        HotelRequest request = new HotelRequest(preferredHotelId, city, maxBudget,
                minRating, roomType);

        System.out.println("\n========== HOTEL RECOMMENDATION ==========\n");
        System.out.println("Preferred Hotel: " + request.getPreferredHotelId());

        // Search for preferred hotel first using Optional
        Optional<Hotel> preferredHotel = repo.findById(request.getPreferredHotelId());

        // Check if preferred hotel is suitable using filter()
        boolean preferredSuitable = preferredHotel
                .filter(h -> h.getCity().equalsIgnoreCase(request.getCity()))
                .filter(h -> h.getPricePerNight() <= request.getMaximumBudget())
                .filter(h -> h.getRating() >= request.getMinimumRating())
                .filter(h -> h.getRoomType().equalsIgnoreCase(request.getRequiredRoomType()))
                .filter(h -> h.getAvailableRooms() > 0)
                .isPresent();

        if (preferredSuitable) {
            Hotel hotel = preferredHotel.get();
            System.out.println("Status: AVAILABLE");
            System.out.println("Recommended Hotel: " + hotel.getName());
            System.out.println("City: " + hotel.getCity());
            System.out.println("Room Type: " + hotel.getRoomType());
            System.out.println("Price: " + (int) hotel.getPricePerNight());
            System.out.println("Rating: " + hotel.getRating());
            System.out.println("Available Rooms: " + hotel.getAvailableRooms());
            System.out.println("Recommendation Status: PREFERRED HOTEL FOUND");
        } else {
            // Preferred hotel is unavailable or unsuitable
            if (preferredHotel.isPresent()) {
                Hotel h = preferredHotel.get();
                System.out.println("Status: UNAVAILABLE");
                // Determine reason
                if (!h.getCity().equalsIgnoreCase(request.getCity())) {
                    System.out.println("Reason: Hotel is in a different city.");
                } else if (h.getPricePerNight() > request.getMaximumBudget()) {
                    System.out.println("Reason: Price exceeds budget.");
                } else if (h.getRating() < request.getMinimumRating()) {
                    System.out.println("Reason: Rating below minimum requirement.");
                } else if (!h.getRoomType().equalsIgnoreCase(request.getRequiredRoomType())) {
                    System.out.println("Reason: Room type does not match.");
                } else if (h.getAvailableRooms() <= 0) {
                    System.out.println("Reason: No rooms available.");
                }
            } else {
                System.out.println("Status: UNAVAILABLE");
                System.out.println("Reason: Preferred hotel not found.");
            }

            System.out.println("Searching for alternatives...");

            // Java 8-compatible alternative to Optional.or()
            // Use orElseGet() for lazy fallback - only searches alternatives when needed
            Optional<Hotel> recommendedHotel = preferredHotel
                    .flatMap(h -> {
                        // Preferred hotel exists but is unsuitable, search alternatives
                        return findAlternativeHotel(repo, request);
                    })
                    .or(() -> {
                        // Preferred hotel doesn't exist at all, search alternatives
                        return findAlternativeHotel(repo, request);
                    });

            if (recommendedHotel.isPresent()) {
                Hotel hotel = recommendedHotel.get();
                System.out.println("Recommended Hotel: " + hotel.getName());
                System.out.println("City: " + hotel.getCity());
                System.out.println("Room Type: " + hotel.getRoomType());
                System.out.println("Price: " + (int) hotel.getPricePerNight());
                System.out.println("Rating: " + hotel.getRating());
                System.out.println("Available Rooms: " + hotel.getAvailableRooms());
                System.out.println("Recommendation Status: ALTERNATIVE FOUND");
            } else {
                System.out.println("Recommendation Status: NO SUITABLE HOTEL FOUND");
            }
        }

        System.out.println();
        scanner.close();
    }

    /**
     * Method to find alternative hotel matching customer requirements.
     * Uses Stream API to filter and select the best hotel.
     *
     * @param repo    - Hotel repository
     * @param request - Customer request with requirements
     * @return Optional<Hotel> - Best matching hotel or empty if none found
     */
    private static Optional<Hotel> findAlternativeHotel(HotelRepository repo, HotelRequest request) {
        return repo.getAllHotels().stream()
                // Filter: must be in same city
                .filter(h -> h.getCity().equalsIgnoreCase(request.getCity()))
                // Filter: must be within budget
                .filter(h -> h.getPricePerNight() <= request.getMaximumBudget())
                // Filter: must meet minimum rating
                .filter(h -> h.getRating() >= request.getMinimumRating())
                // Filter: must have required room type
                .filter(h -> h.getRoomType().equalsIgnoreCase(request.getRequiredRoomType()))
                // Filter: must have at least one available room
                .filter(h -> h.getAvailableRooms() > 0)
                // Exclude the preferred hotel
                .filter(h -> !h.getHotelId().equals(request.getPreferredHotelId()))
                // Select highest-rated; if tie, select cheaper
                .max(Comparator
                        .comparingDouble(Hotel::getRating)
                        .thenComparingDouble(Hotel::getPricePerNight));
    }
}
