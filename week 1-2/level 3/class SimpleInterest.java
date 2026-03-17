import java.util.Scanner;

class SimpleInterest {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter Principal: ");
        double principal = input.nextDouble();

        System.out.print("Enter Rate of Interest: ");
        double rate = input.nextDouble();

        System.out.print("Enter Time (years): ");
        double time = input.nextDouble();

        double interest = (principal * rate * time) / 100;

        System.out.println("Simple Interest: INR " + interest +
                           " for Principal INR " + principal +
                           ", Rate " + rate + "%, Time " + time + " years.");
    }
}