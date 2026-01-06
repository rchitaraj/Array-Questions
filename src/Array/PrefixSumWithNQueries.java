package Array;
import java.util.Scanner;
public class PrefixSumWithNQueries {
    static int getSumFromLToR(int[] arr, int l, int r) {
        int arr1[]=new int[arr.length];
//        System.arraycopy(arr,0,arr1,0,arr.length);
        for(int i=0; i<arr.length; i++){
            arr1[i] = arr[i];
        }
        for(int i=l;i<=r;i++){
            System.out.print(arr1[i]+" ");
        }
        getPrefixSum(arr);
        int sum = arr[r] - arr[l - 1];
        return sum;
    }
    public static void getPrefixSum(int[] arr) {
        for (int i = 1; i < arr.length; i++) {
            arr[i] = arr[i - 1] + arr[i];
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the size of array: ");
        int size = sc.nextInt();
        int[] arr = new int[size];
        System.out.print("Enter the elements of array: ");
        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
        }
        System.out.print("The original array: ");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
        System.out.print("Enter value of l: ");
        int l = sc.nextInt();
        System.out.print("Enter the value of r: ");
        int r = sc.nextInt();
        int result = getSumFromLToR(arr, l, r);
        System.out.println(result + " ");
    }
}
