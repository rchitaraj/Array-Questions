// Write a program to insert element at the end of array
package Array;
public class InsertAtEnd {
    public static int[] InsertEndElement(int []arr) {
        int value = 5;
        int[] newArr = new int[arr.length + 1];
        for (int i = 0; i < arr.length; i++) {
            newArr[i] = arr[i];
        }
        newArr[arr.length]=value;
        return newArr;
    }
    public static void main(String[] args) {
        int[] arr = {10, 20, 30, 40, 50};
        System.out.print("Array Elements are : ");
        for (int x : arr) {
            System.out.print(x + " ");
        }
        // System.out.println();
        int []newArr = InsertEndElement(arr);
        System.out.println();
        System.out.print("Array after inserting end element ");
        for(int x:newArr){
            System.out.print(x+" ");
        }
    }
}
