
/*
Problem 4: Movie Ticket Booking & End-Time Calculator
Difficulty: Easy | Concepts: LocalDate, LocalTime, LocalDateTime, Duration
Scenario: A cinema booking platform calculates movie ending times, including next-day shows.
*/

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.LocalDateTime;
import java.time.Duration;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class MovieTicketBooking {

    // Formatters for parsing input and displaying output
    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd");
    private static final DateTimeFormatter TIME_FORMATTER = DateTimeFormatter.ofPattern("HH:mm");
    private static final DateTimeFormatter DISPLAY_DATE_FORMATTER = DateTimeFormatter.ofPattern("dd MMMM yyyy");
    private static final DateTimeFormatter DISPLAY_TIME_FORMATTER = DateTimeFormatter.ofPattern("hh:mm a");

    // Duration constraints: 1 to 300 minutes
    private static final int MIN_DURATION_MINUTES = 1;
    private static final int MAX_DURATION_MINUTES = 300;

    private String movieName;
    private LocalDate startingDate;
    private LocalTime startingTime;
    private int durationHours;
    private int durationMinutes;

    // Constructor initializes movie booking details
    public MovieTicketBooking(String movieName, LocalDate startingDate, LocalTime startingTime,
                              int durationHours, int durationMinutes) {
        this.movieName = movieName;
        this.startingDate = startingDate;
        this.startingTime = startingTime;
        this.durationHours = durationHours;
        this.durationMinutes = durationMinutes;
    }

    public String getMovieName() { return movieName; }
    public LocalDate getStartingDate() { return startingDate; }
    public LocalTime getStartingTime() { return startingTime; }
    public int getDurationHours() { return durationHours; }
    public int getDurationMinutes() { return durationMinutes; }

    // Validates movie name, date, time, and duration constraints
    public boolean isValid() {
        if (movieName == null || movieName.trim().isEmpty()) {
            System.out.println("Error: Movie name cannot be empty.");
            return false;
        }
        if (startingDate == null) {
            System.out.println("Error: Starting date is invalid.");
            return false;
        }
        if (startingTime == null) {
            System.out.println("Error: Starting time is invalid.");
            return false;
        }
        int totalMinutes = durationHours * 60 + durationMinutes;
        if (totalMinutes < MIN_DURATION_MINUTES || totalMinutes > MAX_DURATION_MINUTES) {
            System.out.println("Error: Invalid duration. Duration must be between 1 and 300 minutes.");
            return false;
        }
        if (durationHours < 0 || durationMinutes < 0 || durationMinutes >= 60) {
            System.out.println("Error: Hours must be non-negative and minutes must be between 0 and 59.");
            return false;
        }
        return true;
    }

    // Combines date and time into LocalDateTime, then adds duration
    public LocalDateTime calculateEndingDateTime() {
        LocalDateTime startDateTime = LocalDateTime.of(startingDate, startingTime);
        Duration duration = Duration.ofMinutes(durationHours * 60L + durationMinutes);
        return startDateTime.plus(duration);
    }

    // Determines if movie ends on the same day or a later day
    public boolean endsOnSameDay() {
        LocalDateTime endingDateTime = calculateEndingDateTime();
        return endingDateTime.toLocalDate().equals(startingDate);
    }

    // Displays the formatted movie schedule
    public void displaySchedule() {
        System.out.println("========== MOVIE SCHEDULE ==========");
        System.out.println();
        System.out.println("Movie Name: " + movieName);
        System.out.println("Starting Date: " + startingDate.format(DISPLAY_DATE_FORMATTER));
        System.out.println("Starting Time: " + startingTime.format(DISPLAY_TIME_FORMATTER));
        System.out.println("Movie Duration: " + durationHours + " Hours " + durationMinutes + " Minutes");

        LocalDateTime endingDateTime = calculateEndingDateTime();
        System.out.println("Ending Date: " + endingDateTime.toLocalDate().format(DISPLAY_DATE_FORMATTER));
        System.out.println("Ending Time: " + endingDateTime.toLocalTime().format(DISPLAY_TIME_FORMATTER));

        if (endsOnSameDay()) {
            System.out.println("Show Status: ENDS SAME DAY");
        } else {
            System.out.println("Show Status: ENDS NEXT DAY");
        }

        System.out.println();
        System.out.println("===================================");
    }

    // Main method: takes user input and displays movie schedule
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Movie Name: ");
        String movieName = scanner.nextLine().trim();

        LocalDate startingDate = null;
        while (startingDate == null) {
            System.out.print("Starting Date (yyyy-MM-dd): ");
            String dateInput = scanner.nextLine().trim();
            try {
                startingDate = LocalDate.parse(dateInput, DATE_FORMATTER);
            } catch (DateTimeParseException e) {
                System.out.println("Invalid date format. Please use yyyy-MM-dd.");
            }
        }

        LocalTime startingTime = null;
        while (startingTime == null) {
            System.out.print("Starting Time (HH:mm): ");
            String timeInput = scanner.nextLine().trim();
            try {
                startingTime = LocalTime.parse(timeInput, TIME_FORMATTER);
            } catch (DateTimeParseException e) {
                System.out.println("Invalid time format. Please use HH:mm.");
            }
        }

        int durationHours = -1;
        while (durationHours < 0) {
            System.out.print("Duration Hours: ");
            try {
                durationHours = Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number.");
                durationHours = -1;
            }
        }

        int durationMinutes = -1;
        while (durationMinutes < 0) {
            System.out.print("Duration Minutes: ");
            try {
                durationMinutes = Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number.");
                durationMinutes = -1;
            }
        }

        scanner.close();

        MovieTicketBooking booking = new MovieTicketBooking(movieName, startingDate, startingTime, durationHours, durationMinutes);

        if (booking.isValid()) {
            booking.displaySchedule();
        }
    }
}
