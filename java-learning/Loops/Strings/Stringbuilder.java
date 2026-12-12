import java.util.*;
public class Stringbuilder {
    public static void main(String[]args){
        StringBuilder sb = new StringBuilder();
        for(char ch = 'a'; ch<='e' ; ch++){
            sb.append(ch);
        }
        sb.insert(0 , 'A');
        sb.setCharAt(2, 'B');
        sb.deleteCharAt(0);
        sb.reverse();
        System.out.println(sb);
    }
}
