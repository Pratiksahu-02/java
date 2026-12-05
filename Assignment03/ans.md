# Assignment 3 — Answers (Q2 & Q4)

---

## Q2. Electricity Bill Using Progressive Slab Rates

### Slab Table

| Electricity Consumption | Rate per Unit |
|-------------------------|---------------|
| First 100 units (1–100) | ₹3.00 |
| Next 100 units (101–200) | ₹4.50 |
| Next 100 units (201–300) | ₹6.00 |
| Above 300 units (> 300) | ₹7.50 |

### Java Code (`ElectricityBill.java`)

```java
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
```

### Sample Output
```text
Enter electricity units consumed: 350
Total Electricity Bill: Rs. 1725.00
```

> **Calculation for 350 units:** `(100 × 3.00) + (100 × 4.50) + (100 × 6.00) + (50 × 7.50) = 300 + 450 + 600 + 375 = 1725.00`

---

## Q4. `Compound` Class for Compound Interest

### Formula
$$\text{Compound Interest} = \text{Principal} \times \left[\left(1 + \frac{\text{rate}}{100}\right)^{\text{time}} - 1\right]$$

### Java Code (`Compound.java`)

```java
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
```

### Sample Output
```text
Enter Principal: 10000
Enter Rate (%): 10
Enter Time (years): 2
Compound Interest: 2100.00
Total Amount     : 12100.00
```
