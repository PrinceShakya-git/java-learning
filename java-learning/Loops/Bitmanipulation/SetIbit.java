import java.util.*;
public class SetIbit {
    public static void setIthbit(int num , int i){
        int bitmask = 1<<i;
        int newnum = num | bitmask;
        System.out.println("The new number after setting the ith bit is: " + newnum);
    }
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number to perform operation on: ");
        int num = sc.nextInt();
        System.out.println("Enter the bit you want to set: ");
        int i = sc.nextInt();
        setIthbit(num , i);

    }
    
}
