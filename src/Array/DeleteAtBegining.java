//Write a program to delete element from beginning in an array.
package Array;
public class DeleteAtBegining {
    public static int[] DeleteFrontElement(int []arr){
        int []newArr = new int[arr.length-1];
        for (int i=0; i<arr.length-1; i++){
            newArr[i] = arr[i+1];
        }
        return newArr;
    }
    public static void main(String[] args) {
        int []arr = {10, 20, 30, 40, 50};
        System.out.print("Array Elements are : ");
        for (int x : arr){
            System.out.print(x+" ");
        }
        System.out.println();
        int []newArr = DeleteFrontElement(arr);
        System.out.print("Array after front deletion : ");
        for (int x : newArr){
            System.out.print(x+" ");
        }
    }
}