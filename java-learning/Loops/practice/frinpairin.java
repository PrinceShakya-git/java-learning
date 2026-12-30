import java.util.*;
public class frinpairin{
    public static int friendspairin(int n){
        if( n == 1 || n == 2){
            return n ;
        }
        //single
        int sinfnm1 = friendspairin(n-1);
        //pair
        int pairfnm2 = friendspairin(n-2);
        int totpair = (n-1) * friendspairin(n-2);
        int totalwayss = sinfnm1 + totpair;
        return totalwayss;
    }
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter no. of peoples : ");
        int n = sc.nextInt();
        System.out.println("Total no. of Ways are : " + friendspairin(n));
    }
}
