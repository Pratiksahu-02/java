package string;

public class constructor {
    public static void main(String[] args) {
        // 1. StringBuffer() - default initial capacity is 16
        StringBuffer sb1 = new StringBuffer();
        System.out.println("sb1 capacity: " + sb1.capacity());

        // 2. StringBuffer(String str) - capacity = 16 + str.length()
        StringBuffer sb2 = new StringBuffer("Hello");
        System.out.println("sb2: " + sb2 + " | capacity: " + sb2.capacity());

        // 3. StringBuffer(int size) - custom initial capacity
        StringBuffer sb3 = new StringBuffer(50);
        System.out.println("sb3 capacity: " + sb3.capacity());

        // 4. StringBuffer(CharSequence seq) - accepts CharSequence
        CharSequence seq = "Java";
        StringBuffer sb4 = new StringBuffer(seq);
        System.out.println("sb4: " + sb4 + " | capacity: " + sb4.capacity());
    }
}

