import java.util.Scanner;
    public class BubbleSort {
        public static void main(String args[]){
            Scanner sc = new Scanner(System.in);
            int len = sc.nextInt();
            int[] arr = new int[len];
            for(int i=0;i<=len-1;i++){
                arr[i] = sc.nextInt();
            }
            for(int j=0;j<len;j++){
                for(int i=0;i<len-1-j;i++){
                    if(arr[i]>arr[i+1]){
                        int temp=arr[i];
                        arr[i]=arr[i+1];
                        arr[i+1]=temp;
                    }
                }
            }
            for(int i=0;i<=len-1;i++){
                System.out.print(arr[i]+" ");
            }
        }
    }

