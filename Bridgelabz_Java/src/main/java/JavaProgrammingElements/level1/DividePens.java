/*
Divide Pens - Division and Modulus
Distributes a number of pens equally among students and reports the remainder.
Approach: Use integer division for pens per student and modulus for leftover pens.
*/
class DividePens {
    // Entry point: divide pens among students and show remainder
    public static void main(String[] args) {
        int totalPens = 14;
        int numberOfStudents = 3;
        // Integer division gives whole pens each student receives
        int pensPerStudent = totalPens / numberOfStudents;
        // Modulus gives the pens left over
        int remainingPens = totalPens % numberOfStudents;
        System.out.println("The Pen Per Student is " + pensPerStudent + " and the remaining pen not distributed is " + remainingPens);
    }
}