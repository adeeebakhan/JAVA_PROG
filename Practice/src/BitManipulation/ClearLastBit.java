package BitManipulation;

public class ClearLastBit {
    public static int clearLast(int n, int i){
        int BitMask = (~0)<<i;
        return n & BitMask;
    }
    public static void main(String[] args) {
        System.out.println(clearLast(15, 2));
    }
}
