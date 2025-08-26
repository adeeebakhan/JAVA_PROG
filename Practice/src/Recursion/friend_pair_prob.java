package Recursion;

public class friend_pair_prob {
    public static int friendPair(int n){
        if(n==1 || n==2){
            return n;
        }
//        //single choice
//        int singleChoice = friendPair(n-1);
//
//        // pair choice
//        int pairChoice = friendPair(n-2);
//        int pairWays = (n-1) * pairChoice;
//
//        //total ways
//        int totalWays = singleChoice + pairWays;
//        return totalWays;

        return friendPair(n-1) + (n-1) * friendPair(n-2);
    }

    public static void main(String[] args) {
        System.out.println(friendPair(3));

    }
}
