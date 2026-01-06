package Array;
import java.util.Scanner;
public class RearrangePositiveNegativeNumbers {
    public static void getNumbers(int[] arr) {
        int countPositive = 0;
        int countNegative = 0;
        int temp = 0;
        int[] arr1 = new int[arr.length];
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > 0) {
                countPositive++;
            } else {
                countNegative++;
            }
        }
        for(int i=0;i<arr.length;i++){
            if(arr[i]%2==0 && arr[i]>0){
                arr1[i]=arr[i];
                countPositive--;
            }
            else{
                arr1[i]=arr[i];
                countNegative--;
            }
        }
        for(int x:arr1){
            System.out.println(x+" ");
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the size of array");
        int size = sc.nextInt();
        int[] arr = new int[size];
        System.out.print("Enter elements of array");
        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
        }
        System.out.print("Array before sorted: ");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
        getNumbers(arr);
    }
}
