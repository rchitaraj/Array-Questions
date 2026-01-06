// Write a program to find sum of even numbers an array.
package Array;
import java.util.Scanner;
public class SumEven {
    public static void Even(int[] arr) {
        int sum = 0;
        System.out.println("The even numbers are ");
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] % 2 == 0) {
                sum = sum + arr[i];
                System.out.print(arr[i]+" ");
            }
        }
        System.out.println();
        System.out.print("The sum of even number is ");
        System.out.print(sum + " ");
    }
    public static class Main {
        public static void main(String[] args) {
            System.out.println("Enter the size of element");
            Scanner sc=new Scanner(System.in);
            int size=sc.nextInt();
            int arr[]=new int[size];
            System.out.println("Enter the array elements");
            for(int i=0;i<arr.length;i++){
                arr[i]=sc.nextInt();
            }
            for(int i=0;i<arr.length;i++){
                System.out.print(arr[i]+" ");
            }
            System.out.println();
            Even(arr);
        }
    }
}
