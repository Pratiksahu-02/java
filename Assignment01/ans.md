# Assignment 1 — Answers

---

## Q1. Class and Object

### Theory

| Term | Meaning |
|------|---------|
| **Class** | A blueprint / template that defines data (fields) and behaviour (methods). |
| **Object** | A real instance created from that blueprint; occupies memory at runtime. |

**Usage**
- Class → defined once, reused many times.
- Object → each has its own copy of fields; methods are shared.

**How to create**
```java
// Define class
class Car {
    String model;   // field
    int speed;

    void show() {   // method
        System.out.println(model + " @ " + speed + " km/h");
    }
}

// Create object
Car c = new Car();   // 'new' allocates memory
c.model = "Tesla";
c.speed = 120;
c.show();            // Output: Tesla @ 120 km/h
```

> **Key points:** `class` keyword defines the blueprint; `new` keyword creates the object; dot (`.`) accesses members.

---

## Q2. Types of Methods

### Theory

A **method** is a named block of code inside a class that performs a specific task. It promotes **reusability** and **modularity**.

| Type | Description | Example |
|------|-------------|---------|
| **Predefined** | Built-in Java methods | `Math.sqrt()`, `System.out.println()` |
| **User-defined** | Written by programmer | `void greet() { ... }` |
| **Static** | Belongs to class, no object needed | `static int add(int a, int b)` |
| **Instance** | Requires an object to call | `void show()` |
| **With return** | Returns a value | `int square(int n)` |
| **Without return** | `void`, returns nothing | `void print()` |

**Example covering all types:**
```java
class Calc {
    // static method — no object needed
    static int add(int a, int b) { return a + b; }

    // instance method — needs object
    void greet(String nm) { System.out.println("Hello " + nm); }

    // void method — no return
    void show() { System.out.println("Calc ready"); }

    // return method
    double sq(double n) { return n * n; }
}

class Main {
    public static void main(String[] args) {
        System.out.println(Calc.add(3, 4));  // static → 7

        Calc c = new Calc();
        c.greet("Pratik");   // Hello Pratik
        c.show();            // Calc ready
        System.out.println(c.sq(5));  // 25.0
    }
}
```

---

## Q3. Prime Numbers Between Two Integers

### Theory

A **prime number** is a number > 1 that has **no divisors other than 1 and itself**.

**Algorithm (Trial Division)**
1. For each number `n` in range `[a, b]`, check divisibility from `2` to `√n`.
2. If no divisor found → prime; print it.

> Checking up to `√n` is enough because if `n = p × q` and both `p, q > √n`, their product would exceed `n`.

### Java Code

```java
import java.util.Scanner;

public class PrimeRange {

    // check if n is prime
    static boolean isPrime(int n) {
        if (n < 2) return false;
        for (int i = 2; i * i <= n; i++)   // i*i <= n  ≡  i <= √n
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
```

### Sample Output
```
Enter start: 1
Enter end  : 30
Prime numbers between 1 and 30:
2 3 5 7 11 13 17 19 23 29
```

### Dry Run (n = 7)
| i | i² | 7 % i | Result |
|---|----|-------|--------|
| 2 | 4  | 1     | continue |
| 3 | 9 > 7 | — | loop ends → **prime** ✓ |
