package Array;
import java.util.Scanner;
public class MaximumProductSubarray {
    public static int getmaxproduct(int[] arr) {
        int maxProduct = Integer.MIN_VALUE;
        int sum = 1;
        for (int i = 0; i < arr.length; i++) {
            sum = sum*arr[i];
            if (sum > maxProduct) {
                maxProduct=sum;
            }
            if (sum < 0) {
                sum = 0;
            }
        }
        return maxProduct;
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
        int maxProduct=getmaxproduct(arr);
        System.out.print(maxProduct+" ");
    }
}
