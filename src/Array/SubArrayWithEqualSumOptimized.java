package Array;
import java.util.Scanner;
public class SubArrayWithEqualSumOptimized {
    static boolean getPrefixSum(int[] arr) {
        int totalSum = 0;
        for (int i = 0; i < arr.length; i++) {
            totalSum += arr[i];
        }
        int prefix=0;
        for(int i=0;i<arr.length;i++){
            prefix=prefix+arr[i];
            int suffix=totalSum-prefix;
            if(prefix==suffix){
                return true;
            }
        }
        return false;
    }
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            System.out.print("Enter the size of array: ");
            int size = sc.nextInt();
            int[] arr = new int[size];
            System.out.print("Enter the elements: ");
            for (int i = 0; i < arr.length; i++) {
                arr[i] = sc.nextInt();
            }
            System.out.print("The original array is: ");
            for (int i = 0; i < arr.length; i++) {
                System.out.print(arr[i] + " ");
            }
            System.out.println();
            boolean result=getPrefixSum(arr);
            System.out.println(result + " ");
        }
    }
