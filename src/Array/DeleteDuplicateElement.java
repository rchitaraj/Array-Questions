// Write a program to delete duplicate elements from an array.
package Array;
import java.util.Scanner;
public class DeleteDuplicateElement {
    public static void DeleteDuplicate(int[] arr) {
        for (int i = 0; i < arr.length - 1; i++) {
            boolean flag=true;
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i] == arr[j]) {
                    flag=false;
                    break;
                }
            }
            if(flag==true) {
                System.out.print(arr[i] + " ");
            }
        }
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
        System.out.println("The original array is ");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
        DeleteDuplicate(arr);
    }
}

