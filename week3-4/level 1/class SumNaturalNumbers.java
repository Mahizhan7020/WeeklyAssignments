import java.util.Scanner;

class SumNaturalNumbers {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int n = input.nextInt();

        if (n >= 0) {
            int sum = n * (n + 1) / 2;
            System.out.println("Sum of " + n + " natural numbers = " + sum);
        } else {
            System.out.println("The number is not a natural number.");
        }
        input.close();
    }
}