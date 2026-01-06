package Array;
import java.util.Scanner;
public class RightRotationNoExtraSpace {
    public static void reverse(int[] arr, int start, int end) {
        while (start < end) {
            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;
            start++;
            end--;
        }
    }
//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//        System.out.print("Enter the size of array ");
//        int size = sc.nextInt();
//        int[] arr = new int[size];
//        System.out.print("Enter the elements of array ");
//        for (int i = 0; i < arr.length; i++) {
//            arr[i] = sc.nextInt();
//        }
//        System.out.print("Enter the position from which you want to rotate the array ");
//        int k = sc.nextInt();
//        System.out.println("The original array before it was reversed ");
//        for (int i = 0; i < arr.length; i++) {
//            System.out.print(arr[i] + " ");
//        }
//        System.out.println();
//        reverse(arr, 0, arr.length - 1);
//        reverse(arr, 0, k - 1);
//        reverse(arr, k, arr.length - 1);
//        System.out.print("Array after " + k + " times rotation : ");
//        for (int x : arr) {
//            System.out.print(x + " ");
//        }
//        System.out.println();
//    }
//}

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the size of array ");
        int size = sc.nextInt();
        int[] arr = new int[size];
        System.out.print("Enter the elements of array ");
        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
        }
        System.out.print("Enter the position from which you want to rotate the array ");
        int k = sc.nextInt();
        System.out.println("The original array before it was reversed ");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
        reverse(arr, 0, arr.length - 1);
        reverse(arr, 0, k);
        reverse(arr, k + 1, arr.length - 1);
        System.out.print("Array after " + k + " times rotation : ");
        for (int x : arr) {
            System.out.print(x + " ");
        }
        System.out.println();
    }
}

