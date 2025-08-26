package Practice;

public class find_key_num {
    public static boolean findNumber(int arr[], int key){
        for(int i=0; i< arr.length; i++){
            if(arr[i]==key){
                return true;
            }
        }
        return false;
    }
    public static void main(String[] args) {
        int key = 2;
        int arr[] = {3,10,2,7};
        System.out.println(findNumber(arr, key));

        // time O(n)
        // space O(1)

    }
}
/*import java.util.Arrays;

public class FindKeyBinary {
    public static boolean findNumber(int arr[], int key) {
        Arrays.sort(arr); // Must sort before binary search
        return Arrays.binarySearch(arr, key) >= 0;
    }

    public static void main(String[] args) {
        int key = 2;
        int arr[] = {3, 10, 2, 7};
        System.out.println(findNumber(arr, key));  // Output: true
    }
}

Total = O(n log n) (better than O(n)
*/
