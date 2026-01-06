// Write a program to find the sum of odd values in an array.
package Array;
import java.util.Scanner;
public class Odd {
    public static void OddSum(int arr[]){
        int sum = 0;
        System.out.print("The odd numbers are ");
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] % 2!= 0) {
                sum = sum + arr[i];
                System.out.print(arr[i]+" ");
            }
        }
        System.out.println();
        System.out.print("The sum of odd numbers is ");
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
            OddSum(arr);
        }
    }
}

