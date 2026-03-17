import java.util.Scanner;

class DistanceConversion {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter distance in feet: ");
        double distanceFeet = input.nextDouble();

        double distanceYards = distanceFeet / 3;
        double distanceMiles = distanceYards / 1760;

        System.out.println("Distance in yards: " + distanceYards);
        System.out.println("Distance in miles: " + distanceMiles);
    }
}