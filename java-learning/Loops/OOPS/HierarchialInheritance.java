import java.util.*;
public class HierarchialInheritance {
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        fishHierarchy Goldfish = new fishHierarchy();
        Goldfish.eat();
        Goldfish.swim();
        MammalHierarchy Dog = new MammalHierarchy();
        Dog.walk();
        Dog.eat();
    }
}
class AnimalHierarchy{
    void eat(){
        System.out.println("Eats");
    }
    void breath(){
        System.out.println("Breathes");
    }
}
class fishHierarchy extends AnimalHierarchy{
    void swim(){
        System.out.println("Swims");
    }
}
class MammalHierarchy extends AnimalHierarchy{
    void walk(){
        System.out.println("Walks");
    }
}