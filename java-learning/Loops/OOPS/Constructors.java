import java.util.*;
public class Constructors {
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        Student s1 = new Student();
        Student s2 = new Student("Prince" , 1138);
        s2.marks[0] = 100;
        s2.marks[1] = 99;
        s2.marks[2] = 100;
        Student s3 = new Student(s2);                 //Shallow Copy of s2 by s3                           
        s2.marks[1] = 100;
        for(int i = 0 ; i<3; i++){
            System.out.println("Marks are: " + s3.marks[i]);
        }
    }
}
class Student{
    String name;
    int Rollno;
    int[] marks;

    Student(){
        marks = new int[3];
        System.out.println("Constructor is Called");
    }
    Student(String name , int Rollno){
        this.name = name;
        this.Rollno = Rollno;
        marks = new int[3];
    }
    Student(Student s2){                    //Copy Constructor(Shallow Copy)
        this.name = s2.name;
        this.Rollno = s2.Rollno;
        this.marks = s2.marks;
    }

}
