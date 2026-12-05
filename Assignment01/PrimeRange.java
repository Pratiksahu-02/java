import java.util.Scanner;

public class PrimeRange {

    // check if n is prime
    static boolean isPrime(int n) {
        if (n < 2) return false;
        for (int i = 2; i * i <= n; i++)
            if (n % i == 0) return false;
        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter start: ");
        int a = sc.nextInt();

        System.out.print("Enter end  : ");
        int b = sc.nextInt();

        System.out.println("Prime numbers between " + a + " and " + b + ":");
        for (int n = a; n <= b; n++)
            if (isPrime(n))
                System.out.print(n + " ");

        System.out.println();
        sc.close();
    }
}
