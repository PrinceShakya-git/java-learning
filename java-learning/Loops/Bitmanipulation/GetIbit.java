import java.util.*;
public class GetIbit{
    public static void getIthbit(int num , int i){
        int bitmask = 1<<i;
        if((num&bitmask) == 0){
            System.out.println("The bit at position " + i + " is 0 ");
        }else{
            System.out.println("The bit at position " + i + " is 1 ");
        }
    }

    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number to perform opertaion on: ");
        int num = sc.nextInt();
        System.out.println("Enter the position of bit you want to get:2");
        int i = sc.nextInt();
        getIthbit(num , i);

    }
    
}
