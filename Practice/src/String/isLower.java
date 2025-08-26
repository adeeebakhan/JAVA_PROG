package String;

import java.util.Scanner;

public class isLower {

    public static int isLower(){
        int count = 0;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the String: ");
        String str1 = sc.nextLine();
        for(int i=0; i<str1.length(); i++){
            if(Character.isLowerCase(str1.charAt(i))){
                count++;
            }
        }
        System.out.println("Number of lower case: " + count);
        return count;
    }
    public static void main(String[] args) {
        isLower();
    }
}
