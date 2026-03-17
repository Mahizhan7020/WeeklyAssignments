import java.util.Scanner;

class FirstSmallest {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int a = input.nextInt();
        int b = input.nextInt();
        int c = input.nextInt();

        if (a < b && a < c) {
            System.out.println("First number is the smallest.");
        } else {
            System.out.println("First number is not the smallest.");
        }
        input.close();
    }
}