import java.util.*;
public class Powerof2 {
    public static void checkpowerof2(int num){
        if((num & (num - 1))== 0){
            System.out.println("The number is a power of 2: " + num);
        } else {
            System.out.println("The number is not a power of 2: " + num);
        }
    }
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number you want to check: ");
        int num = sc.nextInt();
        checkpowerof2(num);
    }
}
