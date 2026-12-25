import java.util.*;
public class Polymorphism {
    public static void main(String[]args){              //MEATHOD OVERLOADING
        Scanner sc = new Scanner(System.in);
        Calculator calc = new Calculator();
        System.out.println(calc.sum(2,5));
        System.out.println(calc.sum((float)1.5,(float)5.2));
        System.out.println(calc.sum(7,8,15));
    }
}
class Calculator{
    int sum(int a , int b){
        return a + b;
    }
    float sum(float a , float b){
        return a + b;
    }
    float sum(int a , int b , int c){
        return a + b + c;
    }
}

