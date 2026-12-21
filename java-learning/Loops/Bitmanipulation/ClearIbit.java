import java.util.*;
public class ClearIbit {
    public static void clearIthbit(int num , int i){
        int bitmask = ~(1<<i);
        int newnum = num & bitmask;
        System.out.println("The new number after clearing the ith bit is: " + newnum);
    }
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number you want to clear: ");
        int num = sc.nextInt();
        System.out.println("Enter the position of bit you want to clear: ");
        int i  = sc.nextInt();
        clearIthbit(num , i);
    }
    
}
