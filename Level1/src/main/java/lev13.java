import java.util.Scanner;

public class lev13 {
    public static double calculateRounds(double a, double b, double c) {
        double perimeter = a + b + c;
        double distance = 5000; // 5 km in meters
        return distance / perimeter;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter side 1 of triangle (m): ");
        double side1 = sc.nextDouble();
        System.out.print("Enter side 2 of triangle (m): ");
        double side2 = sc.nextDouble();
        System.out.print("Enter side 3 of triangle (m): ");
        double side3 = sc.nextDouble();

        double rounds = calculateRounds(side1, side2, side3);
        System.out.println("The athlete must complete " + rounds + " rounds to finish 5 km.");

        sc.close();
    }
}