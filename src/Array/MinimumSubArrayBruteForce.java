package Array;
import java.util.Scanner;
public class MinimumSubArrayBruteForce {
    public static int getminimumsubarray(int[] arr) {
        int minSum=Integer.MAX_VALUE;
        for(int i=0;i<arr.length;i++){
            for(int j=i;j<arr.length;j++){
                int sum=0;
                for(int k=i;k<=j;k++){
                    sum=sum+arr[k];
                }
                if(sum<minSum){
                    minSum=sum;
                }
            }
        }
        return minSum;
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
        System.out.print("The original array is ");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
        int maxSum=getminimumsubarray(arr);
        System.out.print("The minimum sum in subarray is: "+maxSum);
    }
}

