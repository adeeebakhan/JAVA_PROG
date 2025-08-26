package OOPs;

public class Super_keyword {
    public static void main(String[] args) {
        Horse2 h = new Horse2();
        System.out.println(h.color);

    }
}
class Animal3{
    String color;
    Animal3(){
        System.out.println("animal constructor is called");
    }
}
class Horse2 extends Animal3{
    Horse2(){
        //super(); // it will call animal class i.e immediate parent class
        super.color = "brown";
        System.out.println("horse constructor is called");
    }
}
