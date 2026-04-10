import java.util.Scanner;

public class lev31 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        long number = sc.nextLong();

        // Array to store frequency of digits 0–9
        int[] freq = new int[10];

        // Process digits
        while (number > 0) {
            int digit = (int)(number % 10);
            freq[digit]++;
            number /= 10;
        }

        // Display frequencies
        System.out.println("\nDigit frequencies:");
        for (int i = 0; i < freq.length; i++) {
            if (freq[i] > 0) {
                System.out.println("Digit " + i + " occurs " + freq[i] + " times");
            }
        }

        sc.close();
    }
}