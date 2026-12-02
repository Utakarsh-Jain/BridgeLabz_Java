import java.util.Scanner;
/*
Problem 2 - GCR Control Flow Level 2
Rewrite program 1 to determine Leap Year with single if condition using logical and && and or || operators
Approach: Read a year and combine the Gregorian leap-year rules into a single logical condition.
 * Author : <Utakarsh Jain>
* Date : 21-09-2026
*/
class LeapYearLogical {
    // Reads a year and reports leap-year status using a single logical condition.
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter year:");
        int year = sc.nextInt();
        // Leap years start at 1582 and follow the Gregorian divisibility rules.
        if (year >= 1582 && (year % 400 == 0 || (year % 4 == 0 && year % 100 != 0))) {
            System.out.println(year + " is a Leap Year.");
        } else if (year < 1582) {
            System.out.println("The year must be 1582 or later.");
        } else {
            System.out.println(year + " is not a Leap Year.");
        }
        sc.close();
    }
}
