import java.util.*;
public class ClearRangeofbits {
    public static void clearrangeofbits(int num , int j , int i){
        int a = (-1)<<(j+1);
        int b = (1<<i)-1;
        int bitmask = a|b;
        int newnum = num & bitmask;
        System.out.println("The number after clearing the range of bits is: " + newnum);
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number you want to perform operation on: ");
        int num = sc.nextInt();
        System.out.println("Enter the position of bit you want to clear from: ");
        int i = sc.nextInt();
        System.out.println("Enter the position of bit you want to clear to: ");
        int j = sc.nextInt();
        clearrangeofbits(num , j , i);

    }
    
}
