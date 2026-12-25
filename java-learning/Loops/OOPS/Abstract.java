import java.util.*;
public class Abstract {
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        //Animal -> Horse -> Mustang
        Mustang m = new Mustang();
        Horse h = new Horse();
        Chicken c = new Chicken();
        h.eat();
        h.walk();
        c.eat();
        c.walk();
        System.out.println(h.color);
        h.changecolour();
        System.out.println(h.color);
    }
}
abstract class Animal{
    String color;
    Animal(){
        System.out.println("Animal Constructor is Called");
        color = "brown";
    }
    void eat(){
        System.out.println("Eats");
    }
    abstract void walk();
}
class Horse extends Animal{
    Horse(){
        System.out.println("Horse constructor is Called");
    }
    void changecolour(){
        color = "Dark Brown";
    }
    void walk(){
        System.out.println("Walks on 4 Legs");
    }
}
class Mustang extends Horse{
    Mustang(){
        System.out.println("Mustang constructor is Called");
    }
}
class Chicken extends Animal{
    void walk(){
        System.out.println("Walks on 2 legs");
    }
}