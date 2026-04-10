import java.util.Scanner;

public class lev21 {
    // Method to get factors
    public static int[] getFactors(int num) {
        int count = 0;
        for (int i = 1; i <= num; i++) {
            if (num % i == 0) count++;
        }
        int[] factors = new int[count];
        int index = 0;
        for (int i = 1; i <= num; i++) {
            if (num % i == 0) {
                factors[index++] = i;
            }
        }
        return factors;
    }

    // Sum of factors
    public static int sumFactors(int[] factors) {
        int sum = 0;
        for (int f : factors) sum += f;
        return sum;
    }

    // Product of factors
    public static long productFactors(int[] factors) {
        long product = 1;
        for (int f : factors) product *= f;
        return product;
    }

    // Sum of squares of factors
    public static long sumSquares(int[] factors) {
        long sumSq = 0;
        for (int f : factors) sumSq += Math.pow(f, 2);
        return sumSq;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        int[] factors = getFactors(num);

        System.out.println("Factors of " + num + ":");
        for (int f : factors) System.out.print(f + " ");
        System.out.println();

        System.out.println("Sum of factors = " + sumFactors(factors));
        System.out.println("Product of factors = " + productFactors(factors));
        System.out.println("Sum of squares of factors = " + sumSquares(factors));

        sc.close();
    }
}