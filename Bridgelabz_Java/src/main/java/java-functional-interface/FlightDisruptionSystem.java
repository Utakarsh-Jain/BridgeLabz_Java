
/*
Problem 10: Intelligent Flight Disruption and Passenger Reallocation System
Industry: Aviation
Difficulty: Hard
Functional concepts: Custom Functional Interfaces, BiFunction, Predicate, Comparator, BinaryOperator,
                     Supplier, Function Composition, Optional, Stream API
Scenario: An airline wants an automated passenger reallocation system for cancelled flights.
All inputs are taken from the user.
*/

import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Scanner;
import java.util.Set;
import java.util.function.BiFunction;
import java.util.function.BinaryOperator;
import java.util.function.BiPredicate;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;
import java.util.stream.Collectors;

// Data model: Passenger
class Passenger {
    private final String passengerId;
    private final String originalFlightId;
    private final String sourceAirport;
    private final String destinationAirport;
    private final LocalDateTime departureTime;
    private final LocalDateTime arrivalTime;
    private final String ticketCategory; // ECONOMY, BUSINESS, FIRST
    private final boolean hasConnectingFlight;
    private final int checkedInBags;
    private final int maxAcceptableDelayMinutes;
    private final boolean originalFlightCancelledWithin2Hours;

    public Passenger(String passengerId, String originalFlightId, String sourceAirport,
                     String destinationAirport, LocalDateTime departureTime, LocalDateTime arrivalTime,
                     String ticketCategory, boolean hasConnectingFlight, int checkedInBags,
                     int maxAcceptableDelayMinutes, boolean originalFlightCancelledWithin2Hours) {
        this.passengerId = passengerId;
        this.originalFlightId = originalFlightId;
        this.sourceAirport = sourceAirport;
        this.destinationAirport = destinationAirport;
        this.departureTime = departureTime;
        this.arrivalTime = arrivalTime;
        this.ticketCategory = ticketCategory;
        this.hasConnectingFlight = hasConnectingFlight;
        this.checkedInBags = checkedInBags;
        this.maxAcceptableDelayMinutes = maxAcceptableDelayMinutes;
        this.originalFlightCancelledWithin2Hours = originalFlightCancelledWithin2Hours;
    }

    public String getPassengerId() { return passengerId; }
    public String getOriginalFlightId() { return originalFlightId; }
    public String getSourceAirport() { return sourceAirport; }
    public String getDestinationAirport() { return destinationAirport; }
    public LocalDateTime getDepartureTime() { return departureTime; }
    public LocalDateTime getArrivalTime() { return arrivalTime; }
    public String getTicketCategory() { return ticketCategory; }
    public boolean hasConnectingFlight() { return hasConnectingFlight; }
    public int getCheckedInBags() { return checkedInBags; }
    public int getMaxAcceptableDelayMinutes() { return maxAcceptableDelayMinutes; }
    public boolean isOriginalFlightCancelledWithin2Hours() { return originalFlightCancelledWithin2Hours; }
}

// Data model: Flight
class Flight {
    private final String flightId;
    private final String sourceAirport;
    private final String destinationAirport;
    private final LocalDateTime departureTime;
    private final LocalDateTime arrivalTime;
    private int availableSeats; // mutable for allocation
    private final int maximumBaggageCapacity;
    private final String flightStatus; // ACTIVE, CANCELLED, DELAYED

    public Flight(String flightId, String sourceAirport, String destinationAirport,
                  LocalDateTime departureTime, LocalDateTime arrivalTime, int availableSeats,
                  int maximumBaggageCapacity, String flightStatus) {
        this.flightId = flightId;
        this.sourceAirport = sourceAirport;
        this.destinationAirport = destinationAirport;
        this.departureTime = departureTime;
        this.arrivalTime = arrivalTime;
        this.availableSeats = availableSeats;
        this.maximumBaggageCapacity = maximumBaggageCapacity;
        this.flightStatus = flightStatus;
    }

    public String getFlightId() { return flightId; }
    public String getSourceAirport() { return sourceAirport; }
    public String getDestinationAirport() { return destinationAirport; }
    public LocalDateTime getDepartureTime() { return departureTime; }
    public LocalDateTime getArrivalTime() { return arrivalTime; }
    public int getAvailableSeats() { return availableSeats; }
    public void setAvailableSeats(int availableSeats) { this.availableSeats = availableSeats; }
    public int getMaximumBaggageCapacity() { return maximumBaggageCapacity; }
    public String getFlightStatus() { return flightStatus; }
}

// Reallocation record
class Reallocation {
    private final String passengerId;
    private final String originalFlightId;
    private final String alternativeFlightId;
    private final String status;

    public Reallocation(String passengerId, String originalFlightId, String alternativeFlightId, String status) {
        this.passengerId = passengerId;
        this.originalFlightId = originalFlightId;
        this.alternativeFlightId = alternativeFlightId;
        this.status = status;
    }

    public String getPassengerId() { return passengerId; }
    public String getOriginalFlightId() { return originalFlightId; }
    public String getAlternativeFlightId() { return alternativeFlightId; }
    public String getStatus() { return status; }
}

// Stage 1 – Prioritization: Custom functional interface returning priority score
@FunctionalInterface
interface PassengerPriorityPolicy {
    int calculateScore(Passenger passenger);
}

// Stage 2 – Flight matching: Custom functional interface returning suitability boolean
@FunctionalInterface
interface FlightMatcher {
    boolean isSuitable(Passenger passenger, Flight flight);
}

public class FlightDisruptionSystem {

    // Shared flight list (mutable for seat allocation)
    public static List<Flight> allFlights = new ArrayList<>();

    // Stage 1: Priority score: FIRST=100, BUSINESS=70, ECONOMY=40.
    // Add 30 for connecting flights, 20 if cancelled within 2 hours.
    public static final PassengerPriorityPolicy PRIORITY_POLICY = passenger -> {
        int score;
        switch (passenger.getTicketCategory().toUpperCase()) {
            case "FIRST": score = 100; break;
            case "BUSINESS": score = 70; break;
            default: score = 40; // ECONOMY
        }
        if (passenger.hasConnectingFlight()) score += 30;
        if (passenger.isOriginalFlightCancelledWithin2Hours()) score += 20;
        return score;
    };

    // Comparator: Sort descending by priority score
    public static final Comparator<Passenger> PASSENGER_COMPARATOR =
        (p1, p2) -> Integer.compare(PRIORITY_POLICY.calculateScore(p2), PRIORITY_POLICY.calculateScore(p1));

    // Stage 2: Flight matcher
    public static final FlightMatcher FLIGHT_MATCHER = (passenger, flight) ->
        passenger.getSourceAirport().equalsIgnoreCase(flight.getSourceAirport()) &&
        passenger.getDestinationAirport().equalsIgnoreCase(flight.getDestinationAirport()) &&
        "ACTIVE".equalsIgnoreCase(flight.getFlightStatus()) &&
        flight.getDepartureTime().isAfter(LocalDateTime.now()) &&
        Duration.between(passenger.getDepartureTime(), flight.getDepartureTime()).abs().toMinutes()
            <= passenger.getMaxAcceptableDelayMinutes() &&
        !flight.getArrivalTime().isAfter(
            passenger.getArrivalTime().plusMinutes(passenger.getMaxAcceptableDelayMinutes())) &&
        !flight.getFlightId().equalsIgnoreCase(passenger.getOriginalFlightId());

    // Stage 3: Seat and baggage validation: BiPredicate<Passenger, Flight>
    public static final BiPredicate<Passenger, Flight> SEAT_AND_BAGGAGE_VALID = (passenger, flight) ->
        flight.getAvailableSeats() > 0 &&
        passenger.getCheckedInBags() <= flight.getMaximumBaggageCapacity();

    // Stage 4: Flight selection: Function<Passenger, List<Flight>> to find suitable alternatives
    public static final Function<Passenger, List<Flight>> SUITABLE_FLIGHTS_FINDER =
        passenger -> allFlights.stream()
            .filter(flight -> FLIGHT_MATCHER.isSuitable(passenger, flight))
            .filter(flight -> SEAT_AND_BAGGAGE_VALID.test(passenger, flight))
            .collect(Collectors.toList());

    // BinaryOperator: Select best flight: earliest arrival, then earliest departure, then highest remaining seats
    public static final BinaryOperator<Flight> BEST_FLIGHT_SELECTOR =
        (f1, f2) -> {
            int arrivalCompare = f1.getArrivalTime().compareTo(f2.getArrivalTime());
            if (arrivalCompare != 0) return arrivalCompare < 0 ? f1 : f2;
            int departureCompare = f1.getDepartureTime().compareTo(f2.getDepartureTime());
            if (departureCompare != 0) return departureCompare < 0 ? f1 : f2;
            return f2.getAvailableSeats() > f1.getAvailableSeats() ? f2 : f1;
        };

    // Supplier: Generate unique reallocation reference
    public static final Supplier<String> REALLOCATION_REFERENCE_SUPPLIER = () -> {
        int ref = (int) (Math.random() * 9000) + 1000;
        return "REF-" + ref;
    };

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

        List<Passenger> passengers = new ArrayList<>();

        System.out.print("Enter number of passengers: ");
        int n = scanner.nextInt();
        scanner.nextLine();

        for (int i = 0; i < n; i++) {
            System.out.println("\nPassenger " + (i + 1) + ":");
            System.out.print("Enter Passenger ID: ");
            String passengerId = scanner.nextLine();
            System.out.print("Enter Original Flight ID: ");
            String originalFlightId = scanner.nextLine();
            System.out.print("Enter Source Airport: ");
            String sourceAirport = scanner.nextLine();
            System.out.print("Enter Destination Airport: ");
            String destinationAirport = scanner.nextLine();
            System.out.print("Enter Departure Time (yyyy-MM-dd HH:mm): ");
            LocalDateTime departureTime = LocalDateTime.parse(scanner.nextLine(), formatter);
            System.out.print("Enter Arrival Time (yyyy-MM-dd HH:mm): ");
            LocalDateTime arrivalTime = LocalDateTime.parse(scanner.nextLine(), formatter);
            System.out.print("Enter Ticket Category (ECONOMY/BUSINESS/FIRST): ");
            String ticketCategory = scanner.nextLine();
            System.out.print("Has Connecting Flight? (true/false): ");
            boolean hasConnectingFlight = scanner.nextBoolean();
            System.out.print("Enter Number of Checked-in Bags: ");
            int checkedInBags = scanner.nextInt();
            System.out.print("Enter Max Acceptable Delay Minutes: ");
            int maxAcceptableDelayMinutes = scanner.nextInt();
            System.out.print("Was Original Flight Cancelled Within 2 Hours? (true/false): ");
            boolean originalFlightCancelledWithin2Hours = scanner.nextBoolean();
            scanner.nextLine();

            passengers.add(new Passenger(passengerId, originalFlightId, sourceAirport,
                destinationAirport, departureTime, arrivalTime, ticketCategory,
                hasConnectingFlight, checkedInBags, maxAcceptableDelayMinutes,
                originalFlightCancelledWithin2Hours));
        }

        System.out.print("Enter number of alternative flights: ");
        int numFlights = scanner.nextInt();
        scanner.nextLine();

        for (int i = 0; i < numFlights; i++) {
            System.out.println("\nFlight " + (i + 1) + ":");
            System.out.print("Enter Flight ID: ");
            String flightId = scanner.nextLine();
            System.out.print("Enter Source Airport: ");
            String sourceAirport = scanner.nextLine();
            System.out.print("Enter Destination Airport: ");
            String destinationAirport = scanner.nextLine();
            System.out.print("Enter Departure Time (yyyy-MM-dd HH:mm): ");
            LocalDateTime departureTime = LocalDateTime.parse(scanner.nextLine(), formatter);
            System.out.print("Enter Arrival Time (yyyy-MM-dd HH:mm): ");
            LocalDateTime arrivalTime = LocalDateTime.parse(scanner.nextLine(), formatter);
            System.out.print("Enter Available Seats: ");
            int availableSeats = scanner.nextInt();
            System.out.print("Enter Maximum Baggage Capacity: ");
            int maximumBaggageCapacity = scanner.nextInt();
            scanner.nextLine();
            System.out.print("Enter Flight Status (ACTIVE/CANCELLED/DELAYED): ");
            String flightStatus = scanner.nextLine();

            allFlights.add(new Flight(flightId, sourceAirport, destinationAirport,
                departureTime, arrivalTime, availableSeats, maximumBaggageCapacity, flightStatus));
        }

        System.out.println("\n========== FLIGHT DISRUPTION REPORT ==========");
        System.out.println();

        // Sort passengers by priority
        List<Passenger> sortedPassengers = new ArrayList<>(passengers);
        sortedPassengers.sort(PASSENGER_COMPARATOR);

        Map<String, Integer> flightAllocationCounts = new HashMap<>();
        int totalReallocated = 0;
        int totalManualAssistance = 0;
        Set<String> processedPassengers = new HashSet<>();

        for (Passenger passenger : sortedPassengers) {
            if (processedPassengers.contains(passenger.getPassengerId())) {
                continue;
            }
            processedPassengers.add(passenger.getPassengerId());

            int priorityScore = PRIORITY_POLICY.calculateScore(passenger);
            List<Flight> suitable = SUITABLE_FLIGHTS_FINDER.apply(passenger);

            Flight bestFlight = suitable.stream()
                .reduce(BEST_FLIGHT_SELECTOR)
                .orElse(null);

            if (bestFlight != null && bestFlight.getAvailableSeats() > 0) {
                // Stage 5: Seat allocation - decrease available seats
                bestFlight.setAvailableSeats(bestFlight.getAvailableSeats() - 1);

                System.out.println("Passenger: " + passenger.getPassengerId());
                System.out.println("Original Flight: " + passenger.getOriginalFlightId());
                System.out.println("Priority Score: " + priorityScore);
                System.out.println("Alternative Flight: " + bestFlight.getFlightId());
                System.out.println("Status: REALLOCATED");
                System.out.println();

                flightAllocationCounts.merge(bestFlight.getFlightId(), 1, Integer::sum);
                totalReallocated++;
            } else {
                System.out.println("Passenger: " + passenger.getPassengerId());
                System.out.println("Original Flight: " + passenger.getOriginalFlightId());
                System.out.println("Priority Score: " + priorityScore);
                System.out.println("Alternative Flight: NOT AVAILABLE");
                System.out.println("Status: MANUAL ASSISTANCE REQUIRED");
                System.out.println();

                totalManualAssistance++;
            }
        }

        System.out.println("========== FLIGHT CAPACITY SUMMARY ==========");
        for (Flight flight : allFlights) {
            System.out.println("Flight " + flight.getFlightId());
            System.out.println("Initially Available Seats: " + (flight.getAvailableSeats() +
                flightAllocationCounts.getOrDefault(flight.getFlightId(), 0)));
            System.out.println("Allocated Passengers: " + flightAllocationCounts.getOrDefault(flight.getFlightId(), 0));
            System.out.println("Remaining Seats: " + flight.getAvailableSeats());
            System.out.println();
        }

        int totalPassengers = passengers.size();
        System.out.println("Total Passengers: " + totalPassengers);
        System.out.println("Successfully Reallocated: " + totalReallocated);
        System.out.println("Manual Assistance Required: " + totalManualAssistance);
        System.out.println();
        System.out.println("=============================================");
        scanner.close();
    }
}
