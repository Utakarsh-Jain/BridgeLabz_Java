/*
 * Problem: Student Management System - Level 1
 * Industry: Education
 * Concepts: Classes, Objects, Encapsulation
 * Scenario: Create a Student class to manage student information including name, roll number, marks, and grade.
 * Calculate grade based on marks and display student details.
 *
 * All inputs are taken from the user via Scanner.
 */

package main.java.java.classes-and-objects.Level 1;

import java.util.Scanner;

class Student {
    // Encapsulated fields - private to protect data
    private String studentName;
    private int rollNumber;
    private double marks;
    private String grade;

    // Parameterized constructor
    public Student(String studentName, int rollNumber, double marks) {
        this.studentName = studentName;
        this.rollNumber = rollNumber;
        this.marks = marks;
    }

    // Getter methods - controlled access to encapsulated fields
    public String getStudentName() {
        return studentName;
    }

    public int getRollNumber() {
        return rollNumber;
    }

    public double getMarks() {
        return marks;
    }

    public String getGrade() {
        return grade;
    }

    // Method to calculate grade based on marks
    public void calculateGrade() {
        if (marks >= 90) {
            grade = "A+";
        } else if (marks >= 80) {
            grade = "A";
        } else if (marks >= 70) {
            grade = "B";
        } else if (marks >= 60) {
            grade = "C";
        } else if (marks >= 50) {
            grade = "D";
        } else {
            grade = "F";
        }
    }

    // Method to display student details
    public void displayStudentDetails() {
        System.out.println("Student Name: " + studentName);
        System.out.println("Roll Number: " + rollNumber);
        System.out.println("Marks: " + marks);
        System.out.println("Grade: " + grade);
    }
}

public class StudentManagement {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter number of students: ");
        int n = scanner.nextInt();
        scanner.nextLine(); // Consume newline

        Student[] students = new Student[n];

        for (int i = 0; i < n; i++) {
            System.out.println("\nEnter details for Student " + (i + 1) + ":");
            System.out.print("Student Name: ");
            String name = scanner.nextLine();
            System.out.print("Roll Number: ");
            int rollNumber = scanner.nextInt();
            System.out.print("Marks: ");
            double marks = scanner.nextDouble();
            scanner.nextLine(); // Consume newline

            students[i] = new Student(name, rollNumber, marks);
            students[i].calculateGrade();
        }

        System.out.println("\n========== STUDENT MANAGEMENT REPORT ==========");
        for (int i = 0; i < n; i++) {
            System.out.println("\nStudent " + (i + 1) + ":");
            students[i].displayStudentDetails();
        }

        scanner.close();
    }
}
