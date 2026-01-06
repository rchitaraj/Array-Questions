package Array;
import java.util.Scanner;
public class NextGreaterElement {
    public static int[] getArray(int[] arr) {
        int arr1[] = new int[arr.length];
        int idx = 0;
        for (int i = 0; i < arr.length; i++) {
            boolean flag = false;
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i] < arr[j]) {
                    arr1[idx++] = arr[j];
                    flag = true;
                    break;
                }
            }
            if (flag == false) {
                arr1[idx++] = -1;
            }
        }
        arr1[arr1.length - 1] = -1;
        return arr1;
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
        System.out.print("The original array: ");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
        int[] result = getArray(arr);
        for (int x : result) {
            System.out.print(x + " ");
        }
    }
}
