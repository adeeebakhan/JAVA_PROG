package Divide_Conquer_Algm;

public class Rotated_arr {
    public static int Search(int arr[], int target, int start, int end) {
        if(start > end){
            return -1;
        }
        int mid = start + (end-start)/2;

        // case - found
        if(arr[mid] == target){
            return mid;
        }
        //mid on L1
        if(arr[start] <= arr[mid]){

            // case a : left
            if(arr[start] <= target && target <= arr[mid]){
                return Search(arr,target,start,mid-1);
            }
            // case b : right
            else{
                return Search(arr,target,mid+1,end);
            }
        }
        // mid on L2
        else {
            // case c : right
            if(arr[mid] <= target && target <= arr[end]){
                return Search(arr,target,mid+1,end);
            }else{
                // case d : left
                return Search(arr,target,start,mid-1);
            }

        }

    }
    public static void main(String[] args) {
        int arr[] = {4,5,6,7,0,1,2};
        int target = 0;
        int target_idx = Search(arr,target, 0, arr.length-1);
        System.out.println(target_idx);
    }
}
