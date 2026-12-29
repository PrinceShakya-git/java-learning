import java.util.*;
public class PrintBinStrings {
    public static void printbinstrings(int n , int lastplace , String str){
        if(n == 0){
            System.out.println(str);
            return;
        }
        printbinstrings(n-1 , 0 , str+"0");
        if(lastplace == 0){
            printbinstrings(n-1 , 1 , str+"1");
        }
    }
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Digits input n : ");
        int n = sc.nextInt();
        printbinstrings(n, 0 , "");
    }
}
