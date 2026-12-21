import java.util.*;
public class OddorEven {
    public static void checkOddorEven(int num){
        if((num&1) == 0){
            System.out.println("The number is Even");
        }else{
            System.out.println("The number is Odd");
        }
    }
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number to perform operation on: ");
        int num = sc.nextInt();
        checkOddorEven(num);
    }
    
}
