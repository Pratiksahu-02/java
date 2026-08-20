public class array_2d {
    public static void main(String[] args) {
        int A[][] = new int[2][3];
        int B[][] = new int[2][3];

        int value = 1;
        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 3; j++) {
                A[i][j] = value++;
            }
        }
        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 3; j++) {
                 B[i][j] = value++;
            }
        }

        System.out.println("Matrix A:");
        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(A[i][j] + " ");
            }
            System.out.println();
        }

        System.out.println();
        System.out.println("Matrix B:");
        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(B[i][j] + " ");
            }
            System.out.println();
        }

        int C[][] = new int[2][6];
        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 3; j++) {
                C[i][j] = A[i][j];
                C[i][j + 3] = B[i][j];
            }
        }

        System.out.println();
        System.out.println("Matrix C:");
        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 6; j++) {
                System.out.print(C[i][j] + " ");
            }
            System.out.println();
        }
    }
}
