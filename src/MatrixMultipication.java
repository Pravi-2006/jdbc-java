import java.util.Scanner;
public class MatrixMultipication {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        int row1 = sc.nextInt();
        int col1 = sc.nextInt();

        int row2 = sc.nextInt();
        int col2 = sc.nextInt();

        int[][] matrix1 = new int[row1][col1];
        int[][] matrix2 = new int[row2][col2];
        int[][] matrix3 = new int[row1][col2];

        for (int i = 0; i < row1; i++) {
            for (int j = 0; j < col1; j++) {
                matrix1[i][j] = sc.nextInt();
            }
        }
        for (int i = 0; i < row2; i++) {
            for (int j = 0; j < col2; j++) {
                matrix2[i][j] = sc.nextInt();
            }
        }
        for (int i = 0; i < row1; i++) {
            for (int j = 0; j < col2; j++) {
                for (int k= 0; i < col2; k++) {
                    matrix3[i][j] += matrix1[i][k] * matrix2[k][j];
                }
            }
        }
        for (int i = 0; i < row1; i++) {
            for (int j = 0; j < col2; j++) {
                System.out.println(matrix3[i][j] + " ");

            }
            System.out.println();
        }
       sc.close();
    }
}
