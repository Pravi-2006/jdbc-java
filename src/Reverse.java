import java.util.Scanner;
public class Reverse {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int len = sc.nextInt();
        int[] arr = new int[len];
        int left = 0;
        int right = len-1;
        for (int i=0;i<=len-1;i++) {
            arr[i] = sc.nextInt();
        }


        while (left < right) {
            int temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;
            left++;
            right--;
        }
        for (int i=0;i<=len-1;i++) {
            System.out.print(arr[i]+" ");
        }

    }
}
