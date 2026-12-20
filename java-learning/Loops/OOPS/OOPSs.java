import java.util.*;
public class OOPSs {
    public static void main(String[] args){
        pen p1 = new pen();
        p1.setcolour("Blue");
        p1.settip(5);
        System.out.println("The colour of the pen is: " + p1.colour);
        System.out.println("The tip of the pen is: " + p1.tip);

        student s1 = new student();
        s1.setname("Prince");
        s1.setage(17);
        s1.setpercentage(100 , 99 ,100);
        System.out.println("The name of the student is: " + s1.name);
        System.out.println("The age of the student is: " + s1.age);
        System.out.println("The percentage of the student is: " + s1.percentage);
    }
}
class pen{
    String colour;
    int tip;
    void setcolour(String newcolour){
        colour = newcolour;
    }
    void settip(int newtip){
        tip = newtip;
    }

}
class student{
    String name;
    int age;
    float percentage;
    void setname(String newname){
        name = newname;
    }
    void setage(int newage){
        age = newage;
    }
    void setpercentage(float physics , float chemistry , float maths){
        percentage = (physics + chemistry + maths)/3;
    }
}
