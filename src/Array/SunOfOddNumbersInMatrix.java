package Array;
import java.util.Scanner;
public class SunOfOddNumbersInMatrix {
    public static int getSumOfOddNumbers(int arr[][],int row, int col){
        System.out.print("The sum of all odd numbers are: ");
        int sum=0;
        for(int i=0;i<row;i++){
            for(int j=0;j<col;j++){
                if(arr[i][j]%2!=0){
                    sum=sum+arr[i][j];
                }
            }
        }
        return sum;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the size of row ");
        int row=sc.nextInt();
        System.out.print("Enter the size of column ");
        int col=sc.nextInt();
        int[][]arr=new int[row][col];
        System.out.print("Enter the elements of array ");
        for(int i=0;i<row;i++){
            for(int j=0;j<col;j++){
                arr[i][j]=sc.nextInt();
            }
        }
        System.out.println("The original array is ");
        for(int i=0;i<row;i++) {
            for (int j = 0; j < col; j++) {
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }
        int result=getSumOfOddNumbers(arr,row,col);
        System.out.println(result+" ");
    }
}
