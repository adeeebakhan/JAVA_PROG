package Arrays;

public class elementCount {
    public static boolean elementCount(int arr[]){

        for(int i=0; i<arr.length; i++){
            for(int j = i+1; j<arr.length; j++){
                if(arr[i] == arr[j]){
                    return true;
                }
            }
        }
        return false;
    }
    public static void main(String[] args) {
        int arr[] = { 2, 3, 1};
        System.out.println(elementCount(arr));

    }
}
