package Practice;

import java.util.Scanner;

public class reverse_number {
    public static void main(String[] args) {
        System.out.println("enter the number: ");
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int num = 0;
        int rev = 0;
        while(a > 0){
            num = a % 10; // last digit
            rev =  rev * 10 + num; // add in reversed
            a = a / 10; // remove last digit
        }
        System.out.println(rev);
    }
}
