package Recursion;

public class Decreasing_num {
    public static void printDec(int n){
        if(n==1){ // base case
            System.out.println(1);
            return;
        }
        System.out.print(n + " ");
        printDec(n-1);

    }
    public static void printInc(int n){
        if(n==1){
            System.out.print(1 +" ");
            return;
        }
        printInc(n-1);
        System.out.print(n + " ");
    }

    //FACTORIAL
    public static int factorial(int n){
        if(n==0){
            return 1;
        }
        int fact = factorial(n-1);
        int fac = n * fact;
        return fac;

        //space & time complexity = O(n)
    }

    //SUM OF FIRST NATURAL NUMBERS
    public static int sum(int n){
        if(n==1){
            return 1;
        }
        int Sum = sum(n-1);
        int Sum_N = n + Sum;
        return Sum_N;

        //space & time complexity = O(n)
    }

    //FIBONACCI NUMBER
    public static int fibonacci(int n){
        if(n==0 || n==1){
            return n;
        }
        int fb1 = fibonacci(n-1);
        int fb2 = fibonacci(n-2);

        int fib  = fb1 + fb2;
        return fib;

        //time complexity = O(2^n)
        //space complexity = O(n)
    }

    public static void main(String[] args) {
        int n = 5;
        //printDec(n);
        //printInc(n);
        //System.out.println(factorial(n));
        //System.out.println(sum(n));
        System.out.println(fibonacci(n));

    }
}
