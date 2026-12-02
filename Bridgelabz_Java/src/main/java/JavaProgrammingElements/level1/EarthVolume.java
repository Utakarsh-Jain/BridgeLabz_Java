/*
Earth Volume - Geometry
Computes the volume of the Earth in cubic kilometers and cubic miles from its radius.
Approach: Use the sphere volume formula (4/3) * pi * r^3 for both units after converting the radius.
*/
class EarthVolume {
    // Entry point: compute Earth's volume in km^3 and miles^3
    public static void main(String[] args) {
        double radiusInKm = 6378;
        double pi = 3.14159265359;
        double kilometerToMile = 0.621371;
        // Volume of a sphere = (4/3) * pi * r^3
        double volumeInKm = (4.0 / 3.0) * pi * radiusInKm * radiusInKm * radiusInKm;
        double radiusInMiles = radiusInKm * kilometerToMile;
        double volumeInMiles = (4.0 / 3.0) * pi   * radiusInMiles * radiusInMiles * radiusInMiles;
        System.out.println("The volume of earth in cubic kilometers is " + volumeInKm);
        System.out.println("The volume of earth in cubic miles is"  + volumeInMiles);
    }
}