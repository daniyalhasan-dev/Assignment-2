import java.util.Scanner;

public class MatrixMultiplication {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Taking dimensions
        System.out.println("Enter rows and columns for first matrix:");
        int r1 = input.nextInt();
        int c1 = input.nextInt();

        System.out.println("Enter rows and columns for second matrix:");
        int r2 = input.nextInt();
        int c2 = input.nextInt();

        // Check condition
        if (c1 != r2) {
            System.out.println("Matrix multiplication is not possible");
        } else {

            int[][] matrix1 = new int[r1][c1];
            int[][] matrix2 = new int[r2][c2];
            int[][] result = new int[r1][c2];

            // Input first matrix
            System.out.println("Enter elements of first matrix:");
            for (int i = 0; i < r1; i++) {
                for (int j = 0; j < c1; j++) {
                    matrix1[i][j] = input.nextInt();
                }
            }

            // Input second matrix
            System.out.println("Enter elements of second matrix:");
            for (int i = 0; i < r2; i++) {
                for (int j = 0; j < c2; j++) {
                    matrix2[i][j] = input.nextInt();
                }
            }

            // Matrix multiplication
            for (int i = 0; i < r1; i++) {
                for (int j = 0; j < c2; j++) {
                    for (int k = 0; k < c1; k++) {
                        result[i][j] += matrix1[i][k] * matrix2[k][j];
                    }
                }
            }

            // Print result
            System.out.println("Result Matrix:");
            for (int i = 0; i < r1; i++) {
                for (int j = 0; j < c2; j++) {
                    System.out.print(result[i][j] + " ");
                }
                System.out.println();
            }
        }
        input.close();
    }
}