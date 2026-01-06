// Write a program to count the occurrence of each element in an array.
package Array;
import java.util.Scanner;
public class ElementOccuringOnce{
    public static void elementoccuringonce(int[]arr) {
        boolean[] visited = new boolean[arr.length];
        for (int i = 0; i < arr.length; i++) {
            if (visited[i] == true) {
                continue;
            }
            int count = 1;
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i] == arr[j]) {
                    visited[j] = true;
                    count++;
                }
            }
                System.out.println(arr[i] + " -> " + count);
        }
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the size of array ");
        int size=sc.nextInt();
        int []arr=new int[size];
        System.out.print("Enter the elements of array ");
        for(int i=0;i<arr.length;i++){
            arr[i]=sc.nextInt();
        }
        System.out.println("The original array is");
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
        System.out.println();
        elementoccuringonce(arr);
    }
}
