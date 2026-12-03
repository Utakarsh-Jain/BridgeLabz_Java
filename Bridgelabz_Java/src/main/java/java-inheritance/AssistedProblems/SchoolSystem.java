/*
 * Problem: School Management System - Hierarchical Inheritance
 * Industry: Education
 * Concepts: Inheritance, Polymorphism, Method Overriding
 * Scenario: Create a SchoolPerson class as parent and derive Teacher, Student, and Staff classes.
 * Each person type has different attributes and methods.
 *
 * All inputs are taken from the user via Scanner.
 */

package main.java.java.inheritance.HierarchicalInheritance;

import java.util.Scanner;

class SchoolPerson {
    protected String personId;
    protected String personName;
    protected String department;
    protected double monthlySalary;

    public SchoolPerson(String personId, String personName, String department, double monthlySalary) {
        this.personId = personId;
        this.personName = personName;
        this.department = department;
        this.monthlySalary = monthlySalary;
    }

    public double calculateMonthlySalary() {
        return monthlySalary;
    }

    public double calculateBonus() {
        return monthlySalary * 0.10;
    }

    public void displayPersonDetails() {
        System.out.println("Person ID: " + personId);
        System.out.println("Name: " + personName);
        System.out.println("Department: " + department);
        System.out.println("Monthly Salary: $" + monthlySalary);
        System.out.println("Bonus: $" + calculateBonus());
        System.out.println("Total Compensation: $" + (monthlySalary + calculateBonus()));
    }
}

class Teacher extends SchoolPerson {
    private String subject;
    private int classesPerWeek;

    public Teacher(String personId, String personName, String department, double monthlySalary, String subject, int classesPerWeek) {
        super(personId, personName, department, monthlySalary);
        this.subject = subject;
        this.classesPerWeek = classesPerWeek;
    }

    @Override
    public double calculateBonus() {
        return monthlySalary * 0.15;
    }

    @Override
    public void displayPersonDetails() {
        super.displayPersonDetails();
        System.out.println("Subject: " + subject);
        System.out.println("Classes Per Week: " + classesPerWeek);
    }
}

class Student extends SchoolPerson {
    private String grade;
    private double gpa;

    public Student(String personId, String personName, String department, double monthlySalary, String grade, double gpa) {
        super(personId, personName, department, monthlySalary);
        this.grade = grade;
        this.gpa = gpa;
    }

    @Override
    public double calculateBonus() {
        return monthlySalary * 0.05;
    }

    @Override
    public void displayPersonDetails() {
        super.displayPersonDetails();
        System.out.println("Grade: " + grade);
        System.out.println("GPA: " + gpa);
    }
}

class Staff extends SchoolPerson {
    private String department;
    private int yearsOfService;

    public Staff(String personId, String personName, String department, double monthlySalary, String departmentName, int yearsOfService) {
        super(personId, personName, department, monthlySalary);
        this.speciesType = speciesType;
        this.hibernates = hibernates;
    }

    @Override
    public double calculateBonus() {
        return monthlySalary * 0.08;
    }

    @Override
    public void displayPersonDetails() {
        super.displayPersonDetails();
        System.out.println("Department: " + department);
        System.out.println("Years of Service: " + yearsOfService);
    }
}

public class SchoolManagementSystem {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter number of persons to add: ");
        int n = scanner.nextInt();
        scanner.nextLine(); // Consume newline

        SchoolPerson[] persons = new SchoolPerson[n];

        for (int i = 0; i < n; i++) {
            System.out.println("\nEnter details for Person " + (i + 1) + ":");
            System.out.print("Person ID: ");
            String personId = scanner.nextLine();
            System.out.print("Person Name: ");
            String personName = scanner.nextLine();
            System.out.print("Department: ");
            String department = scanner.nextLine();
            System.out.print("Monthly Salary: ");
            double monthlySalary = scanner.nextDouble();
            System.out.print("Person Type (1=Teacher, 2=Student, 3=Staff): ");
            int type = scanner.nextInt();
            scanner.nextLine(); // Consume newline

            if (type == 1) {
                System.out.print("Subject: ");
                String subject = scanner.nextLine();
                System.out.print("Classes Per Week: ");
                int classesPerWeek = scanner.nextInt();
                scanner.nextLine();
                persons[i] = new Teacher(personId, personName, department, monthlySalary, subject, classesPerWeek);
            } else if (type == 2) {
                System.out.print("Grade: ");
                String grade = scanner.nextLine();
                System.out.print("GPA: ");
                double gpa = scanner.nextDouble();
                scanner.nextLine();
                persons[i] = new Student(personId, personName, department, monthlySalary, grade, gpa);
            } else if (type == 3) {
                System.out.print("Department: ");
                String departmentName = scanner.nextLine();
                System.out.print("Years of Service: ");
                int yearsOfService = scanner.nextInt();
                scanner.nextLine();
                persons[i] = new Staff(personId, personName, department, monthlySalary, departmentName, yearsOfService);
            } else {
                persons[i] = new SchoolPerson(personId, personName, department, monthlySalary);
            }
        }

        System.out.println("\n========== SCHOOL MANAGEMENT SYSTEM REPORT ==========");
        double totalCompensation = 0;
        for (int i = 0; i < n; i++) {
            System.out.println("\nPerson " + (i + 1) + ":");
            persons[i].displayPersonDetails();
            totalCompensation += persons[i].calculateMonthlySalary() + persons[i].calculateBonus();
        }

        System.out.println("\nTotal Compensation for All Persons: $" + totalCompensation);

        scanner.close();
    }
}
