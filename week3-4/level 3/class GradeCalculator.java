import java.util.Scanner;

class GradeCalculator {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int physics = input.nextInt();
        int chemistry = input.nextInt();
        int maths = input.nextInt();

        double percentage = (physics + chemistry + maths) / 3.0;
        System.out.println("Average = " + percentage + "%");

        if (percentage >= 80) System.out.println("Grade A - Level 4, above standards");
        else if (percentage >= 70) System.out.println("Grade B - Level 3, at standards");
        else if (percentage >= 60) System.out.println("Grade C - Level 2, approaching standards");
        else if (percentage >= 50) System.out.println("Grade D - Level 1, below standards");
        else if (percentage >= 40) System.out.println("Grade E - Level 1-, too below standards");
        else System.out.println("Grade R - Remedial standards");

        input.close();
    }
}