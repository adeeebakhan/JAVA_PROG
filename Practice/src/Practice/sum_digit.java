package Practice;

import java.util.Scanner;

public class sum_digit {
    public static void main(String[] args) {
        System.out.println("enter number: ");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int temp = n;
        int sum = 0;
        int digit = 0;
        while (n>0){
            digit = n % 10;
            n = n / 10;
            sum = sum + digit;
        }
        System.out.println(sum);
    }
}
