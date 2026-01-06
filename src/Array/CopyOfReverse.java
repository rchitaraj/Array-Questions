// Write a program to make copy of an array using two pointers.
package Array;
import java.util.Scanner;
public class CopyOfReverse {
    public static int[] ReverseArray(int[] arr) {
        int start = 0;
        int end = arr.length - 1;
        // With third variable
//        while (start < end) {
//            //With third variable
//            int temp = arr[start];
//            arr[start] = arr[end];
//            arr[end] = temp;
//            start++;
//            end--;
//        }
//        return arr;
//    }
        // Without third variable
        while (start < end) {
            arr[start] = arr[start] + arr[end];
            arr[end] = arr[start] - arr[end];
            arr[start] = arr[start] - arr[end];

            start++;
            end--;
        }
        return arr;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of array");
        int size = sc.nextInt();
        int[] arr = new int[size];
        System.out.println("Enter the elements of array");
        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
        }
        System.out.println("The original array before it was reversed ");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
        arr = ReverseArray(arr);
        System.out.print("Array ater Reverse : ");
        for (int x : arr) {
            System.out.print(x + " ");
        }
    }
}
