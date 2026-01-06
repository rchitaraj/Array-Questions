package Array;
import java.util.Arrays;
import java.util.Scanner;
public class SubArrayWithMaximumSum {
    public static void getSubArray(int[] arr) {
        int sum = 0;
        Arrays.sort(arr);
        System.out.print("The sorted array is ");
        for(int x:arr){
            System.out.print(x+" ");
        }
        for (int i = 0; i < arr.length; i++) {
            sum = arr[arr.length - 1] + arr[arr.length - 2];
        }
        System.out.println();
        System.out.println(sum + " is the maximum subarray of "+arr[arr.length - 1]+" "+arr[arr.length - 2]);
    }
    public static void main(String[] args) {
        System.out.print("Enter the size of element ");
        Scanner sc = new Scanner(System.in);
        int size = sc.nextInt();
        int arr[] = new int[size];
        System.out.print("Enter the array elements ");
        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
        }
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
        getSubArray(arr);
    }
}

