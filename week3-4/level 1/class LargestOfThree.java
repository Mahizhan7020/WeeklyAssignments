import java.util.Scanner;

class LargestOfThree {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int a = input.nextInt();
        int b = input.nextInt();
        int c = input.nextInt();

        if (a >= b && a >= c) System.out.println("First number is the largest.");
        if (b >= a && b >= c) System.out.println("Second number is the largest.");
        if (c >= a && c >= b) System.out.println("Third number is the largest.");

        input.close();
    }
}