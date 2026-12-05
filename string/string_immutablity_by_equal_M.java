package string;

public class string_immutablity_by_equal_M {
    public static void main(String[] args) {
        // st1 -> string1
        String st1 = "string1";
        // st2 -> string2
        String st2 = "string2";
        // Case-different version of string1 to demonstrate equalsIgnoreCase
        String st3 = "STRING1";

        // 1. public boolean equals(Object str)
        // Compares content with case sensitivity
        System.out.println("--- equals() demo ---");
        System.out.println("st1.equals(st2): " + st1.equals(st2)); // false (different content)
        System.out.println("st1.equals(st3): " + st1.equals(st3)); // false (different case)
        System.out.println("st1.equals(\"string1\"): " + st1.equals("string1")); // true

        // 2. public boolean equalsIgnoreCase(String str)
        // Compares content ignoring case differences
        System.out.println("\n--- equalsIgnoreCase() demo ---");
        System.out.println("st1.equalsIgnoreCase(st2): " + st1.equalsIgnoreCase(st2)); // false (different content)
        System.out.println("st1.equalsIgnoreCase(st3): " + st1.equalsIgnoreCase(st3)); // true (same content, case ignored)
    }
}

