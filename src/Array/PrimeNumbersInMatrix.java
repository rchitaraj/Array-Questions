package Array;
import java.util.Scanner;
public class PrimeNumbersInMatrix {
    public static boolean getPrimeNumbers(int n) {
        int i;
        for (i = 2; i < n; i++) {
            if (n % i == 0) {
                break;
            }
        }
        if (i == n) {
            return true;
        }
        return false;
    }
    public static int[] getPrimeFromMatrix(int [][]matrix, int row, int col){
        int count=0;
        for(int i=0; i<row; i++){
            for(int j=0; j<col; j++){
                boolean isPrime = getPrimeNumbers(matrix[i][j]);
                if(isPrime == true){
                    count++;
                }
            }
        }

        int []primeNumArray = new int[count];
        int idx=0;
        for(int i=0; i<row; i++){
            for(int j=0; j<col; j++){
                boolean isPrime = getPrimeNumbers(matrix[i][j]);
                if(isPrime == true){
                    primeNumArray[idx] = matrix[i][j];
                    idx++;
                }
            }
        }
        return primeNumArray;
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
        int []result = getPrimeFromMatrix(arr, row, col);
        System.out.println();
        System.out.print("All prime number in given matrix are: ");
        for(int x : result){
            System.out.print(x+" ");
        }
    }
}