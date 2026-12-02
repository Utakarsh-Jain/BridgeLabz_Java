import java.util.Scanner;
/*
Problem 1 - GCR Control Flow Level 2
Write a LeapYear program that takes a year as input and outputs the Year is a Leap Year or not a Leap Year. 
Hint => 
The LeapYear program only works for year >= 1582, corresponding to a year in the Gregorian calendar. So ensure to check for the same. 
Further, the Leap Year is a Year divisible by 4 and not 100 unless it is divisible by 400. E.g. 1800 is not a Leap Year and 2000 is a Leap Year.
Write code having multiple if else statements based on conditions provided above and a second part having only one if statement and multiple logical 

Approach: Read a year and apply the Gregorian leap-year rules with ordered if-else checks.
 * Author : <Utakarsh Jain>
* Date : 21-09-2026
*/
class LeapYear {
    // Reads a year and reports leap-year status using ordered if-else checks.
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter year:");
        int year = sc.nextInt();
        // Gregorian leap-year rules apply only to years from 1582 onward.
        if (year >= 1582) {
            // Check 400 before 100 so century leap years are handled correctly.
            if (year % 400 == 0) {
                System.out.println(year + " is a Leap Year.");
            }
            else if (year % 100 == 0) {
                System.out.println(year + " is not a Leap Year.");
            }
            else if (year % 4 == 0) {
                System.out.println(year + " is a Leap Year.");
            }
            else {
                System.out.println(year + " is not a Leap Year.");
            }
        } else {
            System.out.println("The year must be 1582 or later.");
        }
        sc.close();
    }
}