import java.util.*;
public class Countsetbits {
    public static void countsetbits(int num){
        int count = 0 ;
        while(num>0){
            if((num&1) != 0){
                count++;
            }
            num = num>>1;
        }
        System.out.println("The number of set bits in the given number is: " + count);
    }
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number you want to perform operation on: ");
        int num = sc.nextInt();
        countsetbits(num);
    }
}
