package Array;
import java.util.Scanner;
public class SubArraySumWithk {
    public static boolean getk(int[] arr,int k) {
        int maxSum = Integer.MIN_VALUE;
        int sum = 0;
        for (int i = 0; i < arr.length; i++) {
            sum = sum + arr[i];
            if (sum > maxSum) {
                maxSum=k;
            }
            if (sum < 0) {
                sum = 0;
            }
        }
        return true;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the size of array ");
        int size = sc.nextInt();
        int[] arr = new int[size];
        System.out.print("Enter the elements ");
        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
        }
        System.out.print("Enter the sum ");
        int k=sc.nextInt();
        System.out.print("The original array is ");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
        boolean maxSum=getk(arr,k);
        System.out.print(maxSum+" ");
    }
}

