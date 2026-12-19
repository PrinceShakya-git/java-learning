import java.util.*;
public class ClearLastIbits {
    public static void clearlastibits(int num , int i ){
        int bitmask = (-1)<<i;
        int newnum = num & bitmask;
        System.out.println("The number after clearing the last i bits is: " + newnum);
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number you want to perform operation on: ");
        int num = sc.nextInt();
        System.out.println("Enter the position of bit you want to clear: ");
        int i = sc.nextInt();
        clearlastibits(num,i);
    }
    
}
