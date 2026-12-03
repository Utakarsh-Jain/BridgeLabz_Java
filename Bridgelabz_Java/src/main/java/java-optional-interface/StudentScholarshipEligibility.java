
/*
 * Problem 4: Student Scholarship Eligibility
 * Industry: Education
 * Difficulty: Easy
 * Functional concepts: OptionalInt, OptionalDouble, filter(), mapToInt(), orElse()
 * Scenario: A university offers scholarships based on academic performance. Some students have
 * incomplete records because they joined through lateral entry or transferred from another institution.
 *
 * All inputs are taken from the user via Scanner.
 */

package main.java.java_optional_interface;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.OptionalDouble;
import java.util.Scanner;

// Student class with optional numerical fields
class Student {
    private final String studentId;
    private final String studentName;
    private final int semester;
    private final OptionalDouble cgpa;         // May be unavailable
    private final OptionalDouble attendance;   // May be unavailable
    private final OptionalDouble familyIncome; // May be unavailable

    public Student(String studentId, String studentName, int semester,
                   OptionalDouble cgpa, OptionalDouble attendance, OptionalDouble familyIncome) {
        this.studentId = studentId;
        this.studentName = studentName;
        this.semester = semester;
        this.cgpa = cgpa;
        this.attendance = attendance;
        this.familyIncome = familyIncome;
    }

    public String getStudentId() { return studentId; }
    public String getStudentName() { return studentName; }
    public int getSemester() { return semester; }
    public OptionalDouble getCgpa() { return cgpa; }
    public OptionalDouble getAttendance() { return attendance; }
    public OptionalDouble getFamilyIncome() { return familyIncome; }
}

// Repository to find student by ID using Optional
class StudentRepository {
    private final List<Student> students = new ArrayList<>();

    public void addStudent(Student student) {
        students.add(student);
    }

    public Optional<Student> findById(String studentId) {
        return students.stream()
                .filter(s -> s.getStudentId().equals(studentId))
                .findFirst();
    }
}

public class StudentScholarshipEligibility {

    // Eligibility thresholds
    private static final double MIN_CGPA = 8.5;
    private static final double MIN_ATTENDANCE = 85.0;
    private static final double MAX_FAMILY_INCOME = 500000.0;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        StudentRepository repo = new StudentRepository();

        // Pre-populate sample students
        repo.addStudent(new Student("S101", "Rahul", 6,
                OptionalDouble.of(9.2), OptionalDouble.of(92.0), OptionalDouble.of(300000.0)));
        repo.addStudent(new Student("S102", "Priya", 6,
                OptionalDouble.of(8.1), OptionalDouble.of(95.0), OptionalDouble.of(250000.0)));
        repo.addStudent(new Student("S103", "Arjun", 6,
                OptionalDouble.of(9.0), OptionalDouble.empty(), OptionalDouble.of(200000.0)));
        repo.addStudent(new Student("S104", "Sneha", 6,
                OptionalDouble.of(8.9), OptionalDouble.of(90.0), OptionalDouble.of(600000.0)));
        repo.addStudent(new Student("S105", "Kiran", 6,
                OptionalDouble.empty(), OptionalDouble.of(90.0), OptionalDouble.of(300000.0)));

        System.out.println("========== SCHOLARSHIP EVALUATION ==========\n");

        System.out.print("Enter number of searches: ");
        int n = scanner.nextInt();
        scanner.nextLine(); // Consume newline

        for (int i = 0; i < n; i++) {
            System.out.print("\nEnter student ID to search: ");
            String studentId = scanner.nextLine();

            // Use Optional<Student> from repository
            Optional<Student> optionalStudent = repo.findById(studentId);

            if (optionalStudent.isEmpty()) {
                System.out.println("\nStudent ID: " + studentId);
                System.out.println("Result: STUDENT NOT FOUND");
                System.out.println();
                continue;
            }

            Student student = optionalStudent.get();

            System.out.println("\nStudent: " + student.getStudentName());

            // Check CGPA
            if (student.getCgpa().isPresent()) {
                System.out.println("CGPA: " + student.getCgpa().getAsDouble());
            } else {
                System.out.println("CGPA: Missing");
            }

            // Check attendance
            if (student.getAttendance().isPresent()) {
                System.out.println("Attendance: " + (int) student.getAttendance().getAsDouble() + "%");
            } else {
                System.out.println("Attendance: Missing");
            }

            // Check family income
            if (student.getFamilyIncome().isPresent()) {
                System.out.println("Annual Income: " + (int) student.getFamilyIncome().getAsDouble());
            } else {
                System.out.println("Annual Income: Missing");
            }

            // Evaluate eligibility using filter() logic
            String result;
            String reason;

            // Check if any required information is missing
            if (!student.getCgpa().isPresent()) {
                result = "RECORD INCOMPLETE";
                reason = "CGPA unavailable";
            } else if (!student.getAttendance().isPresent()) {
                result = "RECORD INCOMPLETE";
                reason = "Attendance information unavailable";
            } else if (!student.getFamilyIncome().isPresent()) {
                result = "RECORD INCOMPLETE";
                reason = "Family income information unavailable";
            } else {
                // All information present - evaluate eligibility
                double cgpa = student.getCgpa().getAsDouble();
                double attendance = student.getAttendance().getAsDouble();
                double income = student.getFamilyIncome().getAsDouble();

                if (cgpa < MIN_CGPA) {
                    result = "NOT ELIGIBLE";
                    reason = "CGPA below 8.5";
                } else if (attendance < MIN_ATTENDANCE) {
                    result = "NOT ELIGIBLE";
                    reason = "Attendance below 85%";
                } else if (income >= MAX_FAMILY_INCOME) {
                    result = "NOT ELIGIBLE";
                    reason = "Family income exceeds eligibility limit";
                } else {
                    result = "SCHOLARSHIP ELIGIBLE";
                    reason = "All criteria met";
                }
            }

            System.out.println("Result: " + result);
            if (!result.equals("SCHOLARSHIP ELIGIBLE")) {
                System.out.println("Reason: " + reason);
            }
            System.out.println();
        }

        System.out.println("========================================");
        scanner.close();
    }
}
