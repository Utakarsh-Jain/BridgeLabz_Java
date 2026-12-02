/*
Total Income - Arithmetic Operations
Reads salary and bonus, then calculates the total income.
Approach: Add the bonus to the salary to obtain total income.
*/
import java.util.Scanner;
class TotalIncome {
    // Entry point: read salary and bonus, then compute total income
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter salary: ");
        double salary = sc.nextDouble();
        System.out.print("Enter bonus: ");
        double bonus = sc.nextDouble();
        double totalIncome = salary + bonus;
        System.out.println("The salary is INR " + salary + " and bonus is INR " + bonus + ". Hence Total Income is INR " + totalIncome);
        sc.close();
    }
}
