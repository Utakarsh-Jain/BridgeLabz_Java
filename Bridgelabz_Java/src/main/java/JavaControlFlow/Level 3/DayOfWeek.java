/*
Problem 5  - GCR Control Flow Level 3
Write a program DayOfWeek that takes a date as input and prints the day of the week that the date falls on. Your program should take three command-line arguments: m (month), d (day), and y (year). For m use 1 for January, 2 for February, and so forth. For output print 0 for Sunday, 1 for Monday, 2 for Tuesday, and so forth. Use the following formulas, for the Gregorian calendar (where / denotes integer division):
y0 = y − (14 − m) / 12
x = y0 + y0/4 − y0/100 + y0/400
m0 = m + 12 × ((14 − m) / 12) − 2
d0 = (d + x + 31m0 / 12) mod 7

Approach: Apply the supplied Gregorian-calendar formulas to month, day, and year arguments to compute a weekday number.
 * Author : <Utakarsh Jain>
* Date : 21-09-2026
*/
class DayOfWeek {
    // Reads month, day, and year from command-line arguments and prints the weekday number.
    public static void main(String args[]) {
        int m = Integer.parseInt(args[0]);
        int d = Integer.parseInt(args[1]);
        int y = Integer.parseInt(args[2]);
        // Compute the Gregorian calendar offsets used to derive the weekday.
        int y0 = y - (14 - m) / 12;
        int x = y0 + y0 / 4 - y0 / 100 + y0 / 400;
        int m0 = m + 12 * ((14 - m) / 12) - 2;
        int d0 = (d + x + 31 * m0 / 12) % 7;
        // The result is 0 for Sunday through 6 for Saturday.
        System.out.println("Day of the week: " + d0);
    }
}