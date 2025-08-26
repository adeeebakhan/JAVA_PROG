package BackTracking;

public class SubSet {
    public static void findSubset(String str, String ans, int i){
        //base case
        if(i==str.length()){
            System.out.println(ans);
            return;
        }
        // yes choice
        findSubset(str,ans+str.charAt(i),i+1);

        // no choice
        findSubset(str, ans, i+1);

    }

    // TIME COMPLEXITY - O(n * 2^n)

    
    public static void main(String[] args) {
        String str = "abc";
        findSubset(str,"",0);

    }
}
