package Array;
import java.util.Scanner;
public class SuffixSum {
//    public static int[] getSuffixSum(int []arr){
//        for(int i=arr.length-2;i>=0;i--){
//            arr[i]=arr[i]+arr[i+1];
//        }
//        return arr;
//    }
//    public static int[] getSuffixSum(int[] arr) {
//        int[] suffix = new int[arr.length];
//        suffix[arr.length-1] = arr[arr.length-1];
//        for (int i = arr.length-2; i >=0; i--) {
//            suffix[i] = arr[i]+suffix[i+1];
//        }
//        return suffix;
//    }
    public static int[] getSuffixSumExtraSpace(int []arr){
        int []suffix = new int[arr.length];
        suffix[arr.length-1] = arr[arr.length-1];
        for (int i=1; i<arr.length; i++){
            suffix[i] = suffix[i-1] + arr[i];
        }
        for (int i=arr.length-2; i>=0; i--){
            suffix[i] = arr[i] + suffix[i + 1];
        }
        return suffix;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the size of array ");
        int size = sc.nextInt();
        int[] arr = new int[size];
        System.out.print("Enter the elements of array ");
        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
        }
        System.out.print("The original array: ");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
        //getSuffixSum(arr);
        //arr=getSuffixSum(arr);
        arr=getSuffixSumExtraSpace(arr);
        System.out.print("The suffix sum of array is: ");
        for (int result : arr) {
            System.out.print(result + " ");
        }
    }
}
