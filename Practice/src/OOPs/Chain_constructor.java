package OOPs;
class demo{
    demo(int a){
        this("muii");
        System.out.println("int constructor called");
    }
    demo(){
        this(100);
        System.out.println("default constructor called");
    }
    demo(String b){
        System.out.println("String constructor called");
    }

}
public class Chain_constructor {
    public static void main(String[] args) {
        demo d = new demo();
//        demo d1 = new demo(10);
//        demo d2 = new demo("muii");

    }
}
