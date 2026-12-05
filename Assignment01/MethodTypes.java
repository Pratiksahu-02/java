// Q2 - Types of Methods Demo
public class MethodTypes {

    // 1. Static method (no object needed)
    static int add(int a, int b) {
        return a + b;
    }

    // 2. Method with return value
    int sq(int n) {
        return n * n;
    }

    // 3. void method (no return)
    void greet(String nm) {
        System.out.println("Hello, " + nm + "!");
    }

    // 4. Predefined method used inside user method
    void sqrtOf(double n) {
        System.out.println("sqrt(" + n + ") = " + Math.sqrt(n));  // Math.sqrt = predefined
    }

    public static void main(String[] args) {

        // Static method — called without object
        System.out.println("add(3,4) = " + add(3, 4));

        // Instance methods — need object
        MethodTypes m = new MethodTypes();

        System.out.println("sq(5)    = " + m.sq(5));

        m.greet("Pratik");          // void — no return

        m.sqrtOf(16);               // uses predefined Math.sqrt
    }
}
