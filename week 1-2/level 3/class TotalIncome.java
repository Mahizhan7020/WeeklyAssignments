import java.util.Scanner;

class TotalIncome {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter salary (INR): ");
        double salary = input.nextDouble();

        System.out.print("Enter bonus (INR): ");
        double bonus = input.nextDouble();

        double income = salary + bonus;

        System.out.println("Salary: INR " + salary + ", Bonus: INR " + bonus +
                           ". Total Income: INR " + income);
    }
}