
/*
Problem 5: Employee Leave Management & Holiday Calculator
Difficulty: Medium | Concepts: LocalDate, DayOfWeek, Set, List, Collections
Scenario: An IT company calculates chargeable leave days excluding weekends and holidays.
*/

import java.time.LocalDate;
import java.time.DayOfWeek;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.temporal.ChronoUnit;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Scanner;
import java.util.Set;

public class LeaveManagement {

    // Formatters for parsing input and displaying output
    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd");
    private static final DateTimeFormatter DISPLAY_DATE_FORMATTER = DateTimeFormatter.ofPattern("dd MMMM yyyy");
    private static final DateTimeFormatter DISPLAY_SHORT_DATE_FORMATTER = DateTimeFormatter.ofPattern("dd-MM-yyyy");

    // Business constraints
    private static final int MAX_LEAVE_DAYS = 60;
    private static final int MAX_HOLIDAYS = 20;

    private String employeeId;
    private String employeeName;
    private String leaveType;
    private LocalDate startDate;
    private LocalDate endDate;
    private int leaveBalance;
    private Set<LocalDate> holidays;

    // Constructor initializes leave request details
    public LeaveManagement(String employeeId, String employeeName, String leaveType,
                           LocalDate startDate, LocalDate endDate, int leaveBalance, Set<LocalDate> holidays) {
        this.employeeId = employeeId;
        this.employeeName = employeeName;
        this.leaveType = leaveType;
        this.startDate = startDate;
        this.endDate = endDate;
        this.leaveBalance = leaveBalance;
        this.holidays = holidays != null ? holidays : new HashSet<>();
    }

    public String getEmployeeId() { return employeeId; }
    public String getEmployeeName() { return employeeName; }
    public String getLeaveType() { return leaveType; }
    public LocalDate getStartDate() { return startDate; }
    public LocalDate getEndDate() { return endDate; }
    public int getLeaveBalance() { return leaveBalance; }
    public Set<LocalDate> getHolidays() { return holidays; }

    // Validates all leave inputs per business constraints
    public boolean isValid() {
        if (employeeId == null || employeeId.trim().isEmpty()) {
            System.out.println("Error: Employee ID cannot be empty.");
            return false;
        }
        if (employeeName == null || employeeName.trim().isEmpty()) {
            System.out.println("Error: Employee name cannot be empty.");
            return false;
        }
        if (leaveType == null || !(leaveType.equalsIgnoreCase("CASUAL")
                || leaveType.equalsIgnoreCase("SICK") || leaveType.equalsIgnoreCase("EARNED"))) {
            System.out.println("Error: Leave type must be CASUAL, SICK or EARNED.");
            return false;
        }
        if (startDate == null || endDate == null) {
            System.out.println("Error: Start date and end date must be valid.");
            return false;
        }
        if (startDate.isAfter(endDate)) {
            System.out.println("Error: Invalid range. Start date must be before or equal to end date.");
            return false;
        }
        long totalDays = ChronoUnit.DAYS.between(startDate, endDate) + 1;
        if (totalDays > MAX_LEAVE_DAYS) {
            System.out.println("Error: Leave period cannot exceed 60 calendar days.");
            return false;
        }
        if (leaveBalance < 0) {
            System.out.println("Error: Leave balance cannot be negative.");
            return false;
        }
        if (holidays.size() > MAX_HOLIDAYS) {
            System.out.println("Error: Maximum 20 company holidays allowed.");
            return false;
        }
        return true;
    }

    // Calculates total inclusive calendar days in the leave range
    public long calculateTotalCalendarDays() {
        return ChronoUnit.DAYS.between(startDate, endDate) + 1;
    }

    // Calculates working days excluding Saturdays, Sundays, and holidays
    public int calculateWorkingDays() {
        int workingDays = 0;
        LocalDate current = startDate;
        while (!current.isAfter(endDate)) {
            DayOfWeek dayOfWeek = current.getDayOfWeek();
            boolean isWeekend = (dayOfWeek == DayOfWeek.SATURDAY || dayOfWeek == DayOfWeek.SUNDAY);
            boolean isHoliday = holidays.contains(current);
            if (!isWeekend && !isHoliday) {
                workingDays++;
            }
            current = current.plusDays(1);
        }
        return workingDays;
    }

    // Displays the formatted leave report
    public void displayReport() {
        System.out.println("========== LEAVE REPORT ==========");
        System.out.println();
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Employee Name: " + employeeName);
        System.out.println("Leave Type: " + leaveType);
        System.out.println("Start Date: " + startDate.format(DISPLAY_DATE_FORMATTER));
        System.out.println("End Date: " + endDate.format(DISPLAY_DATE_FORMATTER));

        long totalCalendarDays = calculateTotalCalendarDays();
        int workingDays = calculateWorkingDays();

        System.out.println("Total Calendar Days: " + totalCalendarDays);
        System.out.println("Working Days: " + workingDays);

        System.out.println();
        System.out.println("Excluded Dates:");
        LocalDate current = startDate;
        boolean hasExclusions = false;
        while (!current.isAfter(endDate)) {
            DayOfWeek dayOfWeek = current.getDayOfWeek();
            boolean isWeekend = (dayOfWeek == DayOfWeek.SATURDAY || dayOfWeek == DayOfWeek.SUNDAY);
            boolean isHoliday = holidays.contains(current);

            if (isWeekend && isHoliday) {
                System.out.println(current.format(DISPLAY_SHORT_DATE_FORMATTER) + " : Company Holiday");
                hasExclusions = true;
            } else if (isHoliday) {
                System.out.println(current.format(DISPLAY_SHORT_DATE_FORMATTER) + " : Company Holiday");
                hasExclusions = true;
            } else if (isWeekend) {
                System.out.println(current.format(DISPLAY_SHORT_DATE_FORMATTER) + " : " + dayOfWeek);
                hasExclusions = true;
            }
            current = current.plusDays(1);
        }
        if (!hasExclusions) {
            System.out.println("None");
        }

        int leaveDeducted = workingDays;
        int leaveBalanceAfter = leaveBalance - leaveDeducted;
        String status = (leaveBalance >= leaveDeducted) ? "APPROVED" : "REJECTED";

        System.out.println();
        System.out.println("Leave Balance Before: " + leaveBalance + " Days");
        System.out.println("Leave Deducted: " + leaveDeducted + " Days");
        System.out.println("Leave Balance After: " + leaveBalanceAfter + " Days");
        System.out.println("Leave Status: " + status);

        System.out.println();
        System.out.println("==================================");
    }

    // Main method: takes user input and generates leave report
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Employee ID: ");
        String employeeId = scanner.nextLine().trim();

        System.out.print("Employee Name: ");
        String employeeName = scanner.nextLine().trim();

        System.out.print("Leave Type (CASUAL/SICK/EARNED): ");
        String leaveType = scanner.nextLine().trim();

        LocalDate startDate = null;
        while (startDate == null) {
            System.out.print("Start Date (yyyy-MM-dd): ");
            String dateInput = scanner.nextLine().trim();
            try {
                startDate = LocalDate.parse(dateInput, DATE_FORMATTER);
            } catch (DateTimeParseException e) {
                System.out.println("Invalid date format. Please use yyyy-MM-dd.");
            }
        }

        LocalDate endDate = null;
        while (endDate == null) {
            System.out.print("End Date (yyyy-MM-dd): ");
            String dateInput = scanner.nextLine().trim();
            try {
                endDate = LocalDate.parse(dateInput, DATE_FORMATTER);
            } catch (DateTimeParseException e) {
                System.out.println("Invalid date format. Please use yyyy-MM-dd.");
            }
        }

        int leaveBalance = -1;
        while (leaveBalance < 0) {
            System.out.print("Leave Balance: ");
            try {
                leaveBalance = Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number.");
                leaveBalance = -1;
            }
        }

        System.out.print("Number of Holidays: ");
        int numHolidays = 0;
        try {
            numHolidays = Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            numHolidays = 0;
        }

        Set<LocalDate> holidays = new LinkedHashSet<>();
        for (int i = 0; i < numHolidays; i++) {
            System.out.print("Holiday " + (i + 1) + " (yyyy-MM-dd): ");
            String holidayInput = scanner.nextLine().trim();
            try {
                holidays.add(LocalDate.parse(holidayInput, DATE_FORMATTER));
            } catch (DateTimeParseException e) {
                System.out.println("Invalid date format. Skipping holiday.");
            }
        }

        scanner.close();

        LeaveManagement leave = new LeaveManagement(employeeId, employeeName, leaveType,
                startDate, endDate, leaveBalance, holidays);

        if (leave.isValid()) {
            leave.displayReport();
        }
    }
}
