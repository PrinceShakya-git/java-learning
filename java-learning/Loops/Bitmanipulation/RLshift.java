import java.util.*;
public class RLshift {
    public static void leftshift(int num , int bits){
        int result =num << bits;
        System.out.println("The result of the left shift is: " + result);
    }
    public static void rightshift(int num2 , int bits2){
        int result2 = num2 >> bits2;
        System.out.println("The result of the right shift is: " + result2);
    }
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number to perform Left shift");
        int num = sc.nextInt();
        System.out.println(("Enter the number of bits to left shift"));
        int bits = sc.nextInt();
        System.out.println("Enter the number to perform right shift");
        int num2 = sc.nextInt();
        System.out.println(("Enter the number of bits to right shift"));
        int bits2 = sc.nextInt();
        leftshift(num , bits);
        rightshift(num2 , bits2);
    }
    
}
