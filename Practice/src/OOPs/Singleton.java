package OOPs;

public class Singleton {
    int bankbalance = 12345678;
    static Singleton p1 = new Singleton(); // static object

    private Singleton(){
        // private constructor

    }
    static Singleton getObj(){
        return p1;
    }

    public static void main(String[] args) {
        Singleton sl = Singleton.getObj(); //object
        System.out.println(sl.bankbalance);

        Singleton s1 = Singleton.getObj(); //object
        System.out.println(s1.bankbalance);

    }
}
