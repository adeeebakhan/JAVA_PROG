package Arrays;

import java.lang.reflect.Array;

public class Transpose {
    public static void Transpose(int arr[][]) {
        int row = arr.length;
        int col = arr[0].length;
        int transpose[][] = new int[col][row]; // new matrix define

        for (int i = 0; i < row; i++) {
            for (int j = 0; j < col; j++) {
                transpose[j][i] = arr[i][j]; // assigning row , col of arr into transpose
            }
        }
        System.out.println("Transpose: ");
        for(int i=0; i< transpose.length; i++){
            for(int j=0; j<transpose[0].length; j++) {
                System.out.print(transpose[i][j] + " ");
            }
            System.out.println();
        }
    }
    public static void main(String[] args) {
        int arr[][] = {{1, 2, 3}, {4, 5, 6}};
        Transpose(arr);
    }
}
