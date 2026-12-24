import java.util.*;
public class MultilevelInheritance {
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        Dog doggy = new Dog();
        System.out.println("Enter breed of Dog: ");
        String Breed = sc.nextLine();
        doggy.setBreed(Breed);
        System.out.println("The Breed of Doggy is: " + doggy.Breed);
        doggy.eat();
        doggy.breath();
    }
}
class animal{
    String colour;
    void eat(){
        System.out.println("Eats");
    }
    void breath(){
        System.out.println("Breathes");
    }
}
class Mammal extends animal{
    String birth;
}
class Dog extends Mammal{
    String Breed;
    void setBreed(String Breed){
        this.Breed = Breed;
    }
}
