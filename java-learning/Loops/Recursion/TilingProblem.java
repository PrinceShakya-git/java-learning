import java.util.*;
public class TilingProblem{
    public static int TileProb(int n){
        //Base case
        if(n == 0 || n == 1){
            return 1;
        }
        //Kaam
        //Vertical placement
        int fnm1 = TileProb(n-1);
        //Horizontal Placement
        int fnm2 = TileProb(n-2);

        int ways = fnm1 + fnm2;
        return ways;
    }
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Floor length : ");
        int n = sc.nextInt();
        System.out.println("Total no of ways of placing tiles are : " + TileProb(n));
    }
}
