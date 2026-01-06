// Write a program to find the second largest element in an array.
package Array;
import java.util.Scanner;
public class SecondLargestElement {
    public static void getsecondlargest(int[] arr) {
        for (int i = 0; i < arr.length-1; i++) {
            for (int j = 0; j < arr.length-1; j++) {
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
        System.out.print("Array after Sorted : ");
        for (int x : arr) {
            System.out.print(x + " ");
        }
        System.out.println();
        System.out.print(arr[arr.length-2] + " is the second largest element");
    }
    public static class Main {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            System.out.print("Enter the size of array");
            int size = sc.nextInt();
            int[] arr = new int[size];
            System.out.print("Enter elements of array");
            for (int i = 0; i < arr.length; i++) {
                arr[i] = sc.nextInt();
            }
            System.out.print("Array before sorted: ");
            for (int i = 0; i < arr.length; i++) {
                System.out.print(arr[i] + " ");
            }
            System.out.println();
            getsecondlargest(arr);
        }
    }
}



