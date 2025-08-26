package Practice;

import java.util.Arrays;

public class Array_sort {
    public static void main(String[] args) {
        int a[] = {0,1,0,2,-1,3,7,0};
        int count = 0;
        Arrays.sort(a);
        int b[] = a;
        for(int i=0; i<a.length; i++){
            if(a[i]==0){
                count++;
            }
        }
        for(int i=0; i<b.length; i++){
            if(b[i] != 0){
                System.out.print(b[i] + " ");
            }
        }
        for(int i=0; i<count; i++){
            System.out.print(0 + " ");
        }
    }
}
