import java.util.Scanner;

public class array_1d {
    public static void main(String[] args) {
        int[] array = new int[5];

        try (Scanner scanner = new Scanner(System.in)) {
            System.out.println("Enter 5 integers:");
            for (int i = 0; i < array.length; i++) {
                array[i] = scanner.nextInt();
            }
        }

        System.out.println("Array A:");
        for (int value : array) {
            System.out.print(value + " ");
        }
        System.out.println();
    }
}
