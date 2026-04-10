import java.util.Random;

public class leve31{

    public static int calculateSum(int[] arr) {
        int sum = 0;
        for (int val : arr) sum += val;
        return sum;
    }


    public static double calculateMean(int[] arr) {
        return (double) calculateSum(arr) / arr.length;
    }


    public static int findShortest(int[] arr) {
        int min = arr[0];
        for (int val : arr) {
            if (val < min) min = val;
        }
        return min;
    }


    public static int findTallest(int[] arr) {
        int max = arr[0];
        for (int val : arr) {
            if (val > max) max = val;
        }
        return max;
    }

    public static void main(String[] args) {
        Random rand = new Random();
        int[] heights = new int[11];


        for (int i = 0; i < heights.length; i++) {
            heights[i] = 150 + rand.nextInt(101); // 150 to 250
        }

        System.out.println("Heights of players (cms):");
        for (int h : heights) {
            System.out.print(h + " ");
        }
        System.out.println();


        System.out.println("Shortest height = " + findShortest(heights) + " cm");
        System.out.println("Tallest height = " + findTallest(heights) + " cm");
        System.out.println("Mean height = " + calculateMean(heights) + " cm");
    }
}