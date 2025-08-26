package Practice;

import java.util.Scanner;

public class palindrome {
    public static void main(String[] args) {
        System.out.println("enter the num: ");
        Scanner sc = new Scanner(System.in);
        int count= sc.nextInt();
        int num = count;
        int rev = 0;
        while(num>0){
            int digit = num % 10;
            rev = rev * 10 + digit;
            num = num / 10;
        }
        if (count==rev){
            System.out.println("palindrome");
        }else{
            System.out.println("not palindrome");
        }
    }
}
