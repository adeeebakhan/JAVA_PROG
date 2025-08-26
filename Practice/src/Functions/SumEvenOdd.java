package Functions;

import java.util.Scanner;

public class SumEvenOdd {
    public static void main(String[] args) {
        int evenSum = 0;
        int oddSum = 0;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of integers wants: ");
        int n = sc.nextInt();
        System.out.println("Enter the all integers: ");
        for (int i = 0; i < n; i++) {
            int num = sc.nextInt();

            if (num % 2 == 0) {
                evenSum += num;

            } else {
                oddSum += num;

            }

        }
        System.out.println("Even numbers sum : " + evenSum);
        System.out.println("Odd numbers sum is : " + oddSum);
    }
}