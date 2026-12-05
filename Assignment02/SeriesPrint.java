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
