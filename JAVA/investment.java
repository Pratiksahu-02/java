class investment {
    float calc(float p, float r, float n) {
        double result = p * Math.pow(1 + r, n);
        return (float) result;
    }

    public static void main(String[] args) {
        investment[] ob = new investment[5];
        float[] v = new float[5];
        float[] p = {1000, 2000, 3000, 5000, 10000};
        float[] r = {0.10f, 0.12f, 0.14f, 0.16f, 0.20f};
        float[] n = {2, 3, 5, 6, 4};

        for (int i = 0; i < 5; i++) {
            ob[i] = new investment();
            v[i] = ob[i].calc(p[i], r[i], n[i]);
        }

        for (int i = 0; i < 5; i++) {
            System.out.println("v[" + i + "] = " + v[i]);
        }
    }
}
