import java.util.*;
public class UpdateIbit {
    public static void UpdateIthbit(int num , int i , int newbit){
        num = (num&(~(1<<i))) ;
        int bitmask = newbit<<i;
        int newnum = num|bitmask;
        System.out.println("The new number after updating ith bit is ; " + newnum);
    }
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number you want to perform operation on: ");
        int num = sc.nextInt();
        System.out.println("Enter the position of bit you want to update: ");
        int i = sc.nextInt();
        System.out.println("Enter the new bit you want to update: ");
        int newbit = sc.nextInt();
        UpdateIthbit(num , i , newbit);
    }
    
}
