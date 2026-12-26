import java.util.*;
public class StaticKeyword {
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        Student s1 = new Student();
        Student s2 = new Student();
        Student s3 = new Student();
        s1.setname("Prince");
        System.out.println(s1.getname());
        s1.Schoolname = "KVS";
        System.out.println(s2.Schoolname);
        
        s3.Schoolname = "DPS";
        System.out.println(s1.Schoolname);

    }
}
class Student{
    private String name;
    int Rollno;
    static String Schoolname;         //Stays same in every Object
    void setname(String name){
        this.name = name;
    }
    String getname(){
        return this.name;
    }
}
