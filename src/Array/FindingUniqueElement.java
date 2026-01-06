package Array;

import java.util.Scanner;

public class FindingUniqueElement {
    public static int getUniqueElement(int[] arr) {
        int xor = 0;
        for (int num : arr) {
            xor = num ^ xor;
        }
        return xor;
    }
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
        int result=getUniqueElement(arr);
        System.out.print("The unique element is: "+result);
    }
}

