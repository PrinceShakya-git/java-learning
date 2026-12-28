import java.util.*;
public class Sumofn {
    public static int sum(int n){
        if(n==1){
            return 1;
        }
        int sumn = sum(n-1);
        int s = n + sumn;
        return s;
    }
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number you want to perform Operation on: ");
        int n = sc.nextInt();
        System.out.println("The sum of First N Numbers: " + n + " is : "  + sum(n));
    }
}
