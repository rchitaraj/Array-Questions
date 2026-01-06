// Write a program to find intersection of two arrays
package Array;
import java.util.Scanner;
public class IntersectionOfArrays {
    public static void getIntersection(int[]arr1,int[]arr2) {
        for (int i = 0; i < arr1.length; i++) {
            for (int j = 0; j < arr2.length; j++) {
                if (arr1[i]== arr2[j]){
                    System.out.print(arr1[i]+" ");
                    break;
                }
            }
        }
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
        getIntersection(arr1, arr2);
    }
}

