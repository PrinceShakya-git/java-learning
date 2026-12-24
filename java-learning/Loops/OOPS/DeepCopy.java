import java.util.*;
public class DeepCopy {
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        studentdeep s1 = new studentdeep();
        studentdeep s2 = new studentdeep("Prince" , 1138);
        s2.marks[0] = 100;
        s2.marks[1] = 99;
        s2.marks[2] = 100;
        studentdeep s3 = new studentdeep(s2);
        s2.marks[1] = 100;
        for(int i = 0 ; i<s2.marks.length; i++){
            System.out.println("Marks of Student 3 is: " + s3.marks[i] );
        }
    }
}
class studentdeep{
    String name;
    int Rollno;
    int[] marks;

    studentdeep(){
        System.out.println("Constructor is Created");
    }
    studentdeep(String name , int Rollno){
        this.name = name;
        this.Rollno = Rollno;
        marks = new int[3];
    }
    studentdeep(studentdeep s2){                //Deep Copy
        this.name = s2.name;
        this.Rollno = s2.Rollno;
        this.marks = new int[s2.marks.length];
        for(int i = 0 ; i<s2.marks.length ; i++){
            this.marks[i] = s2.marks[i];
        }
    }
}
