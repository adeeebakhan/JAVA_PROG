package Functions;

import java.util.Scanner;

public class palindrome {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number: ");
        int num = sc.nextInt();

        if(isPalindrome(num)){
            System.out.println("Number is Palindrome");
        }
        else {
            System.out.println("Number is not Palindrome");
        }
    }
    public static boolean isPalindrome(int num){
        int myNum = num;
        int number = 0;
        while(num != 0) {
            int last = num % 10;
            number = number * 10 + last;
            num = num / 10;
        }
        if(myNum == number){
            return true;
        }else {
            return false;
        }
    }

}
