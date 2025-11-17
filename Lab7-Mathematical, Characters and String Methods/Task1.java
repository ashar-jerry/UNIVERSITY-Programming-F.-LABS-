import java.util.Scanner;
public class Task1 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter the first location (latitude and longitude) in degrees: ");
        double latitude1 = input.nextDouble();
        double longitude1 = input.nextDouble();
        latitude1 = Math.toRadians(latitude1);
        longitude1 = Math.toRadians(longitude1);

        System.out.print("Enter the second location (latitude and longitude) in degrees: ");
        double latitude2 = input.nextDouble();
        double longitude2 = input.nextDouble();
        latitude2 = Math.toRadians(latitude2);
        longitude2 = Math.toRadians(longitude2);

        double earthRadius = 6371.01;
        double distanceKm = earthRadius * Math.acos(
            Math.sin(latitude1) * Math.sin(latitude2) +
            Math.cos(latitude1) * Math.cos(latitude2) * Math.cos(longitude1 - longitude2)
        );

        System.out.print("The distance between the two locations: " + distanceKm + " km");

        input.close();
    }
}
