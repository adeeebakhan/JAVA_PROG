package Functions;

public class functions {
    // helloworld() is a function here
    public static void helloworld(){
        System.out.println("Hello, Adeeba");
        System.out.println("Hello, Adeeba");
        System.out.println("Hello, Adeeba");
    }
    public  static int calcSum(int num1, int num2){ // parameters or formal parameters
        int sum = num1 + num2;
        return  sum;
    }
    // BINOMIAL COFFICIENT
    private static int factorial(int n) {
        int f = 1;
        for(int i=1; i<=n; i++){
            f = f * i;
        }
        return f;
    }
    public static int binCoef(int n, int r){
        int fact_n = factorial(n);
        int fact_r = factorial(r);
        int fact_nr = factorial(n-r);

        int binCoef = fact_n/(fact_r * fact_nr);
        return binCoef;
    }


    public static void main (String[] args){
        /*Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        int sum = calcSum(a,b); // actual parameters or arguments
        System.out.println("sum : " + sum); */
        //helloworld();// function call

        // SWAP VALUES 
        /*int a = 5;
        int b = 10;

        int temp = a;
        a = b;
        b = temp;

        System.out.println("a: " + a);
        System.out.println("b: " + b); */

        System.out.println(binCoef(5, 2));

    }
}
