package Array;
import java.util.Scanner;
public class MaximumSubarray {
    public static int[] getmaximumsubarray(int[] arr) {
//        int start=0;
//        int end=0;
//        int maxSum=Integer.MIN_VALUE;
//        for(int i=0;i<arr.length;i++){
//            for(int j=i;j<arr.length;j++){
//                int sum=0;
//                for(int k=i;k<=j;k++){
//                    sum=sum+arr[k];
//                }
//                if(sum>maxSum){
//                    maxSum=sum;
//                    start=i;
//                    end=j;
//                }
//            }
//        }
//        for(int i=start;i<=end;i++){
//            System.out.print(arr[i]+" ");
//        }
//        return maxSum;
//    }
        int start = 0;
        int end = 0;
        int count = 0;
        int maxSum = Integer.MIN_VALUE;
        for (int i = 0; i < arr.length; i++) {
            for (int j = i; j < arr.length; j++) {
                int sum = 0;
                for (int k = i; k <= j; k++) {
                    sum = sum + arr[k];
                }
                if (sum > maxSum) {
                    maxSum = sum;
                    start = i;
                    end = j;
                }
            }
        }
        for (int i = start; i <= end; i++) {
            count++;
        }
        int[] arr1 = new int[count];
        int Idx = 0;
        for (int i = start; i <= end; i++) {
            arr1[Idx] = arr[i];
            Idx++;
        }
        return arr1;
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
        int[] result = getmaximumsubarray(arr);
        for (int i = 0; i < result.length; i++) {
            System.out.print(result[i] + " ");
        }

    }
}
