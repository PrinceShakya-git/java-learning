import java.util.*;
public class FibonacciRec {
    public static int FibonacciR(int n){
        if (n == 0 || n == 1) {
            return n;
        }
        int fibnm1 = FibonacciR(n-1);
        int fibnm2 = FibonacciR(n-2);
        int fib = fibnm1 + fibnm2;
        return fib;
    }
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the No you want to perform Operation on: ");
        int n = sc.nextInt();
        System.out.println("Fibonacci Series of " + n + " is : " + FibonacciR(n));
    }
}
