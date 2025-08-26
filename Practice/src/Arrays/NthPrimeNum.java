package Arrays;

public class NthPrimeNum {
    public static void primeNum(int arr[], int key){
        int count=0;
        int arr2[] = new int[arr.length];
        for(int i=0; i< arr.length; i++){
            int divisor=0;
            for(int j=1; j<= arr[i]; j++){
                if(arr[i] % j == 0){
                    divisor++;
                }
            }
            if(divisor == 2){
                arr2[count] = arr[i];
                count++;
            }
        }
        for(int i=0; i<count; i++){
            System.out.print(arr2[i] + " ");
        }
        System.out.println();
        System.out.println(key + "th prime number is: " + arr2[key-1]);
    }
    public static void main(String[] args) {
        int key = 1;
        int arr[] = {1,2,3,4,5,6,7,8,9,10};
        primeNum(arr, key);
    }
}
