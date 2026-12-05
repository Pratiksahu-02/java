import java.util.Scanner;

public class PriceToPaise {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the price of the item (in decimal): ");
        double price = sc.nextDouble();

        // Math.round avoids floating-point truncation (e.g., 19.99 * 100 -> 1998.9999...)
        long paise = Math.round(price * 100);
        System.out.println(paise + " paise");

        sc.close();
    }
}
