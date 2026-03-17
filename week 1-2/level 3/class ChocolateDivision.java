import java.util.Scanner;

class ChocolateDivision {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter number of chocolates: ");
        int chocolates = input.nextInt();

        System.out.print("Enter number of children: ");
        int children = input.nextInt();

        int eachGets = chocolates / children;
        int remaining = chocolates % children;

        System.out.println("Each child gets " + eachGets + " chocolates.");
        System.out.println("Remaining chocolates: " + remaining);
    }
}