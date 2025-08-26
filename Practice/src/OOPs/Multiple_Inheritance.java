package OOPs;

public class Multiple_Inheritance {
    public static void main(String[] args) {
        Bear b = new Bear();
        b.eatMeat();
        b.eatPlants();

    }
}
interface Carnivore{
    void eatMeat();
}
interface Herbivore{
    void eatPlants();
}
class Bear implements Carnivore, Herbivore{
    public void eatMeat(){
        System.out.println("Bear eat meat");
    }

    public void eatPlants(){
        System.out.println("Bear eat Plants");
    }
}