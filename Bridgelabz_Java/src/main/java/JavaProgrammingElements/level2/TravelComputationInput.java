/*
Travel Computation - Input and Aggregation
Reads a traveler's name, route cities, distances, and times, then reports total distance and time.
Approach: Sum the two leg distances and the two leg times to get the journey totals.
*/
import java.util.Scanner;
class TravelComputationInput {
    // Entry point: gather trip details and print total distance and time
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter name: ");
        String name = sc.nextLine();
        System.out.print("Enter starting city: ");
        String fromCity = sc.nextLine();
        System.out.print("Enter via city: ");
        String viaCity = sc.nextLine();
        System.out.print("Enter final city: ");
        String toCity = sc.nextLine();
        System.out.print("Enter distance from " + fromCity
                + " to " + viaCity + ": ");
        double distanceFromToVia = sc.nextDouble();
        System.out.print("Enter distance from " + viaCity
                + " to " + toCity + ": ");
        double distanceViaToFinalCity = sc.nextDouble();
        System.out.print("Enter time from " + fromCity
                + " to " + viaCity + " in minutes: ");
        int timeFromToVia = sc.nextInt();
        System.out.print("Enter time from " + viaCity
                + " to " + toCity + " in minutes: ");
        int timeViaToFinalCity = sc.nextInt();
        // Total distance is the sum of both journey legs
        double totalDistance = distanceFromToVia
                + distanceViaToFinalCity;
        // Total time is the sum of both journey legs
        int totalTime = timeFromToVia + timeViaToFinalCity;
        System.out.println("The Total Distance travelled by " + name
                + " from " + fromCity + " to " + toCity
                + " via " + viaCity + " is " + totalDistance
                + " km and the Total Time taken is "
                + totalTime + " minutes");

        sc.close();
    }
}