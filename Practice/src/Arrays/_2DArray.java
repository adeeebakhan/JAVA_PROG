package Arrays;

import java.util.Scanner;

public class _2DArray {
    public static boolean search(int _2Darray[][], int key){
        for(int i=0; i<_2Darray.length; i++){
            for(int j=0; j<_2Darray[0].length; j++) {
                if(_2Darray[i][j]==key){
                    System.out.println("found at cell (" + i +"," + j + ")");
                    return true;
                }
            }
        }
        System.out.println("key not found");
        return false;
    }
    public static void main(String[] args){
        int _2Darray[][] = new int[3][3];
        int n = _2Darray.length; // total rows
        int m = _2Darray[0].length; // total columns

        Scanner sc = new Scanner(System.in);
        for(int i=0; i<n; i++){
            for(int j=0; j<m; j++){
                _2Darray[i][j] = sc.nextInt();
            }
        }
        for(int i=0; i<n; i++){
            for(int j=0; j<m; j++){
                System.out.print(_2Darray[i][j] + " ");
            }
            System.out.println();
        }
        search(_2Darray, 5);
    }
}
