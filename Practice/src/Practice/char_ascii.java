package Practice;

import java.util.Scanner;

public class char_ascii {
    public static void main(String[] args) {
        System.out.println("Enter a character: ");
        Scanner sc = new Scanner(System.in);
        String val = sc.nextLine();
        String values[] = val.split(" ");
        for(String v : values){
            int ascii = Integer.parseInt(v);
            char ch = (char)ascii;
            System.out.println("char for value is : "  + ch);
        }
    }
}

//ritk wants a magic board which displays a character for a
// corresponding number for a science project . help him to develop such an application when the
// digit 65, 66, 67, 68 the alphabets a b c d are displayed.

// java prog to count how many vovels in string given by user.