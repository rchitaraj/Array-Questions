// 18. Write a program to print even numbers from an integer array.
package Array;
import java.util.Scanner;
public class EvenNumber {
    public static void Even(int arr[]){
        System.out.println("The even numbers are ");
        for(int i=0;i<arr.length;i++){
            if(arr[i]%2==0){
                System.out.print(arr[i]+" ");
            }
        }
    }
    public static class Main {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            System.out.println("Enter the size of array");
            int size = sc.nextInt();
            int[] arr = new int[size];
            System.out.println("Enter the elements of array");
            for(int i = 0; i < arr.length; i++) {
                arr[i] = sc.nextInt();
            }
            System.out.println("The original array is ");
            for(int i = 0; i < arr.length; i++) {
                System.out.print(arr[i] + " ");
            }
            System.out.println();
            Even(arr);
        }
    }
}

