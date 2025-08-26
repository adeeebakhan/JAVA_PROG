package BitManipulation;

public class UpdateithBit {
    public static int clearBit(int n, int i){
        int BitMask = ~(1<<i);
        return n & BitMask;

    }

    public static int setBit(int n, int i){
        int BitMask = 1<<i;
        return n | BitMask;
    }

    public static int updateBit(int n,int i, int newBit){
        /*if(newBit == 0){
            return clearBit(n,i);
        }else{
            return setBit(n,i);
        } */
        n = clearBit(n, i);
        int BitMask = newBit << i;
        return n | BitMask;
    }
    public static void main(String[] args) {
        System.out.println(updateBit(10,2,1));

    }
}
