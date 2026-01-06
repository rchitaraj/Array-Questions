package Array;
import java.util.Scanner;
public class EquilibirumIndexInArray {
    public static int getIndex(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            int leftSum = 0;
            int rightSum = 0;
            for (int j = 0; j < i; j++) {
                leftSum = leftSum + arr[j];
            }
            for (int j = i + 1; j < arr.length; j++) {
                rightSum = rightSum + arr[j];
            }
            if (leftSum == rightSum) {
                return i;
            }
        }
        return -1;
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
        int equilbrimIndex = getIndex(arr);
        if (equilbrimIndex != -1){
            System.out.println("Equilbrium Index : "+equilbrimIndex);
        }
        else {
            System.out.println("no equilibrium index");
        }
    }
}



