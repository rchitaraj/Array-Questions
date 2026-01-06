// Write a program to count the number of positive numbers in an array
package Array;
import java.util.Scanner;
public class PositiveNumber {
    public static void countpositivenumbers(int arr[]) {
        int count=0;
        for(int i=0;i<arr.length;i++){
            if(arr[i]>0){
                count++;
            }
        }
        System.out.print(count+" numbers are positive");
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
        System.out.print("The original array is ");
        for (int x : arr) {
            System.out.print(x+" ");
        }
        System.out.println();
        countpositivenumbers(arr);
    }
}
