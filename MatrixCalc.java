import java.util.Scanner;

public class MatrixCalc {
    public static void main(String[] args) {
        // If run with no arguments, run a small demo so the program can be verified easily.
        if (args.length == 0) {
            demo();
            return;
        }

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter operation (add or mul): ");
        String op = sc.next();

        System.out.print("Enter rows and cols of first matrix (e.g. 2 3): ");
        int r1 = sc.nextInt();
        int c1 = sc.nextInt();
        int[][] A = readMatrix(sc, r1, c1, "A");

        System.out.print("Enter rows and cols of second matrix: ");
        int r2 = sc.nextInt();
        int c2 = sc.nextInt();
        int[][] B = readMatrix(sc, r2, c2, "B");

        if (op.equalsIgnoreCase("add")) {
            if (r1 != r2 || c1 != c2) {
                System.out.println("Cannot add: matrices must have same dimensions.");
            } else {
                int[][] R = new int[r1][c1];
                for (int i = 0; i < r1; i++)
                    for (int j = 0; j < c1; j++)
                        R[i][j] = A[i][j] + B[i][j];
                System.out.println("A + B =");
                printMatrix(R);
            }
        } else if (op.equalsIgnoreCase("mul") || op.equalsIgnoreCase("multiply")) {
            if (c1 != r2) {
                System.out.println("Cannot multiply: columns of A must equal rows of B.");
            } else {
                int[][] R = new int[r1][c2];
                for (int i = 0; i < r1; i++) {
                    for (int j = 0; j < c2; j++) {
                        int sum = 0;
                        for (int k = 0; k < c1; k++) sum += A[i][k] * B[k][j];
                        R[i][j] = sum;
                    }
                }
                System.out.println("A * B =");
                printMatrix(R);
            }
        } else {
            System.out.println("Unknown operation: use 'add' or 'mul'.");
        }

        sc.close();
    }

    private static int[][] readMatrix(Scanner sc, int r, int c, String name) {
        int[][] m = new int[r][c];
        System.out.println("Enter " + name + " values row by row (" + r + "x" + c + "):");
        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++) {
                m[i][j] = sc.nextInt();
            }
        }
        return m;
    }

    private static void printMatrix(int[][] m) {
        for (int i = 0; i < m.length; i++) {
            for (int j = 0; j < m[i].length; j++) {
                System.out.print(m[i][j] + (j == m[i].length - 1 ? "" : "\t"));
            }
            System.out.println();
        }
    }

    private static void demo() {
        int[][] A = {{1,2,3},{4,5,6},{7,8,9}};
        int[][] B = {{9,8,7},{6,5,4},{3,2,1}};
        System.out.println("Demo matrices (3x3):");
        System.out.println("A:");
        printMatrix(A);
        System.out.println("\nB:");
        printMatrix(B);
        System.out.println("\nA + B:");
        int[][] S = new int[3][3];
        for (int i=0;i<3;i++) for (int j=0;j<3;j++) S[i][j]=A[i][j]+B[i][j];
        printMatrix(S);
        System.out.println("\nA * B:");
        int[][] P = new int[3][3];
        for (int i=0;i<3;i++) for (int j=0;j<3;j++) {
            int sum=0; for (int k=0;k<3;k++) sum += A[i][k]*B[k][j]; P[i][j]=sum;
        }
        printMatrix(P);
    }
}
