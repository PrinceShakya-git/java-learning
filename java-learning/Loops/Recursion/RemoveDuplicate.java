import java.util.*;
public class RemoveDuplicate {
    public static void DuplicateString(String str , int idx , StringBuilder newstr , boolean map[]){
        if(idx == str.length()){
           System.out.println(newstr); 
           return;
        }
        char Currchar = str.charAt(idx);
        if(map[Currchar - 'a'] == true){
            DuplicateString(str , idx+1 , newstr , map);
        }else{
            map[Currchar - 'a'] = true;
            DuplicateString(str , idx+1 , newstr.append(Currchar) , map);
        }
    }
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your Input : ");
        String str = sc.nextLine();
        DuplicateString(str , 0 , new StringBuilder("") , new boolean[26]);
    }
}
