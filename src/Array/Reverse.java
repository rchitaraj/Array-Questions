// Write a program to reverse an array (Brute force)
package Array;
import java.util.Scanner;
public class Reverse {
    public static void ReverseArray(int[] arr) {
        System.out.println("The reversed array is");
        for (int i = arr.length - 1; i >= 0; i--) {
            System.out.print(arr[i] + " ");
        }
    }
    public static class Main {
        public static void main(String[] args) {
            Scanner sc=new Scanner(System.in);
            System.out.print("Enter the size of array");
            int size= sc.nextInt();
            int[] arr=new int[size];
            System.out.print("Enter the array elements");
            for(int i=0;i<size;i++){
                arr[i]=sc.nextInt();
            }
            System.out.println("The original array is");
            for(int i=0;i<size;i++){
                System.out.print(arr[i]+" ");
            }
            System.out.println();
            ReverseArray(arr);
        }
    }
}
