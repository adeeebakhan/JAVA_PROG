package OOPs;

public class Abstraction {
    public static void main(String[] args) {
//        Horse h = new Horse();
//        h.eat();
//        h.walk();
//        Chicken c = new Chicken();
//        c.eat();
//        c.walk();
//        System.out.println(h.color);
        Mustang myHorse = new Mustang();
        //Animal-> Horse -> Mustang

    }
}
abstract class Animal2{
    String color;
    Animal2(){
//        color = "brown";
        System.out.println("animal constructor called");
    }
    void eat(){ // non-abstract method
        System.out.println("animal eats");
    }

    abstract void walk(); // abstract method -> no implementation
}
class Horse extends Animal2{

    Horse(){
        System.out.println("Horse constructor called");
    }

    void chnageColor(){
        color = "dark brown";
    }
    void walk(){
        System.out.println("walks on 4 legs");
    }
}

class Mustang extends Horse{
    Mustang(){
        System.out.println("constructor called");

    }
}
class Chicken extends Animal2{

    void chnageColor(){
        color = "yellow";
    }
    void walk(){
        System.out.println("walks on 2 legs");
    }
}