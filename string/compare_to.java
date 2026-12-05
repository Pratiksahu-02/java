package string;

public class compare_to {
    public static void main(String[] args) {
        String s1 = "AB";
        String s2 = "BA";
        System.out.println(s1.compareTo(s2));
    }
}

// Explanation:
// s1.compareTo(s2) compares strings character-by-character using ASCII values:
// 1. Compare 1st characters:
//    - s1 has 'A' (ASCII value = 65)
//    - s2 has 'B' (ASCII value = 66)
// 2. Subtract ASCII values:
//    'A' - 'B' = 65 - 66 = -1
