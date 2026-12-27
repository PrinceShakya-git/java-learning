import java.util.*;
public class Increasingor {
    public static void printInc(int n){
        if(n == 1){
            System.out.println(n + " ");
            return ;
        }
        printInc(n-1);
        System.out.println(n+ " ");
    }
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Print the number you want to perform operation on: ");
        int n = sc.nextInt();
        printInc(n);
    }
}
