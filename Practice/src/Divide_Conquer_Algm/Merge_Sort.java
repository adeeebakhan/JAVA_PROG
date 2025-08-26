package Divide_Conquer_Algm;

public class Merge_Sort {
    public static void printArr(int arr[]){
        for(int i=0; i< arr.length; i++){
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }
    public static void mergeSort(int arr[], int start, int end){
        //BASE CASE
        if(start >= end){
            return;
        }


        int mid = start + (end - start) / 2; //MID INDEX
        mergeSort(arr,start,mid); //LEFT PART
        mergeSort(arr,mid+1,end); //RIGHT PART
        merge(arr,start,mid,end); //MERGE

    }
    public static void merge(int arr[], int start, int mid, int end){
        int temp[] = new int[end-start+1];
        int i = start; //iterator for start
        int j = mid+1; //iterator for end
        int k = 0; //iterator for temp arr

        while(i <= mid && j<=end){
            if(arr[i] < arr[j]){
                temp[k] = arr[i];
                i++;
            }else{
                temp[k] = arr[j];
                j++;
            }
            k++;
        }
        // left part
        while(i <= mid){
            temp[k++] = arr[i++];
        }
        // right part
        while(j <= end){
            temp[k++] = arr[j++];
        }
        // copy temp arr to original
        for(k=0, i=start; k<temp.length; k++, i++){
            arr[i] = temp[k];
        }

    }
    public static void main(String[] args) {
        int arr[] = {6,3,9,5,2,8,-2};
        mergeSort(arr,0, arr.length-1);
        printArr(arr);
    }
}
