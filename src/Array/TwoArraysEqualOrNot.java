// Write a program to check if two arrays are equal.
package Array;
import java.util.Scanner;
public class TwoArraysEqualOrNot {
    public static boolean getEqualArrays(int[] arr1, int[] arr2) {
        if (arr1.length != arr2.length) {
            return false;
        }
        for (int i = 0; i < arr1.length; i++) {
            if (arr1[i] != arr2[i]) {
                return false;
            }
        }
        for(int i = 0; i < arr2.length; i++){
            if(arr1[i]==arr2[i])
                return true;
        }
        return true;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the size of array one");
        int size1=sc.nextInt();
        int[]arr1=new int[size1];
        System.out.print("Enter the elements");
        for(int i=0;i<size1;i++){
            arr1[i]=sc.nextInt();
        }
        System.out.println("The original array is");
        for(int i=0;i<size1;i++){
            System.out.print(arr1[i]+" ");
        }
        System.out.println();
        System.out.println("Enter the size of second array");
        int size2=sc.nextInt();
        int[] arr2=new int[size2];
        System.out.print("Enter the elements");
        for(int i=0;i<arr2.length;i++){
            arr2[i]=sc.nextInt();
        }
        System.out.println("The original array is");
        for(int i=0;i<arr2.length;i++){
            System.out.print(arr2[i]+" ");
        }
        System.out.println();
        boolean result=getEqualArrays(arr1,arr2);
        if(result){
            System.out.println("Both arrays are equal");
        }
        else{
            System.out.println("Both arrays are not equal");
        }
        System.out.println();
    }
}
