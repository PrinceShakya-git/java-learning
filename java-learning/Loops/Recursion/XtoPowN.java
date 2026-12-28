import java.util.*;
public class XtoPowN {
    public static double powN(double x , double pow){
        if(pow == 0){
            return 1;
        }
        return x * powN(x , pow-1);
    }
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Number : ");
        double x = sc.nextDouble();
        System.out.println("Enter Power : ");
        double pow = sc.nextDouble();
        System.out.println("The answer is : " + powN(x,pow));
    }
}
