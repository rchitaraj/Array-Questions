// Write a program to (Zero based indexing) inserting element at specific position
package Array;
public class InsertSpecificElement {
    public static int[] InsertspecificElement(int []arr){
        int value=5;
        int index = 1;
        int[] newArr = new int[arr.length + 1];
        for (int i = 0; i < index; i++) {
            newArr[i] = arr[i];
        }
        newArr[index]=value;
        for(int i=index;i<arr.length;i++){
            newArr[i+1]=arr[i];
        }
        return newArr;
    }
    public static void main(String[] args) {
        int[] arr = {10, 20, 30, 40, 50};
        System.out.print("Array Elements are : ");
        for (int x : arr) {
            System.out.print(x + " ");
        }
        int []newArr = InsertspecificElement(arr);
        System.out.println();
        System.out.print("Array after inserting specific element ");
        for(int x:newArr){
            System.out.print(x+" ");
        }
    }
}
