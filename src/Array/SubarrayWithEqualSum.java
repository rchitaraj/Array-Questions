package Array;
import java.util.Scanner;
public class SubarrayWithEqualSum {
    static int[] getPrefixSum(int[] arr) {
        int[] prefix = new int[arr.length];
        prefix[0] = arr[0];
        for (int i = 1; i < arr.length; i++) {
            prefix[i] = prefix[i - 1] + arr[i];
        }
        return prefix;
    }
    static int[] getSuffixSum(int[] arr) {
        int[] suffix = new int[arr.length];
        suffix[arr.length - 1] = arr[arr.length - 1];
        for (int i = arr.length - 2; i >= 0; i--) {
            suffix[i] = arr[i] + suffix[i + 1];
        }
        return suffix;
    }
    static boolean getSubarrayWithEqualSum(int[]arr) {
        int []prefix=getPrefixSum(arr);
        int[]suffix=getSuffixSum(arr);
        for(int i=0;i<arr.length-1;i++){
            if(prefix[i]==suffix[i+1]){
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
        getPrefixSum(arr);
        getSuffixSum(arr);
        boolean result=getSubarrayWithEqualSum(arr);
        System.out.println(result+" ");
    }
}
