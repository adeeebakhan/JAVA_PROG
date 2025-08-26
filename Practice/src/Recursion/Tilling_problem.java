package Recursion;

public class Tilling_problem {
    public static int TillingProblem(int n){ // 2 X n (floor size)
        // base case
        if(n==0 || n==1){
            return 1;
        }

        // vertical tiles
        int verticalTiles = TillingProblem(n-1);

        // horizontal tiles
        int horizontalTiles = TillingProblem(n-2);

        int totalWays = verticalTiles + horizontalTiles;
        return totalWays;


    }

    public static void main(String[] args) {
        System.out.println(TillingProblem(2));

    }
}
