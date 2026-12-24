import java.util.*;
public class HybridInheritance {
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        FishHybrid goldfish = new FishHybrid();
        SharkHybrid whiteshark = new SharkHybrid();
        PeacockHybrid whitepeacock = new PeacockHybrid();
        HumanHybrid h1 = new HumanHybrid();
        DogHybrid doggy = new DogHybrid();
        goldfish.swim();
        whiteshark.fastswims();
        whitepeacock.feather();
        h1.thinking();
        doggy.speak();
    }
}
class AnimalHybrid{
    void eat(){
        System.out.println("Eats");
    }
    void breath(){
        System.out.println("Breathes");
    }
}
class FishHybrid extends AnimalHybrid{
    void swim(){
        System.out.println("Swims");
    }
}
class SharkHybrid extends FishHybrid{
    void fastswims(){
        System.out.println("Dangerous");
    }
}
class BirdHybrid extends AnimalHybrid{
    void fly(){
        System.out.println("Flys");
    }
}
class PeacockHybrid extends BirdHybrid{
    void feather(){
        System.out.println("Dreamy");
    }
}
class MammalHybrid extends AnimalHybrid{
    void walk(){
        System.out.println("Walks");
    }
}
class HumanHybrid extends MammalHybrid{
    void thinking(){
        System.out.println("Intelligent");
    }
}
class DogHybrid extends MammalHybrid{
    void speak(){
        System.out.println("Bark");
    }
}
