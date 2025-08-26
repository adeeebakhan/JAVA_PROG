package Practice;

import java.util.Scanner;

public class reverse_str {
    public static void main(String[] args) {
        System.out.println("enter the word: ");
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
//        StringBuilder sb = new StringBuilder(str);
//        System.out.println("reverse: " + sb.reverse());
        char ch;
        String str1 = "";
        for(int i=0; i<str.length(); i++){
            ch = str.charAt(i);
            str1 = ch + str1;
        }
        System.out.println(str1);

    }
}
