import java.util.*;
public class HWShapeHierarchy {
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        float r = sc.nextFloat();
        float l = sc.nextFloat();
        float b = sc.nextFloat();

        Shape circle = new Circle(r);
        Shape rectangle = new Rectangle(l, b);
        System.out.println(new TotalArea().area(circle, rectangle));
        sc.close();
    } 
}
abstract class Shape{
    abstract float area();
}
class Circle extends Shape{
    float r;

    Circle(float r){
        this.r = r;
    }

    float area(){
        return (float)3.14 * r * r;
    }
}
class Rectangle extends Shape{
    float l;
    float b;

    Rectangle(float l, float b){
        this.l = l;
        this.b = b;
    }

    float area(){
        return l * b; 
    }
}
class TotalArea{
    float area(Shape first, Shape second){
        return first.area() + second.area();
    } 
}
