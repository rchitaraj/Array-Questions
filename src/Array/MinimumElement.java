// Write a program to find the minimum value in an array.
package Array;
import java.util.Scanner;
public class MinimumElement {
    public static void MinElement(int[]arr){
        int min=Integer.MAX_VALUE;
        for(int i=0;i<arr.length;i++){
            if(min>arr[i]){
                min=arr[i];
            }
        }
        System.out.println(min+" ");
    }
    public static class Main {
        public static void main(String[] args) {
          Scanner sc=new Scanner(System.in);
            System.out.print(" Enter the size of element");
            int size=sc.nextInt();
            int[]arr=new int[size];
            System.out.print(" Enter the elements of array");
            for(int i=0;i<arr.length;i++){
                arr[i]=sc.nextInt();
            }
            for(int i=0;i<arr.length;i++){
                System.out.print(arr[i]+" ");
            }
            System.out.println();
            MinElement(arr);
        }
    }
}
