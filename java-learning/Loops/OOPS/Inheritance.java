import java.util.*;
public class Inheritance {
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        fish Goldfish = new fish();
        Goldfish.eat();
        Goldfish.breath();
    }
}
class Animal{
    String colour;
    void eat(){
        System.out.println("Eats");
    }
    void breath(){
        System.out.println("Breathes");
    }
}
class fish extends Animal{
    int fins;
}
