// By zero based indexing delete element from specific position
package Array;
public class DeleteSpecificElement {
    public static int[] DeleteSpecificElement(int []arr, int pos){
        int []newArr = new int[arr.length-1];
        for (int i=0; i<pos; i++){
            newArr[i] = arr[i];
        }
        for (int i=pos+1; i<arr.length; i++){
            newArr[i-1] = arr[i];
        }
        return newArr;
    }
    public static void main(String[] args) {
        int []arr = {10, 20, 30, 40, 50};
        int pos=4;
        System.out.print("Array Elements are : ");
        for (int x : arr){
            System.out.print(x+" ");
        }
        System.out.println();
        int []newArr = DeleteSpecificElement(arr, 4);
        System.out.print("Array after removing "+pos+" Index element : ");
        for (int x : newArr){
            System.out.print(x+" ");
        }
    }
}
