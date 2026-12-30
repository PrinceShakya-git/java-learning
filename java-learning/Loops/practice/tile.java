import java.util.*;
public class tile {
    public static int tileprob(int n){
        if( n == 1 || n == 2){
            return n;
        }
        // placing tiles vertically
        int ptvfnm1 = tileprob(n-1);
        // placing tiles horizontally
        int pthfnm2 = tileprob(n-2);
        
        //Total ways of placing tiles
        int totalways = ptvfnm1 + pthfnm2;
        return totalways;
    }
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter floor Length : ");
        int n = sc.nextInt();
        System.out.println("Total ways : " + tileprob(n));
    }
}
