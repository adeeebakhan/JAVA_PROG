package OOPs;

public class Polymorphism {
    public static void main(String[] args) {

        //METHOD OVERLOADING (COMPILE TIME)
        /*
        Calculator calc = new Calculator();
        System.out.println(calc.sum(1,2));
        System.out.println(calc.sum((float) 1.5,(float) 2.5));
        System.out.println(calc.sum(1,2,3)); */

        //METHOD OVERRIDING (RUN TIME)
        Deer de = new Deer(); //OBJECT
        de.eat();

    }
}
//METHOD OVERLOADING (COMPILE TIME)
class Calculator{
    int sum(int a, int b){
        return a+b;
    }
    float sum(float a, float b){
        return a+b;
    }
    int sum(int a, int b, int c){
        return a+b+c;
    }
}
//METHOD OVERRIDING (RUN TIME)
class Animal1{
    void eat(){
        System.out.println("eat anything");
    }
}
class Deer extends Animal{
    void eat(){
        System.out.println("eats grass");
    }
}
