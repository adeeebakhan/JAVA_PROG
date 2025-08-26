package Practice;

import java.util.Scanner;

public class Armstrong_Num {
    public static void main(String[] args) {
        System.out.println("enter the number: ");
        Scanner sc = new Scanner(System.in);
        int count = 0;
        int num = sc.nextInt();
        int originalNum = num;
        int temp = num;
        int digit = 0;
        int arm = 0;
        while (temp > 0) {
            digit = temp % 10;
            count++;
            temp = temp / 10;
        }
        temp = num;
        while(temp > 0){
            digit = temp % 10;
            int pow = (int) Math.pow(digit, count);
            temp = temp / 10;
            arm = arm + pow;
        }
        if(arm == num){
            System.out.println("arm");
        }else{
            System.out.println("not arm");
        }

    }
}
