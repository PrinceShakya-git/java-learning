import java.util.*;
public class Interfaces {
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        Queen q = new Queen();
        Bear b = new Bear();
        q.moves();
        b.eats();
    }
}
interface Chessplayer{
    void moves();
}

class Queen implements Chessplayer{
    public void moves(){
        System.out.println("Up , Down , Left , Right , Diagonal(in all 4 directions)");
    }
}

class Rook implements Chessplayer{
    public void moves(){
        System.out.println("Up , Down , Left , Right");
    }
}

class King implements Chessplayer{
    public void moves(){
        System.out.println("Up , Down , Left , Right , Diagonal-(by 1 step)");
    }
}





//Now implementation of Multiple Inheritance Through Interfaces

interface Herbivore{
    void eats();
}

interface Carnivore{
    void eats();
}

class Bear implements Herbivore , Carnivore{
    public void eats(){
        System.out.println("Eats plants and Meat");
    }
}
