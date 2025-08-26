package OOPs;
class demo2{
   demo2(){
       System.out.println("super excuted");
   }
}
class demo3 extends demo2{
    demo3(){
        super();
        System.out.println("extended class");
    }
}
public class super_keyword_callable {
    public static void main(String[] args) {
        new demo3();

    }
}
