import java.util.*;
public class SuperKeyword {
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        HorseSu h = new HorseSu();
        h.showcolor();
        System.out.println(h.color);
    }
}
class AnimalSu{
    String color;
    AnimalSu(){
        System.out.println("Animal Constructor is Called");
    }
}
class HorseSu extends AnimalSu{
    String color = "Black";
    HorseSu(){
        System.out.println("Horse Constructor is Called");
    }
    void showcolor(){
    super.color = "Brown";
    System.out.println(this.color);          //Properties of Child Class
    System.out.println(super.color);         //Accessing properties of Parent Class
    }
}
