import java.util.*;
public class RecursionBasics {
    public static void RecDec(int n){
        if(n==1){
            System.out.println(n+ " ");
            return;
        }
        System.out.println(n+ " ");
        RecDec(n-1);
    }
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number you want to perform operation on: ");
        int n = sc.nextInt();
        RecDec(n);
    }
}
