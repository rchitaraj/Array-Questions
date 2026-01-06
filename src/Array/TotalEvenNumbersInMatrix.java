package Array;
import java.util.Scanner;
public class TotalEvenNumbersInMatrix {
    public static int[] getTotalEvenNumbers(int arr[][], int row, int col) {
        System.out.print("The total even numbers in an array are: ");
        int count = 0;
        for (int i = 0; i < row; i++) {
            for (int j = 0; j < col; j++) {
                if (arr[i][j] % 2 == 0) {
                    count++;
                }
            }
        }
        // System.out.println(count + " ");
        int[] a = new int[count];
        int idx = 0;
        for (int i = 0; i < row; i++) {
            for (int j = 0; j < col; j++) {
                if (arr[i][j] % 2 == 0) {
                    a[idx] = arr[i][j];
                    idx++;
                }
            }
        }
        return a;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the size of row ");
        int row = sc.nextInt();
        System.out.print("Enter the size of column ");
        int col = sc.nextInt();
        int[][] arr = new int[row][col];
        System.out.print("Enter the elements of array ");
        for (int i = 0; i < row; i++) {
            for (int j = 0; j < col; j++) {
                arr[i][j] = sc.nextInt();
            }
        }
        System.out.println("The original array is ");
        for (int i = 0; i < row; i++) {
            for (int j = 0; j < col; j++) {
                System.out.print(arr[i][j] + " ");
            }
        }
        System.out.println();
        int result[]=getTotalEvenNumbers(arr, row, col);
        for(int i=0;i<result.length;i++){
            System.out.print(result[i]+" ");
        }
    }
}




