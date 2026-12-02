/*
Kilometers to Miles - Unit Conversion
Converts a fixed distance in kilometers to miles.
Approach: Multiply the kilometer value by the conversion factor 1.6.
*/
class KilometersToMiles {
    // Entry point: convert a fixed kilometer distance to miles
    public static void main(String[] args) {
        double distanceInKm = 10.8;
        double milesPerKm = 1.6;
        // Convert kilometers to miles using the given factor
        double distanceInMiles = distanceInKm * milesPerKm;
        System.out.println("The distance " + distanceInKm
                + " km in miles is " + distanceInMiles);
    }
}