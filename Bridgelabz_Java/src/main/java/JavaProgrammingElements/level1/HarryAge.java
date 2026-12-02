/*
Harry's Age - Arithmetic Operations
Calculates Harry's age from his birth year and the current year.
Approach: Subtract the birth year from the current year.
*/
class HarryAge {
    // Entry point: compute age from birth year and current year
    public static void main(String[] args) {
        int birthYear = 2000;
        int currentYear = 2024;
        // Age is the difference between current year and birth year
        int age = currentYear - birthYear;
        System.out.println("Harry's age in " + currentYear + " is " + age);
    }
}

