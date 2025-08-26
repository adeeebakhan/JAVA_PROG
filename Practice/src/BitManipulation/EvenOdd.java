package BitManipulation;

public class EvenOdd {
    public static void OddEven(int n){
        int bitMask = 1;
        if((n & bitMask) == 0){
            System.out.println("Number is even");
        }else{
            System.out.println("Number is odd");
        }

    }

    public static void main(String[] args) {
        OddEven(3);
        OddEven(12);
        OddEven(44);
        OddEven(73);
    }
}
