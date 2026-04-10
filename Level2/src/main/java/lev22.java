import java.util.Scanner;

public class lev22 {
    // Recursive method
    public static int recursiveSum(int n) {
        if (n == 0) return 0;
        return n + recursiveSum(n - 1);
    }

    // Formula method
    public static int formulaSum(int n) {
        return n * (n + 1) / 2;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a natural number: ");
        int n = sc.nextInt();

        if (n <= 0) {
            System.out.println("Not a natural number.");
        } else {
            int recResult = recursiveSum(n);
            int formulaResult = formulaSum(n);

            System.out.println("Recursive sum of " + n + " natural numbers = " + recResult);
            System.out.println("Formula sum of " + n + " natural numbers = " + formulaResult);

            if (recResult == formulaResult) {
                System.out.println("Both results match!");
            } else {
                System.out.println("Mismatch in results.");
            }
        }

        sc.close();
    }
}