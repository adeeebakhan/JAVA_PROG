package Recursion;

public class N_power {
    public static int power(int x, int n){
        if(n==0){
            return 1;
        }
//        int xmn=power(x,n-1);
//        int xn=x*xmn;
//        return xn;
        return x * power(x, n-1);
    }

    //TC :O(n)


    //OPTIMIZED POWER
    public static int optimizedPower(int x, int n){
        if(n==0){
            return 1;
        }
        int halfPower = optimizedPower(x,n/2);
        int optimizedHalfPwrSq = halfPower * halfPower;

        if(n%2!=0){
            optimizedHalfPwrSq = x * optimizedHalfPwrSq;
        }
        return optimizedHalfPwrSq;

    }
    public static void main(String[] args) {
        //System.out.println(power(2,10));
        System.out.println(optimizedPower(2,5));

    }
}
