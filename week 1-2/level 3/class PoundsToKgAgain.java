import java.util.Scanner;

class PoundsToKgAgain {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter weight in pounds: ");
        double pounds = input.nextDouble();

        double kilograms = pounds / 2.2;

        System.out.println("Weight: " + pounds + " pounds = " + kilograms + " kg");
    }
}