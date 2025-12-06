public class Multiply3x2 {
    public static void main(String[] args) {
        int[][] A = {
            {1, 2},
            {3, 4},
            {5, 6}
        };

        int[][] B = {
            {7, 8, 9},
            {10,11,12}
        };

        int[][] C = new int[3][3];

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                int sum = 0;
                for (int k = 0; k < 2; k++) {
                    sum += A[i][k] * B[k][j];
                }
                C[i][j] = sum;
            }
        }

        System.out.println("A * B =");
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(C[i][j] + (j == 2 ? "" : "\t"));
            }
            System.out.println();
        }
    }
}
