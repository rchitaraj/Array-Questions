package Array;
import java.util.Scanner;
public class MajorityInElement {
    public static void getMajorityElement(int[]arr){
        boolean[]visited=new boolean[arr.length];
        for(int i=0;i<arr.length;i++) {
            if(visited[i]==true){
                continue;
            }
            int count=1;
            for (int j = i + 1; j < arr.length;j++) {
                if (arr[i] == arr[j]) {
                    count++;
                    visited[j]=true;
                }
            }
           // System.out.println(arr[i]+" -> "+count);
            if(count>(arr.length/2)){
                System.out.println(arr[i]+" Is the majority element");
            }
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the size of array ");
        int size = sc.nextInt();
        int[] arr = new int[size];
        System.out.println("Enter the array elements ");
        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
        }
        System.out.println("The original array is ");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
        getMajorityElement(arr);
    }
}
