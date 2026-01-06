package Array;
import java.util.Scanner;
public class Elementonceoccuring {
    public static void getElement(int[]arr){
        boolean []visited=new boolean[arr.length];
        for(int i=0;i<arr.length;i++) {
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
            if (count == 1) {
                System.out.println("The element occuring one time "+arr[i]);
            }
        }
    }

    // take(return) unique element as int

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the size of array ");
        int size= sc.nextInt();
        System.out.print("Enter the elements of array ");
        int[]arr=new int[size];
        for(int i=0;i<arr.length;i++){
            arr[i]= sc.nextInt();;
        }
        System.out.print("Enter the original array ");
        for(int x:arr){
            System.out.print(x+" ");
        }
        System.out.println();
        getElement(arr);
    }
}
