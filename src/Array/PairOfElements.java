//Write a program to find the pair of elements whose sum is equal to a given number.
package Array;
import java.util.Scanner;
public class PairOfElements{
    public static void pairofelements(int[]arr,int sum) {
        for (int i = 0; i < arr.length; i++) {
            for (int j = i + 1; j < arr.length - 1; j++) {
                if (sum == arr[i] + arr[j]) {
                    System.out.println("Pairs are "+arr[i]+" "+arr[j]);
                    break;
                }
            }
        }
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
        System.out.print("Enter the target element ");
        int sum=sc.nextInt();
        System.out.println("The original array is ");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
        pairofelements(arr,sum);
    }
}
