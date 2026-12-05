# Assignment 2 — Answers (Q3 & Q4)

---

## Q3. First 10 Terms of the Series `1, 2, 9, 64, 625, ...`

### Pattern / Logic

Each $i$-th term ($i = 1, 2, \dots, 10$) follows the formula $i^{i - 1}$:

| Term ($i$) | Formula ($i^{i-1}$) | Value |
|------------|---------------------|-------|
| 1 | $1^0$ | 1 |
| 2 | $2^1$ | 2 |
| 3 | $3^2$ | 9 |
| 4 | $4^3$ | 64 |
| 5 | $5^4$ | 625 |
| 6 | $6^5$ | 7776 |
| 7 | $7^6$ | 117649 |
| 8 | $8^7$ | 2097152 |
| 9 | $9^8$ | 43046721 |
| 10 | $10^9$ | 1000000000 |

### Java Code (`SeriesPrint.java`)

```java
public class SeriesPrint {
    public static void main(String[] args) {
        System.out.println("First 10 terms of the series (n^(n-1)):");
        for (int i = 1; i <= 10; i++) {
            long term = (long) Math.pow(i, i - 1);
            System.out.print(term);
            if (i < 10) {
                System.out.print(", ");
            }
        }
        System.out.println();
    }
}
```

### Output
```
First 10 terms of the series (n^(n-1)):
1, 2, 9, 64, 625, 7776, 117649, 2097152, 43046721, 1000000000
```

---

## Q4. Convert Decimal Price to Paise

### Logic
1. Read the decimal price (in rupees) using `Scanner.nextDouble()`.
2. Multiply by `100` (`1 rupee = 100 paise`) and use `Math.round()` to avoid floating-point truncation errors (e.g., `19.99 * 100` evaluating to `1998.9999999999998`).
3. Print the result followed by `" paise"`.

### Java Code (`PriceToPaise.java`)

```java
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
```

### Sample Output
```
Enter the price of the item (in decimal): 75.95
7595 paise
```
