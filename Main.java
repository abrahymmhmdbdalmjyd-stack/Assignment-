import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int choice;
        double usage;
        double total = 0;

        final double ELECTRICITY_RATE = 0.50;
        final double WATER_RATE = 0.20;

        System.out.println("Choose a utility to calculate the bill:");
        System.out.println("1. Electricity");
        System.out.println("2. Water");
        System.out.print("Enter choice: ");
        choice = input.nextInt();

        if (choice == 1) {
            System.out.println("Electricity selected.");
            System.out.print("Enter your monthly usage (kwh): ");
            usage = input.nextDouble();
            total = usage * ELECTRICITY_RATE;

        } else if (choice == 2) {
            System.out.println("Water selected.");
            System.out.print("Enter your monthly usage (liters): ");
            usage = input.nextDouble();
            total = usage * WATER_RATE;

        } else {
            System.out.println("Invalid choice. Program ending.");
            return;
        }

        System.out.println("Your total bill is: RM " + total);

        input.close();

    }
}