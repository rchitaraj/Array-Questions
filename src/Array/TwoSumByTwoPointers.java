package Array;
import java.util.Arrays;
import java.util.Scanner;
public class TwoSumByTwoPointers {
    public static boolean twosum(int arr[], int target) {
        Arrays.sort(arr);
        int start = 0;
        int end = arr.length - 1;
        while (start < end) {
            if (arr[start] + arr[end] == target) {
                return true;
            }else if (arr[start] + arr[end] > target) {
                end--;
            }else if(arr[start]+arr[end]<target){
                start++;
            }
        }
        return false;
    }
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the size of array");
        int size= sc.nextInt();
        int[]arr=new int[size];
        System.out.println("Enter the elements");
        for(int i=0;i<arr.length;i++){
            arr[i]=sc.nextInt();
        }
        System.out.println("Enter the value of target");
        int target=sc.nextInt();
        System.out.println("the original array is");
        for(int i=0;i<arr.length;i++) {
            System.out.print(arr[i] + " ");
        }
        boolean arr1=twosum(arr,target);
        System.out.println();
        System.out.println(arr1);
    }
}
