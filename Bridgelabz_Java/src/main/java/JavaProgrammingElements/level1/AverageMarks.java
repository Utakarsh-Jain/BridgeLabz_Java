/*
Average Marks - Arithmetic Operations
Calculates Sam's average marks across Maths, Physics, and Chemistry.
Approach: Sum the three marks and divide by 3.0 to keep a decimal average.
*/
class AverageMarks {
    // Entry point: compute and print the average of three subject marks
    public static void main(String[] args) {
        int mathsMarks = 94;
        int physicsMarks = 95;
        int chemistryMarks = 96;
        int totalMarks = mathsMarks + physicsMarks + chemistryMarks;
        // Divide by 3.0 so the average is a decimal value
        double averageMarks = totalMarks / 3.0; 
        System.out.println("Sam's average mark in PCM is " + averageMarks);
    }
}