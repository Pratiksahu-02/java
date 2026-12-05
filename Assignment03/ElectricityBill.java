import java.util.Scanner;

public class ElectricityBill {
    static double calculateBill(int units) {
        if (units <= 0) {
            return 0.0;
        } else if (units <= 100) {
            return units * 3.00;
        } else if (units <= 200) {
            return (100 * 3.00) + (units - 100) * 4.50;
        } else if (units <= 300) {
            return (100 * 3.00) + (100 * 4.50) + (units - 200) * 6.00;
        } else {
            return (100 * 3.00) + (100 * 4.50) + (100 * 6.00) + (units - 300) * 7.50;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter electricity units consumed: ");
        int units = sc.nextInt();

        if (units < 0) {
            System.out.println("Invalid units. Consumption cannot be negative.");
        } else {
            double bill = calculateBill(units);
            System.out.printf("Total Electricity Bill: Rs. %.2f%n", bill);
        }

        sc.close();
    }
}
