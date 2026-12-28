import java.util.*;
public class lastOccurance {
    public static int lastOcc(int arr[] , int key , int i){
        if(i == arr.length){
            return -1;
        }
        int IsFound = lastOcc(arr , key , i+1);
        if(IsFound == -1 && arr[i] == key){
            return i;
        }
        return IsFound;
    }
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        int arr[] = {8,3,6,9,5,10,2,5,3};
        System.out.println("Enter Key: ");
        int key = sc.nextInt();
        int Index = lastOcc(arr , key , 0);
        if(Index != -1){
            System.out.println("Key Found At : " + Index);
        }else{
            System.out.println("Key Not Found");
        }
    }
}
