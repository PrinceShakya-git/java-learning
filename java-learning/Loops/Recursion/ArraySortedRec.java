import java.util.*;
public class ArraySortedRec {
    public static boolean ArraySort(int arr[] , int i){
        if(i == arr.length-1){
            return true;
        }
        if(arr[i]>arr[i+1]){
            return false;
        }
        return ArraySort(arr , i+1);
    }
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        int arr[] = {1,2,3,4,5};
        System.out.println(ArraySort(arr , 0 )); 
        if(ArraySort(arr , 0 ) == true){
            System.out.println("Array is Sorted");
        }else{
            System.out.println("Array is Not Sorted");
        }
    }
}
