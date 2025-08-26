package Arrays;

public class Numberof7 {
    public static int number(int arr[][], int key){
        int count = 0;
        for(int i=0; i< arr.length; i++){
            for(int j=0; j<arr[0].length; j++){
                if(arr[i][j] == key){
                    count++;
                }
            }
        }
        System.out.println("Number of 7: " + count);
        return count;
    }
    public static void main(String[] args) {
        int key = 4;
        int arr[][] = { {4,7,8},{8,8,7} };
        number(arr,key);
    }
}
