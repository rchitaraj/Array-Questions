// Write a program to find the missing number in a sequence array (e.g., 1 to n).
package Array;
import java.util.Scanner;
public class MissingNumberInSequence {
    public static int getMissingNumber(int [] arr,int num){
        int sum=0;
        int total=(num*(num+1)/2);
       // System.out.println("The sum of original sequence is "+total);
        for(int i=0;i<=num;i++){
            sum=sum+i;
        }
        int arrSum=0;
        for(int i=0;i<arr.length;i++){
            arrSum=arrSum+arr[i];
        }
        int missingNum=sum-arrSum;
        return missingNum;
    }
    public static class Main {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            System.out.print("Enter the size of element ");
            int size = sc.nextInt();
            int[] arr = new int[size];
            System.out.print("Enter the total number of elements ");
            int num=sc.nextInt();
            System.out.print("Enter the elements of array ");
            for (int i = 0; i < arr.length; i++) {
                arr[i] = sc.nextInt();
            }
            System.out.print("The original array is ");
            for (int i = 0; i < arr.length; i++) {
                System.out.print(arr[i] + " ");
            }
            System.out.println();
            int missingNumber = getMissingNumber(arr,num);
            System.out.println("MissingNumber = "+missingNumber);
        }
    }
}
