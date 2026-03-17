import java.util.Scanner;

class AthleteRounds {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter side1 (m): ");
        double side1 = input.nextDouble();

        System.out.print("Enter side2 (m): ");
        double side2 = input.nextDouble();

        System.out.print("Enter side3 (m): ");
        double side3 = input.nextDouble();

        double perimeter = side1 + side2 + side3;
        double totalDistance = 5000; // 5 km in meters
        double rounds = totalDistance / perimeter;

        System.out.println("The athlete must run " + rounds + " rounds to complete 5 km.");
    }
}