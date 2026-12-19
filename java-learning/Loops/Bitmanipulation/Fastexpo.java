import java.util.*;
public class Fastexpo {
    public static void fastexpo(int a , int n){
        int ans = 1;
        while(n>0){
            if((n&1) != 0){
                ans = ans*a;
            }
            a =a*a;
            n = n>>1;
            }
            System.out.println("The answer is: " + ans);
        }
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number you want to perform operation on: ");
        int a = sc.nextInt();
        System.out.println("Enter the power you want to raise the number to: ");
        int n = sc.nextInt();
        fastexpo(a , n);
    }
}

