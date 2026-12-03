
/*
Problem 10: Smart Railway Reservation & Multi-Train Journey Planner
Difficulty: Hard | Concepts: LocalDateTime, Duration, Comparator, List
Scenario: A passenger plans a multi-train journey with connection validation and duration calculation.
*/

import java.time.LocalDateTime;
import java.time.Duration;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;
import java.util.Set;

// Represents a single train schedule with stations and date-times
class TrainSchedule {
    private String trainNumber;
    private String trainName;
    private String departureStation;
    private String arrivalStation;
    private LocalDateTime departureDateTime;
    private LocalDateTime arrivalDateTime;

    // Constructor initializes train schedule details
    public TrainSchedule(String trainNumber, String trainName, String departureStation,
                         String arrivalStation, LocalDateTime departureDateTime, LocalDateTime arrivalDateTime) {
        this.trainNumber = trainNumber;
        this.trainName = trainName;
        this.departureStation = departureStation;
        this.arrivalStation = arrivalStation;
        this.departureDateTime = departureDateTime;
        this.arrivalDateTime = arrivalDateTime;
    }

    public String getTrainNumber() { return trainNumber; }
    public String getTrainName() { return trainName; }
    public String getDepartureStation() { return departureStation; }
    public String getArrivalStation() { return arrivalStation; }
    public LocalDateTime getDepartureDateTime() { return departureDateTime; }
    public LocalDateTime getArrivalDateTime() { return arrivalDateTime; }

    // Calculates train travel duration
    public Duration getTrainDuration() {
        return Duration.between(departureDateTime, arrivalDateTime);
    }

    // Validates train schedule data
    public boolean isValid() {
        if (trainNumber == null || trainNumber.trim().isEmpty()) return false;
        if (trainName == null || trainName.trim().isEmpty()) return false;
        if (departureStation == null || departureStation.trim().isEmpty()) return false;
        if (arrivalStation == null || arrivalStation.trim().isEmpty()) return false;
        if (departureDateTime == null || arrivalDateTime == null) return false;
        return !arrivalDateTime.isBefore(departureDateTime);
    }
}

public class RailwayReservation {

    // Formatters for parsing input and displaying output
    private static final DateTimeFormatter INPUT_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
    private static final DateTimeFormatter DISPLAY_FORMATTER = DateTimeFormatter.ofPattern("dd-MMM-yyyy HH:mm");

    // Business constraints
    private static final int MAX_TRAINS = 10;
    private static final long MIN_CONNECTION_MINUTES = 30;
    private static final long MAX_CONNECTION_MINUTES = 360;

    private String passengerName;
    private String sourceStation;
    private String destinationStation;
    private LocalDateTime journeyDate;
    private List<TrainSchedule> trains;

    // Constructor initializes journey details
    public RailwayReservation(String passengerName, String sourceStation,
                              String destinationStation, LocalDateTime journeyDate) {
        this.passengerName = passengerName;
        this.sourceStation = sourceStation;
        this.destinationStation = destinationStation;
        this.journeyDate = journeyDate;
        this.trains = new ArrayList<>();
    }

    public String getPassengerName() { return passengerName; }
    public String getSourceStation() { return sourceStation; }
    public String getDestinationStation() { return destinationStation; }
    public List<TrainSchedule> getTrains() { return trains; }

    // Adds a train to the journey
    public void addTrain(TrainSchedule train) {
        trains.add(train);
    }

    // Validates the complete journey: station continuity, connection gaps, uniqueness
    public boolean validateJourney() {
        if (trains.isEmpty()) {
            System.out.println("Error: No trains in journey.");
            return false;
        }

        Set<String> trainNumbers = new java.util.HashSet<>();
        for (TrainSchedule train : trains) {
            if (!train.isValid()) {
                System.out.println("Error: Invalid schedule for train " + train.getTrainNumber());
                return false;
            }
            // Check for duplicate train numbers
            if (!trainNumbers.add(train.getTrainNumber())) {
                System.out.println("Error: Duplicate train number " + train.getTrainNumber());
                return false;
            }
        }

        // First train must depart from the requested source
        if (!trains.get(0).getDepartureStation().equalsIgnoreCase(sourceStation)) {
            System.out.println("Error: First train does not depart from requested source " + sourceStation);
            return false;
        }

        // Final train must reach the requested destination
        if (!trains.get(trains.size() - 1).getArrivalStation().equalsIgnoreCase(destinationStation)) {
            System.out.println("Error: Final train does not reach requested destination " + destinationStation);
            return false;
        }

        // Validate each connection: station continuity and gap between 30 min and 6 hours
        for (int i = 1; i < trains.size(); i++) {
            TrainSchedule prev = trains.get(i - 1);
            TrainSchedule curr = trains.get(i);

            if (!curr.getDepartureStation().equalsIgnoreCase(prev.getArrivalStation())) {
                System.out.println("Error: Next train departs from another station. Invalid route.");
                return false;
            }

            long gapMinutes = Duration.between(prev.getArrivalDateTime(), curr.getDepartureDateTime()).toMinutes();
            if (gapMinutes < MIN_CONNECTION_MINUTES || gapMinutes > MAX_CONNECTION_MINUTES) {
                System.out.println("Error: Invalid connection gap between " + prev.getTrainNumber() + " and " + curr.getTrainNumber());
                return false;
            }
        }

        return true;
    }

    // Displays the complete journey itinerary with durations
    public void displayItinerary() {
        System.out.println("========== JOURNEY ITINERARY ==========");
        System.out.println();
        System.out.println("Passenger: " + passengerName);
        System.out.println("Source: " + sourceStation);
        System.out.println("Destination: " + destinationStation);

        if (!validateJourney()) {
            System.out.println("Journey Status: INVALID");
            System.out.println();
            System.out.println("=======================================");
            return;
        }

        System.out.println("Journey Status: VALID");
        System.out.println();

        Duration totalTrainDuration = Duration.ZERO;
        Duration totalWaitingDuration = Duration.ZERO;

        for (int i = 0; i < trains.size(); i++) {
            TrainSchedule train = trains.get(i);
            System.out.println("Train " + (i + 1) + ": " + train.getTrainName() + " (" + train.getTrainNumber() + ")");
            System.out.println(train.getDepartureStation() + " -> " + train.getArrivalStation());
            System.out.println("Departure: " + train.getDepartureDateTime().format(DISPLAY_FORMATTER));
            System.out.println("Arrival:   " + train.getArrivalDateTime().format(DISPLAY_FORMATTER));

            Duration trainDuration = train.getTrainDuration();
            long trainHours = trainDuration.toHours();
            System.out.println("Train Duration: " + trainHours + " Hours");
            totalTrainDuration = totalTrainDuration.plus(trainDuration);

            if (i < trains.size() - 1) {
                TrainSchedule next = trains.get(i + 1);
                Duration waiting = Duration.between(train.getArrivalDateTime(), next.getDepartureDateTime());
                long waitingHours = waiting.toHours();
                System.out.println();
                System.out.println("Waiting at " + train.getArrivalStation() + ": " + waitingHours + " Hour");
                totalWaitingDuration = totalWaitingDuration.plus(waiting);
            }
            System.out.println();
        }

        long totalTrainHours = totalTrainDuration.toHours();
        long totalWaitingHours = totalWaitingDuration.toHours();
        long totalJourneyHours = totalTrainHours + totalWaitingHours;

        System.out.println("Total Train Duration: " + totalTrainHours + " Hours");
        System.out.println("Total Waiting Time: " + totalWaitingHours + " Hours");
        System.out.println("Total Journey Duration: " + totalJourneyHours + " Hours");
        System.out.println("Journey Status: COMPLETED");

        System.out.println();
        System.out.println("=======================================");
    }

    // Main method: takes user input for journey and trains, displays itinerary
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Passenger Name: ");
        String passengerName = scanner.nextLine().trim();

        System.out.print("Source Station: ");
        String sourceStation = scanner.nextLine().trim();

        System.out.print("Destination Station: ");
        String destinationStation = scanner.nextLine().trim();

        LocalDateTime journeyDate = null;
        while (journeyDate == null) {
            System.out.print("Journey Date (yyyy-MM-dd HH:mm): ");
            String dateInput = scanner.nextLine().trim();
            try {
                journeyDate = LocalDateTime.parse(dateInput, INPUT_FORMATTER);
            } catch (DateTimeParseException e) {
                System.out.println("Invalid date-time format. Please use yyyy-MM-dd HH:mm.");
            }
        }

        RailwayReservation reservation = new RailwayReservation(passengerName, sourceStation, destinationStation, journeyDate);

        System.out.print("Number of Trains: ");
        int numTrains = 0;
        try {
            numTrains = Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            numTrains = 0;
        }

        // Read each train schedule
        for (int i = 0; i < numTrains; i++) {
            System.out.println("Train " + (i + 1) + ":");
            System.out.print("  Train Number: ");
            String trainNumber = scanner.nextLine().trim();
            System.out.print("  Train Name: ");
            String trainName = scanner.nextLine().trim();
            System.out.print("  From: ");
            String from = scanner.nextLine().trim();
            System.out.print("  To: ");
            String to = scanner.nextLine().trim();

            LocalDateTime departure = null;
            while (departure == null) {
                System.out.print("  Departure (yyyy-MM-dd HH:mm): ");
                String depInput = scanner.nextLine().trim();
                try {
                    departure = LocalDateTime.parse(depInput, INPUT_FORMATTER);
                } catch (DateTimeParseException e) {
                    System.out.println("  Invalid date-time format. Please use yyyy-MM-dd HH:mm.");
                }
            }

            LocalDateTime arrival = null;
            while (arrival == null) {
                System.out.print("  Arrival (yyyy-MM-dd HH:mm): ");
                String arrInput = scanner.nextLine().trim();
                try {
                    arrival = LocalDateTime.parse(arrInput, INPUT_FORMATTER);
                } catch (DateTimeParseException e) {
                    System.out.println("  Invalid date-time format. Please use yyyy-MM-dd HH:mm.");
                }
            }

            TrainSchedule train = new TrainSchedule(trainNumber, trainName, from, to, departure, arrival);
            reservation.addTrain(train);
        }

        scanner.close();

        reservation.displayItinerary();
    }
}
