package Arrays;

public class subArray {
    public static void subarray(int num[]){
        int ts=0;
        int minSum = Integer.MAX_VALUE;
        int maxSum = Integer.MIN_VALUE;

        for(int i=0; i<num.length; i++){
            for(int j=i; j<num.length; j++){
                int sum=0;
                for(int k=i; k<=j; k++){
                    System.out.print(num[k] + " ");
                    sum +=num[k];

                }
                System.out.println("=> Sum: " + sum);
                ts++;
                System.out.println();
                if (sum < minSum) {
                    minSum = sum;
                }
                if (sum > maxSum) {
                    maxSum = sum;
                }
            }
            System.out.println();
        }
        System.out.println("total subarray: " + ts);
        System.out.println("Minimum subarray sum: " + minSum);
        System.out.println("Maximum subarray sum: " + maxSum);


    }
    public static void main (String[] args){
        int num[] = {2,3,4,5,6,7,8,9};
        subarray(num);
    }
}
