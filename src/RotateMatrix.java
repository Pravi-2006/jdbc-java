import java.util.Scanner;
public class RotateMatrix {
    public static void main(String args []) {
        Scanner sc = new Scanner(System.in);
        int row = sc.nextInt();
        int col = sc.nextInt();
        int[][] arr = new int[row][col];
        int[][] transpose=new int [row][col];



        for(int i=0;i<row;i++){
            for(int j=0;j<col;j++){
                arr[i][j]=sc.nextInt();

            }
        }
        for(int i=0;i<row;i++){
            for(int j=0;j<col;j++){
                transpose[i][j]=arr[j][i];
            }
        }
        for(int i=0;i<row;i++) {
            for (int j = 0; j < col; j++) {
                System.out.print(transpose[i][j] + " ");
            }
            System.out.println();
        }
        for(int i=0;i<row;i++) {
            int left = 0;
            int right = row - 1;
            while (left < right) {
                int temp = transpose[i][left];
                transpose[i][left] = transpose[i][right];
                transpose[i][right] = temp;
                left++;
                right--;
            }
        }
        for(int i=0;i<row;i++) {
            for (int j = 0; j < col; j++) {
                System.out.print(transpose[i][j] + " ");
            }
            System.out.println();
        }
    }
}
