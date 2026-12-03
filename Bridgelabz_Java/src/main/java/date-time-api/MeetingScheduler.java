
/*
Problem 8: Corporate Meeting Scheduler & Conflict Detection
Difficulty: Medium | Concepts: LocalDateTime, LocalTime, Duration, Comparator, List
Scenario: A company scheduler prevents overlapping meetings while allowing back-to-back bookings.
*/

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.LocalDateTime;
import java.time.Duration;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

// Represents a single meeting with title, start, and end date-time
class Meeting {
    private String title;
    private LocalDateTime startDateTime;
    private LocalDateTime endDateTime;

    public Meeting(String title, LocalDateTime startDateTime, LocalDateTime endDateTime) {
        this.title = title;
        this.startDateTime = startDateTime;
        this.endDateTime = endDateTime;
    }

    public String getTitle() { return title; }
    public LocalDateTime getStartDateTime() { return startDateTime; }
    public LocalDateTime getEndDateTime() { return endDateTime; }

    // Two meetings overlap when each starts before the other ends (endpoints touching = no conflict)
    public boolean overlaps(Meeting other) {
        return this.startDateTime.isBefore(other.endDateTime) && other.startDateTime.isBefore(this.endDateTime);
    }

    // Returns meeting duration
    public Duration getDuration() {
        return Duration.between(startDateTime, endDateTime);
    }

    @Override
    public String toString() {
        DateTimeFormatter timeFormatter = DateTimeFormatter.ofPattern("HH:mm");
        return title + " " + startDateTime.toLocalTime().format(timeFormatter) + " - " + endDateTime.toLocalTime().format(timeFormatter);
    }
}

public class MeetingScheduler {

    // Formatters for parsing input and displaying output
    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd");
    private static final DateTimeFormatter TIME_FORMATTER = DateTimeFormatter.ofPattern("HH:mm");
    private static final DateTimeFormatter DISPLAY_DATE_FORMATTER = DateTimeFormatter.ofPattern("dd MMMM yyyy");

    // Working hours: 09:00 to 18:00
    private static final LocalTime WORK_START = LocalTime.of(9, 0);
    private static final LocalTime WORK_END = LocalTime.of(18, 0);

    // Meeting duration constraints: 15 minutes to 8 hours
    private static final int MIN_DURATION_MINUTES = 15;
    private static final int MAX_DURATION_MINUTES = 480;
    private static final int MAX_MEETINGS = 20;

    private String employeeId;
    private String employeeName;
    private LocalDate meetingDate;
    private List<Meeting> meetings;

    // Constructor initializes scheduler for an employee on a given date
    public MeetingScheduler(String employeeId, String employeeName, LocalDate meetingDate) {
        this.employeeId = employeeId;
        this.employeeName = employeeName;
        this.meetingDate = meetingDate;
        this.meetings = new ArrayList<>();
    }

    public String getEmployeeId() { return employeeId; }
    public String getEmployeeName() { return employeeName; }
    public LocalDate getMeetingDate() { return meetingDate; }
    public List<Meeting> getMeetings() { return meetings; }

    // Adds a meeting to the schedule
    public void addMeeting(Meeting meeting) {
        meetings.add(meeting);
    }

    // Validates meeting is within working hours and duration constraints
    public boolean isValidMeeting(Meeting meeting) {
        if (meeting.getStartDateTime().isBefore(LocalDateTime.of(meetingDate, WORK_START))
            || meeting.getEndDateTime().isAfter(LocalDateTime.of(meetingDate, WORK_END))) {
            System.out.println("Error: Meeting is outside working hours (09:00 - 18:00).");
            return false;
        }
        Duration duration = meeting.getDuration();
        long minutes = duration.toMinutes();
        if (minutes < MIN_DURATION_MINUTES || minutes > MAX_DURATION_MINUTES) {
            System.out.println("Error: Meeting duration must be between 15 minutes and 8 hours.");
            return false;
        }
        return true;
    }

    // Finds all existing meetings that conflict with the new meeting
    public List<Meeting> findConflicts(Meeting newMeeting) {
        List<Meeting> conflicts = new ArrayList<>();
        for (Meeting meeting : meetings) {
            if (meeting.overlaps(newMeeting)) {
                conflicts.add(meeting);
            }
        }
        return conflicts;
    }

    // Books the meeting only if no conflict exists; displays conflicts otherwise
    public boolean bookMeeting(Meeting newMeeting) {
        if (!isValidMeeting(newMeeting)) {
            return false;
        }
        List<Meeting> conflicts = findConflicts(newMeeting);
        if (!conflicts.isEmpty()) {
            System.out.println("Status: CONFLICT DETECTED");
            System.out.println();
            System.out.println("Conflicting Meeting:");
            for (Meeting conflict : conflicts) {
                DateTimeFormatter timeFormatter = DateTimeFormatter.ofPattern("HH:mm");
                System.out.println(conflict.getTitle());
                System.out.println(conflict.getStartDateTime().toLocalTime().format(timeFormatter)
                    + " - " + conflict.getEndDateTime().toLocalTime().format(timeFormatter));
            }
            System.out.println();
            System.out.println("Meeting cannot be booked.");
            return false;
        }
        meetings.add(newMeeting);
        Collections.sort(meetings, Comparator.comparing(Meeting::getStartDateTime));
        System.out.println("Status: BOOKED");
        System.out.println();
        System.out.println("Meeting booked successfully.");
        return true;
    }

    // Displays free time slots between 09:00 and 18:00
    public void displayFreeSlots() {
        System.out.println("Free Time Slots (09:00 - 18:00):");
        DateTimeFormatter timeFormatter = DateTimeFormatter.ofPattern("HH:mm");
        LocalDateTime current = LocalDateTime.of(meetingDate, WORK_START);
        for (Meeting meeting : meetings) {
            if (meeting.getStartDateTime().isAfter(current)) {
                System.out.println(current.toLocalTime().format(timeFormatter) + " - " + meeting.getStartDateTime().toLocalTime().format(timeFormatter));
            }
            current = meeting.getEndDateTime();
        }
        if (current.isBefore(LocalDateTime.of(meetingDate, WORK_END))) {
            System.out.println(current.toLocalTime().format(timeFormatter) + " - " + WORK_END.format(timeFormatter));
        }
    }

    // Calculates total scheduled meeting duration in minutes
    public long calculateTotalDuration() {
        long totalMinutes = 0;
        for (Meeting meeting : meetings) {
            totalMinutes += meeting.getDuration().toMinutes();
        }
        return totalMinutes;
    }

    // Displays the full meeting schedule with conflicts and free slots
    public void displaySchedule() {
        System.out.println("========== MEETING SCHEDULER ==========");
        System.out.println();
        System.out.println("Employee: " + employeeName);
        System.out.println("Date: " + meetingDate.format(DISPLAY_DATE_FORMATTER));
        System.out.println();

        if (meetings.isEmpty()) {
            System.out.println("No meetings scheduled.");
            displayFreeSlots();
            System.out.println();
            System.out.println("=======================================");
            return;
        }

        DateTimeFormatter timeFormatter = DateTimeFormatter.ofPattern("HH:mm");
        for (Meeting meeting : meetings) {
            System.out.println(meeting.getTitle());
            System.out.println(meeting.getStartDateTime().toLocalTime().format(timeFormatter)
                + " - " + meeting.getEndDateTime().toLocalTime().format(timeFormatter));
        }

        System.out.println();
        System.out.println("Total Scheduled Meeting Duration: " + calculateTotalDuration() + " minutes");
        System.out.println();
        displayFreeSlots();

        System.out.println();
        System.out.println("=======================================");
    }

    // Main method: takes user input, checks for conflicts, books or rejects the new meeting
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Employee ID: ");
        String employeeId = scanner.nextLine().trim();

        System.out.print("Employee Name: ");
        String employeeName = scanner.nextLine().trim();

        LocalDate meetingDate = null;
        while (meetingDate == null) {
            System.out.print("Meeting Date (yyyy-MM-dd): ");
            String dateInput = scanner.nextLine().trim();
            try {
                meetingDate = LocalDate.parse(dateInput, DATE_FORMATTER);
            } catch (DateTimeParseException e) {
                System.out.println("Invalid date format. Please use yyyy-MM-dd.");
            }
        }

        MeetingScheduler scheduler = new MeetingScheduler(employeeId, employeeName, meetingDate);

        System.out.print("Number of existing meetings: ");
        int numMeetings = 0;
        try {
            numMeetings = Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            numMeetings = 0;
        }

        // Read existing meetings and add valid ones
        for (int i = 0; i < numMeetings; i++) {
            System.out.println("Meeting " + (i + 1) + ":");
            System.out.print("  Title: ");
            String title = scanner.nextLine().trim();

            LocalDateTime startDateTime = null;
            while (startDateTime == null) {
                System.out.print("  Start Time (HH:mm): ");
                String timeInput = scanner.nextLine().trim();
                try {
                    LocalTime time = LocalTime.parse(timeInput, TIME_FORMATTER);
                    startDateTime = LocalDateTime.of(meetingDate, time);
                } catch (DateTimeParseException e) {
                    System.out.println("  Invalid time format. Please use HH:mm.");
                }
            }

            LocalDateTime endDateTime = null;
            while (endDateTime == null) {
                System.out.print("  End Time (HH:mm): ");
                String timeInput = scanner.nextLine().trim();
                try {
                    LocalTime time = LocalTime.parse(timeInput, TIME_FORMATTER);
                    endDateTime = LocalDateTime.of(meetingDate, time);
                } catch (DateTimeParseException e) {
                    System.out.println("  Invalid time format. Please use HH:mm.");
                }
            }

            Meeting meeting = new Meeting(title, startDateTime, endDateTime);
            if (scheduler.isValidMeeting(meeting)) {
                scheduler.addMeeting(meeting);
            }
        }

        // Sort existing meetings chronologically
        Collections.sort(scheduler.getMeetings(), Comparator.comparing(Meeting::getStartDateTime));

        // Read new meeting request
        System.out.println();
        System.out.print("New Meeting Title: ");
        String newTitle = scanner.nextLine().trim();

        LocalDateTime newStart = null;
        while (newStart == null) {
            System.out.print("New Meeting Start Time (HH:mm): ");
            String timeInput = scanner.nextLine().trim();
            try {
                LocalTime time = LocalTime.parse(timeInput, TIME_FORMATTER);
                newStart = LocalDateTime.of(meetingDate, time);
            } catch (DateTimeParseException e) {
                System.out.println("Invalid time format. Please use HH:mm.");
            }
        }

        LocalDateTime newEnd = null;
        while (newEnd == null) {
            System.out.print("New Meeting End Time (HH:mm): ");
            String timeInput = scanner.nextLine().trim();
            try {
                LocalTime time = LocalTime.parse(timeInput, TIME_FORMATTER);
                newEnd = LocalDateTime.of(meetingDate, time);
            } catch (DateTimeParseException e) {
                System.out.println("Invalid time format. Please use HH:mm.");
            }
        }

        Meeting newMeeting = new Meeting(newTitle, newStart, newEnd);

        System.out.println();
        System.out.println("========== MEETING SCHEDULER ==========");
        System.out.println();
        System.out.println("Employee: " + employeeName);
        System.out.println("Date: " + meetingDate.format(DISPLAY_DATE_FORMATTER));
        System.out.println("New Meeting: " + newTitle);
        DateTimeFormatter timeFormatter = DateTimeFormatter.ofPattern("HH:mm");
        System.out.println("Time: " + newStart.toLocalTime().format(timeFormatter) + " - " + newEnd.toLocalTime().format(timeFormatter));

        scheduler.bookMeeting(newMeeting);

        System.out.println();
        System.out.println("=======================================");

        scanner.close();
    }
}
