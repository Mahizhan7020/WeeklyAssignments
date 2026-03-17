import java.util.Scanner;

class TravelComputationInput {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter name: ");
        String name = input.nextLine();

        System.out.print("Enter from city: ");
        String fromCity = input.nextLine();

        System.out.print("Enter via city: ");
        String viaCity = input.nextLine();

        System.out.print("Enter to city: ");
        String toCity = input.nextLine();

        System.out.print("Enter distance from " + fromCity + " to " + viaCity + " (miles): ");
        double distanceFromToVia = input.nextDouble();

        System.out.print("Enter time taken (minutes): ");
        int timeFromToVia = input.nextInt();

        System.out.print("Enter distance from " + viaCity + " to " + toCity + " (miles): ");
        double distanceViaToFinalCity = input.nextDouble();

        System.out.print("Enter time taken (minutes): ");
        int timeViaToFinalCity = input.nextInt();

        double totalDistance = distanceFromToVia + distanceViaToFinalCity;
        int totalTime = timeFromToVia + timeViaToFinalCity;

        System.out.println("The Total Distance travelled by " + name + " from " +
                           fromCity + " to " + toCity + " via " + viaCity +
                           " is " + totalDistance + " miles and Total Time is " +
                           totalTime + " minutes.");
    }
}