import java.util.*;
public class OptimizedXtoPowN {
    public static long Optimizedpower(int x , int n){
        if( n == 0){
            return 1;
        }
        long halfpower = Optimizedpower(x ,n/2);
        long halfpowerSQ = halfpower * halfpower;

        //if n is Odd
        if( n % 2 != 0){
            halfpowerSQ = x * halfpowerSQ;
        }
        return halfpowerSQ;
    }
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Number : ");
        int x = sc.nextInt();
        System.out.println("Enter Power : ");
        int n = sc.nextInt();
        System.out.println("Answer is : " + Optimizedpower(x , n));
    }
}
