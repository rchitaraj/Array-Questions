// Write a program to merge two arrays.
package Array;
import java.util.Scanner;
public class MergeTwoArrays {
    public static void MergeArray(int[] arr1, int[] arr2) {
        int newArr[] = new int[arr1.length + arr2.length];
        for (int i = 0; i < arr1.length; i++) {
            newArr[i] = arr1[i];
        }
        for (int i = 0; i < arr2.length; i++) {
            newArr[arr1.length + i] = arr2[i];
        }
        System.out.println("The merged array is");
        for (int i = 0; i < newArr.length; i++)
            System.out.print(newArr[i] + " ");
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of array one");
        int size1 = sc.nextInt();
        int[] arr1 = new int[size1];
        System.out.println("Enter the elements");
        for (int i = 0; i < size1; i++) {
            arr1[i] = sc.nextInt();
        }
        for (int i = 0; i < size1; i++) {
            System.out.print(arr1[i] + " ");
        }
        System.out.println();
        System.out.println("Enter the size of array two");
        int size2 = sc.nextInt();
        int[] arr2 = new int[size2];
        System.out.println("Enter the elements");
        for (int j = 0; j < size2; j++) {
            arr2[j] = sc.nextInt();
        }
        for (int j = 0; j < size2; j++) {
            System.out.print(arr2[j] + " ");
        }
        System.out.println();
        MergeArray(arr1, arr2);
    }
}

