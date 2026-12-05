class investment_table {
    static double futureValue(double p, double r, double n) {
        return p * Math.pow(1 + r, n);
    }

    public static void main(String[] args) {
        double[] principalValues = {1000, 2000, 3000, 4000};
        double[] rateValues = {0.05, 0.08, 0.10};
        double[] yearValues = {1, 2, 3, 5};

        System.out.println("-----------------------------------------------------------");
        System.out.println("Principal   Rate     Years    Future Value");
        System.out.println("-----------------------------------------------------------");

        for (double p : principalValues) {
            for (double r : rateValues) {
                for (double n : yearValues) {
                    double v = futureValue(p, r, n);
                    System.out.printf("%-10.0f   %-6.2f   %-6.0f   %.2f%n", p, r, n, v);
                }
            }
        }

        System.out.println("-----------------------------------------------------------");
    }
}
