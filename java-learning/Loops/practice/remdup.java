import java.util.*;
public class remdup {
    public static void remodupl(String st , int idx , StringBuilder strin , boolean Maps[]){
        if(idx == st.length()){
            System.out.println(strin);
            return;
        }
        char curchar = st.charAt(idx);
        if(Maps[curchar - 'a'] == true){
            remodupl(st , idx+1 , strin , Maps);
        }else{
            Maps[curchar - 'a'] = true;
            remodupl(st , idx+1 , strin.append(curchar) , Maps);
        }
    }

    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter String : ");
        String st = sc.nextLine();
        remodupl(st , 0 , new StringBuilder("") , new boolean[26]);
    }
}
