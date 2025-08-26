package OOPs;

public class Inheritance {
    public static void main(String[] args) {
        /*fish shark = new fish();
        shark.eat(); */

        /*Dog dobby = new Dog();
        dobby.eat();
        dobby.legs = 4;
        System.out.println(dobby.legs); */

    }
}
    //BASE CLASS
    class Animal {
        String color;

        void eat(){
            System.out.println("eat");
        }
        void breathe(){
            System.out.println("breathe");
        }
    }
    //HIERARCHICAL INHERITANCE
    class Mammal extends Animal{
    void walk(){
        System.out.println("walk");
    }
    }
    class Fish extends Animal{
    void swim(){
        System.out.println("swim");
    }
    }
    class Bird extends Animal{
    void fly(){
        System.out.println("fly");
    }
    }

    // MULTILEVEL INHERITANCE
//    class Dog extends Mammal{
//    String breed;
//    }

    //DERIVED CLASS
   /* class fish extends Animal{
        int fins;

        void swim(){
            System.out.println("swims in water");
        }
    }
 */
