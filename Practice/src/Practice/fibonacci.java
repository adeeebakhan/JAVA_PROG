package Practice;

import java.util.Scanner;

public class fibonacci {
    public static void main(String[] args) {
        System.out.println("enter the number of terms: ");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int first = 0;
        int second = 1;
        for(int i=0; i<n; i++){
            System.out.print(first + " ");
            int next = first + second;
            first = second;
            second = next;

        }


    }
}
