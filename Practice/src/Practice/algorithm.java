package Practice;

public class algorithm {

    /* BUBBLE SORT
    public static void Bubble(int arr[]){
        for(int i=0; i< arr.length-1; i++){
            for(int j=0; j< arr.length-i-1; j++){
                if(arr[j]>arr[j+1]){
                    int temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;
                }
            }
        }
    } */

    /* SELECTION SORT
    public static void Selection(int arr[]){
        int n = arr.length;
        for(int i=0; i<n-1; i++){
            int min_idx = i;
            for(int j=i+1; j<n; j++){
                if(arr[j] < arr[min_idx]){
                    min_idx = j;
                }
            }
            int temp = arr[i];
            arr[i] = arr[min_idx];
            arr[min_idx] = temp;
        }
    } */

    /* INSERTION SORT
    public static void Insertion(int arr[]){
        int n = arr.length;
        for(int i=1; i<n; i++){
            int curr = arr[i];
            int prev = i-1;
            while(prev>=0 && arr[prev]>curr){
                arr[prev+1] = arr[prev];
                prev--;
            }
            arr[prev+1] = curr;
        }
    }
    */

    public static void main(String[] args) {
        int arr[] = {3,6,2,1,8,7,4,5,3,1};
        //Bubble(arr);
        //Selection(arr);
        //Insertion(arr);
        System.out.println("sorted array: ");
        for(int num : arr){
            System.out.print(num + " ");
        }

    }
}
