// 12. Write a program to find the maximum value in an array.
package Array;
import java.util.Scanner;
public class MaximumElement {
    public static void MaxElement(int arr[]) {
        int max = Integer.MIN_VALUE;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > max) {
                max = arr[i];
            }
        }
        System.out.println("Is the maximum element is the array " + max);
    }
    public static class Main {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            System.out.println("Enter the size of array");
            int size = sc.nextInt();
            int[] arr = new int[size];
            System.out.println("Enter the elements of array");
            for (int i = 0; i < arr.length; i++) {
                arr[i] = sc.nextInt();
            }
            for (int i = 0; i < arr.length; i++) {
                System.out.print(arr[i] + " ");
            }
            System.out.println();
            MaxElement(arr);
        }
    }
}
