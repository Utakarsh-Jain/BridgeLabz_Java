
/*
Problem 7: International Flight Schedule & Time Zone Converter
Difficulty: Medium | Concepts: ZonedDateTime, ZoneId, Instant, Duration, DateTimeFormatter
Scenario: An international airline calculates arrival times in destination time zones.
*/

import java.time.ZonedDateTime;
import java.time.ZoneId;
import java.time.Instant;
import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class FlightSchedule {

    // Formatters for parsing input and displaying output
    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd");
    private static final DateTimeFormatter TIME_FORMATTER = DateTimeFormatter.ofPattern("HH:mm");
    private static final DateTimeFormatter DISPLAY_DATE_FORMATTER = DateTimeFormatter.ofPattern("dd MMMM yyyy");
    private static final DateTimeFormatter DISPLAY_TIME_FORMATTER = DateTimeFormatter.ofPattern("hh:mm a");

    // Duration constraints: 30 minutes to 24 hours
    private static final int MIN_DURATION_MINUTES = 30;
    private static final int MAX_DURATION_MINUTES = 1440;

    private String flightNumber;
    private String departureCity;
    private ZoneId departureZone;
    private LocalDate departureDate;
    private LocalTime departureTime;
    private String destinationCity;
    private ZoneId destinationZone;
    private int durationHours;
    private int durationMinutes;

    // Constructor initializes flight details
    public FlightSchedule(String flightNumber, String departureCity, ZoneId departureZone,
                          LocalDate departureDate, LocalTime departureTime,
                          String destinationCity, ZoneId destinationZone,
                          int durationHours, int durationMinutes) {
        this.flightNumber = flightNumber;
        this.departureCity = departureCity;
        this.departureZone = departureZone;
        this.departureDate = departureDate;
        this.departureTime = departureTime;
        this.destinationCity = destinationCity;
        this.destinationZone = destinationZone;
        this.durationHours = durationHours;
        this.durationMinutes = durationMinutes;
    }

    public String getFlightNumber() { return flightNumber; }
    public String getDepartureCity() { return departureCity; }
    public ZoneId getDepartureZone() { return departureZone; }
    public LocalDate getDepartureDate() { return departureDate; }
    public LocalTime getDepartureTime() { return departureTime; }
    public String getDestinationCity() { return destinationCity; }
    public ZoneId getDestinationZone() { return destinationZone; }
    public int getDurationHours() { return durationHours; }
    public int getDurationMinutes() { return durationMinutes; }

    // Validates all flight inputs including time zone IDs and duration
    public boolean isValid() {
        if (flightNumber == null || flightNumber.trim().isEmpty()) {
            System.out.println("Error: Flight number cannot be empty.");
            return false;
        }
        if (departureCity == null || departureCity.trim().isEmpty()) {
            System.out.println("Error: Departure city cannot be empty.");
            return false;
        }
        if (departureZone == null) {
            System.out.println("Error: Invalid departure time zone.");
            return false;
        }
        if (departureDate == null) {
            System.out.println("Error: Departure date is invalid.");
            return false;
        }
        if (departureTime == null) {
            System.out.println("Error: Departure time is invalid.");
            return false;
        }
        if (destinationCity == null || destinationCity.trim().isEmpty()) {
            System.out.println("Error: Destination city cannot be empty.");
            return false;
        }
        if (destinationZone == null) {
            System.out.println("Error: Invalid destination time zone.");
            return false;
        }
        int totalMinutes = durationHours * 60 + durationMinutes;
        if (totalMinutes < MIN_DURATION_MINUTES || totalMinutes > MAX_DURATION_MINUTES) {
            System.out.println("Error: Invalid duration. Flight duration must be between 30 minutes and 24 hours.");
            return false;
        }
        return true;
    }

    // Creates ZonedDateTime from departure date, time, and zone
    public ZonedDateTime getDepartureZonedDateTime() {
        return ZonedDateTime.of(departureDate, departureTime, departureZone);
    }

    // Converts departure to an Instant (global timeline point)
    public Instant getDepartureInstant() {
        return getDepartureZonedDateTime().toInstant();
    }

    // Adds flight duration to departure instant to get arrival instant
    public Instant getArrivalInstant() {
        Duration duration = Duration.ofMinutes(durationHours * 60L + durationMinutes);
        return getDepartureInstant().plus(duration);
    }

    // Converts arrival instant to destination local time zone
    public ZonedDateTime getArrivalZonedDateTime() {
        return getArrivalInstant().atZone(destinationZone);
    }

    // Checks if arrival is on a different day than departure
    public boolean isArrivalNextDay() {
        return !getArrivalZonedDateTime().toLocalDate().equals(getDepartureZonedDateTime().toLocalDate());
    }

    // Displays the formatted flight details
    public void displayDetails() {
        System.out.println("========== FLIGHT DETAILS ==========");
        System.out.println();
        System.out.println("Flight Number: " + flightNumber);
        System.out.println();
        System.out.println("Departure:");
        System.out.println("City: " + departureCity);
        System.out.println("Date: " + departureDate.format(DISPLAY_DATE_FORMATTER));
        System.out.println("Time: " + departureTime.format(DISPLAY_TIME_FORMATTER));
        System.out.println("Time Zone: " + departureZone);
        System.out.println();
        System.out.println("Arrival:");
        System.out.println("City: " + destinationCity);
        System.out.println("Date: " + getArrivalZonedDateTime().toLocalDate().format(DISPLAY_DATE_FORMATTER));
        System.out.println("Time: " + getArrivalZonedDateTime().toLocalTime().format(DISPLAY_TIME_FORMATTER));
        System.out.println("Time Zone: " + destinationZone);
        System.out.println();
        System.out.println("Flight Duration: " + durationHours + " Hours " + durationMinutes + " Minutes");
        if (isArrivalNextDay()) {
            System.out.println("Arrival Status: NEXT DAY");
        } else {
            System.out.println("Arrival Status: SAME DAY");
        }

        System.out.println();
        System.out.println("====================================");
    }

    // Main method: takes user input and displays flight details
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Flight Number: ");
        String flightNumber = scanner.nextLine().trim();

        System.out.print("Departure City: ");
        String departureCity = scanner.nextLine().trim();

        ZoneId departureZone = null;
        while (departureZone == null) {
            System.out.print("Departure Zone (e.g., Asia/Kolkata): ");
            String zoneInput = scanner.nextLine().trim();
            try {
                departureZone = ZoneId.of(zoneInput);
            } catch (Exception e) {
                System.out.println("Invalid time zone ID. Please use a valid IANA time zone ID.");
            }
        }

        LocalDate departureDate = null;
        while (departureDate == null) {
            System.out.print("Departure Date (yyyy-MM-dd): ");
            String dateInput = scanner.nextLine().trim();
            try {
                departureDate = LocalDate.parse(dateInput, DATE_FORMATTER);
            } catch (DateTimeParseException e) {
                System.out.println("Invalid date format. Please use yyyy-MM-dd.");
            }
        }

        LocalTime departureTime = null;
        while (departureTime == null) {
            System.out.print("Departure Time (HH:mm): ");
            String timeInput = scanner.nextLine().trim();
            try {
                departureTime = LocalTime.parse(timeInput, TIME_FORMATTER);
            } catch (DateTimeParseException e) {
                System.out.println("Invalid time format. Please use HH:mm.");
            }
        }

        System.out.print("Destination City: ");
        String destinationCity = scanner.nextLine().trim();

        ZoneId destinationZone = null;
        while (destinationZone == null) {
            System.out.print("Destination Zone (e.g., Europe/London): ");
            String zoneInput = scanner.nextLine().trim();
            try {
                destinationZone = ZoneId.of(zoneInput);
            } catch (Exception e) {
                System.out.println("Invalid time zone ID. Please use a valid IANA time zone ID.");
            }
        }

        int durationHours = -1;
        while (durationHours < 0) {
            System.out.print("Flight Duration Hours: ");
            try {
                durationHours = Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number.");
                durationHours = -1;
            }
        }

        int durationMinutes = -1;
        while (durationMinutes < 0) {
            System.out.print("Flight Duration Minutes: ");
            try {
                durationMinutes = Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number.");
                durationMinutes = -1;
            }
        }

        scanner.close();

        FlightSchedule flight = new FlightSchedule(flightNumber, departureCity, departureZone,
                departureDate, departureTime, destinationCity, destinationZone,
                durationHours, durationMinutes);

        if (flight.isValid()) {
            flight.displayDetails();
        }
    }
}
