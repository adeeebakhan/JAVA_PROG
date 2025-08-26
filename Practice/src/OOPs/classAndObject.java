package OOPs;

public class classAndObject {
    public static void main(String[] args) {
        Pen p1 = new Pen();
        p1.setColor("Red");
        System.out.println(p1.getColor());
        p1.setTip(5);
        System.out.println(p1.getTip());
        p1.setColor("yellow");
        System.out.println(p1.getColor());

        /*BankAC Bank = new BankAC();
        Bank.name = "adeeba";
        Bank.setPassword("abcdef"); */

    }
}
class Pen {
    private String color;
    public int tip;

    //GETTERS
    String getColor(){
        return this.color;
    }

    int getTip(){
        return this.tip;
    }

    //SETTERS

    void setColor(String newColor){
        this.color = newColor;
    }
    void setTip(int newTip){
        this.tip = newTip;
    }
}


//class BankAC {
//    public String name;
//    private String password;
//    void setPassword(String pwd){
//        password = pwd;
//    }
//}