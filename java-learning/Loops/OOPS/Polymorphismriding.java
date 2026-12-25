import java.util.*;
public class Polymorphismriding {
    public static void main(String[]args){         //MEATHOD OVERRIDING
        Scanner sc = new Scanner(System.in);
        Deer d = new Deer();
        d.eats();
    }
}
class AnimalOverriding{
    void eats(){
        System.out.println("Eats Anything");
    }
}
class Deer extends AnimalOverriding{
    void eats(){
        System.out.println("Eats Grass");
    }
}
