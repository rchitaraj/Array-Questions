// Write a program to separate even and odd numbers into two arrays.
package Array;
import java.util.Scanner;
public class SeperateEvenOddNumbers {
    public static void getNumbers(int[] arr) {
        int countEven = 0;
        int countOdd=0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] % 2 == 0) {
               countEven++;
            }
            else {
                countOdd++;
            }
        }
        int []even = new int[countEven];
        int []odd = new int[countOdd];
        int evenIdx=0;
        int oddIdx=0;
        for (int i=0; i<arr.length; i++){
            if (arr[i]%2 == 0){
                even[evenIdx] = arr[i];
                evenIdx++;
            }
            else {
                odd[oddIdx] = arr[i];
                oddIdx++;
            }
        }

        System.out.print("Even array elements are : ");
        for (int x : even){
            System.out.print(x+" ");
        }

        System.out.print("Odd array elements are : ");
        for (int x : odd){
            System.out.print(x+" ");
        }

    }

    public static void main(String[]args){
    Scanner sc=new Scanner(System.in);
        System.out.println("Enter the size of array");
        int size=sc.nextInt();
        int arr[]=new int[size];
        System.out.println("Enter the array elements");
        for(int i=0;i<arr.length;i++){
            arr[i]= sc.nextInt();
        }
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
        getNumbers(arr);
    }
}
