import java.util.*;
public class FirstOccurance {
    public static int FirOcc(int arr[] , int key , int i){
        if(i == arr.length){
            return -1;
        }
        if(arr[i] == key){
            return i;
        }
        return FirOcc(arr , key , i+1);
    }
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        int arr[] = {8,3,6,9,5,10,2,5,3};
        System.out.println("Enter Key : ");
        int key = sc.nextInt();
        int Index = FirOcc(arr , key , 0);
        if(Index != -1){
            System.out.println("Key Found At: " + Index);
        }else{
            System.out.println("Key not Found");
        }
    }
}
