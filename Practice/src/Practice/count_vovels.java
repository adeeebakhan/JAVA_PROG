package Practice;

import org.w3c.dom.ls.LSOutput;

import java.util.Scanner;

public class count_vovels {
    public static void main(String[] args) {
        System.out.println("enter the string: ");
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        str = str.toLowerCase();
        int[] arr = {'a', 'e', 'i', 'o', 'u'};
        int cout = 0;
        for(int i = 0 ; i<str.length(); i++){
            char ch = str.charAt(i);
            for(int j=0; j< arr.length; j++){
            if(ch == arr[j]) {
                cout++;
            }
            }
        }
        System.out.println("total number of vovels: " + cout);
    }
}
//take word from user and reverse order
