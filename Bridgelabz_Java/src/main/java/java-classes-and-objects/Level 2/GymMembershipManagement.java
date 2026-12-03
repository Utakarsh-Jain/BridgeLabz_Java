/*
 * Problem: Gym Membership Management - Level 2
 * Industry: Fitness / Health
 * Concepts: Classes, Objects, Encapsulation
 * Scenario: Create a GymMember class to manage gym member information including member ID, name, membership type, join date, and monthly fee.
 * Methods to calculate annual fee and display member details.
 *
 * All inputs are taken from the user via Scanner.
 */

package main.java.java.classes-and-objects.Level 2;

import java.util.Scanner;

class GymMember {
    // Encapsulated fields - private to protect data
    private String memberId;
    private String memberName;
    private String membershipType;
    private String joinDate;
    private double monthlyFee;

    // Parameterized constructor
    public GymMember(String memberId, String memberName, String membershipType, String joinDate, double monthlyFee) {
        this.memberId = memberId;
        this.memberName = memberName;
        this.membershipType = membershipType;
        this.joinDate = joinDate;
        this.monthlyFee = monthlyFee;
    }

    // Getter methods - controlled access to encapsulated fields
    public String getMemberId() {
        return memberId;
    }

    public String getMemberName() {
        return memberName;
    }

    public String getMembershipType() {
        return membershipType;
    }

    public String getJoinDate() {
        return joinDate;
    }

    public double getMonthlyFee() {
        return monthlyFee;
    }

    // Method to calculate annual fee
    public double calculateAnnualFee() {
        return monthlyFee * 12;
    }

    // Method to display member details
    public void displayMemberDetails() {
        System.out.println("Member ID: " + memberId);
        System.out.println("Name: " + memberName);
        System.out.println("Membership Type: " + membershipType);
        System.out.println("Join Date: " + joinDate);
        System.out.println("Monthly Fee: $" + monthlyFee);
        System.out.println("Annual Fee: $" + calculateAnnualFee());
    }
}

public class GymMembershipManagement {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter number of members to add: ");
        int n = scanner.nextInt();
        scanner.nextLine(); // Consume newline

        GymMember[] members = new GymMember[n];

        for (int i = 0; i < n; i++) {
            System.out.println("\nEnter details for Member " + (i + 1) + ":");
            System.out.print("Member ID: ");
            String memberId = scanner.nextLine();
            System.out.print("Member Name: ");
            String memberName = scanner.nextLine();
            System.out.print("Membership Type: ");
            String membershipType = scanner.nextLine();
            System.out.print("Join Date (YYYY-MM-DD): ");
            String joinDate = scanner.nextLine();
            System.out.print("Monthly Fee: ");
            double monthlyFee = scanner.nextDouble();
            scanner.nextLine(); // Consume newline

            members[i] = new GymMember(memberId, memberName, membershipType, joinDate, monthlyFee);
        }

        System.out.println("\n========== GYM MEMBERSHIP MANAGEMENT REPORT ==========");
        double totalAnnualFees = 0;
        for (int i = 0; i < n; i++) {
            System.out.println("\nMember " + (i + 1) + ":");
            members[i].displayMemberDetails();
            totalAnnualFees += members[i].calculateAnnualFee();
        }

        System.out.println("\nTotal Annual Fees for All Members: $" + totalAnnualFees);

        scanner.close();
    }
}
