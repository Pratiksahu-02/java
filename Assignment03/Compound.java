import java.util.Scanner;

public class Compound {
    private double principal;
    private double rate;
    private double time;

    public Compound(double principal, double rate, double time) {
        this.principal = principal;
        this.rate = rate;
        this.time = time;
    }

    // Compound Interest = Principal * ((1 + rate / 100)^time - 1)
    public double calculateInterest() {
        return principal * (Math.pow(1 + rate / 100.0, time) - 1);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Principal: ");
        double p = sc.nextDouble();

        System.out.print("Enter Rate (%): ");
        double r = sc.nextDouble();

        System.out.print("Enter Time (years): ");
        double t = sc.nextDouble();

        Compound ci = new Compound(p, r, t);
        double interest = ci.calculateInterest();

        System.out.printf("Compound Interest: %.2f%n", interest);
        System.out.printf("Total Amount     : %.2f%n", p + interest);

        sc.close();
    }
}
