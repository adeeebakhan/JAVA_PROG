package Functions;

//METHOD OVERLOADING
// using parameters
public class methodOverloading {
    /* public static int sum(int a, int b){
        return a + b;
    }
    public static int sum(int a, int b, int c){
        return a + b + c;
    }
    public static void main (String[] args){
        System.out.println(sum(3, 4));
        System.out.println(sum(3, 6, 9));
    } */


// using data types
/* public static int sum(int a, int b){
    return a + b;
}
public static float sum(float a, float b){
    return a + b;
}
public static void main (String[] args){
    System.out.println(sum(3, 4));
    System.out.println(sum(3.9f, 6.7f));
} */

    public static boolean isPrime(int n){
        // corner case
        if(n == 2){
            return true;
        }
        boolean isPrime = true;
//        for(int i=2; i<=n-1; i++)
          for(int i = 2; i<= Math.sqrt(n); i++){ // optimized
            if(n % i == 0){
                return false;
            }
        }
        return true;
    }
    // prime number in range
    public static void primesInRange(int n){
        for(int i=2; i<= n; i++){
            if(isPrime(i)){
                System.out.print(i + " ");
            }
        }
        System.out.println();
    }
    public static void main(String[] args){
        //System.out.println(isPrime(5));
        primesInRange(20);
    }
}
