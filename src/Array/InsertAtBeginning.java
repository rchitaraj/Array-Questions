// Write a program to insert element in front of array
package Array;
public class InsertAtBeginning {
    public static int[] InsertFrontElement(int []arr){
        int value = 5;
        int[] newArr = new int[arr.length + 1];
        newArr[0] = value;
        for (int i = 0; i < arr.length; i++) {
            newArr[i + 1] = arr[i];
        }
        return newArr;
    }
    public static void main(String[] args) {
        int[] arr = {10, 20, 30, 40, 50};
        System.out.print("Array Elements are : ");
        for (int x : arr) {
            System.out.print(x + " ");
        }
        // System.out.println();
        int []newArr = InsertFrontElement(arr);
        System.out.println();
        System.out.print("Array after inserting front element ");
        for(int x:newArr){
            System.out.print(x+" ");
        }
    }
}