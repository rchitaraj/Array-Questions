package Array;
import java.util.Scanner;
public class PrefixSum {
//    public static int[] getSum(int []arr){
//        for(int i=1;i<arr.length;i++){
//            arr[i]=arr[i-1]+arr[i];
//        }
//        return arr;
//    }

//    public static int[] getPrefixSum(int[] arr) {
//        int[] prefix = new int[arr.length];
//        prefix[0] = arr[0];
//        for (int i = 1; i < arr.length; i++) {
//            prefix[i] = prefix[i - 1] + arr[i];
//        }
//        return prefix;
//    }
public static int[] getPrefixSumExtraSpace(int []arr){
//     Prefix sum using extra array
        int []prefix = new int[arr.length];
        prefix[0] = arr[0];
        for (int i=1; i<arr.length; i++){
            prefix[i] = prefix[i-1] + arr[i];
        }

//     Prefix sum without using extra array
//        for (int i=1; i<arr.length; i++){
//            arr[i] = arr[i-1] + arr[i];
//        }
        return prefix;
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
        //getSum(arr);
        //arr = getPrefixSum(arr);
        arr=getPrefixSumExtraSpace(arr);
        System.out.print("The prefix sum of array is: ");
        for(int result:arr){
            System.out.print(result+" ");
        }
    }
}
