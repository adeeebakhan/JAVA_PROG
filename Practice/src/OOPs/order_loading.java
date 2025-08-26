package OOPs;
class order{
    order(){
        System.out.println("default constructor excuted");
    }
    static{
        System.out.println("static class");
    }
    {
        System.out.println("non-static class");
    }
}
public class order_loading {
    public static void main(String[] args) {
        new order();

    }
}
