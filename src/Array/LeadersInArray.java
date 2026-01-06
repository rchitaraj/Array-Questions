package Array;
import java.util.Scanner;
public class LeadersInArray {
    public static void getLeaders(int[] arr) {
        System.out.print("Leaders of array are : ");
        for (int i = 0; i < arr.length; i++) {
            boolean leader = true;
            {
                for (int j = i + 1; j < arr.length; j++) {
                    if (arr[j] > arr[i]) {
                        leader = false;
                        break;
                    }
                }
                if (leader == true) {
                    System.out.print(arr[i]+" ");
                }
            }
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the size of array ");
        int size = sc.nextInt();
        int[] arr = new int[size];
        System.out.print("Enter elements of array ");
        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
        }
        System.out.print("Array before sorted: ");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
        getLeaders(arr);
    }
}


