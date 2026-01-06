// Write a program to move all zeros to the end of the array.
package Array;
import java.util.Scanner;
public class ZerosAtEnd {
    public static void getZeroesAtEnd(int[] arr) {
        int index=0;
        int count=0;
        int[] arr1=new int[arr.length];
        for(int i=0;i<arr.length;i++){
            if(arr[i]!=0){
                arr1[index]=arr[i];
                index++;
            }
        }
        System.out.print("The final array is ");
        for (int i = 0; i < arr1.length; i++)
            System.out.print(arr1[i] + " ");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the size of array ");
        int size = sc.nextInt();
        int[] arr = new int[size];
        System.out.print("Enter the elements ");
        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
        }
        System.out.print("The original array is ");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
        getZeroesAtEnd(arr);
    }
}
