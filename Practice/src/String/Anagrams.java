package String;

import java.lang.reflect.Array;
import java.util.Arrays;

public class Anagrams {
    public static boolean anagrams(){
        String str1 = "race";
        String str2 = "care";
        char[] arr = str1.toCharArray();
        char[] arr1 = str2.toCharArray();
        Arrays.sort(arr);
        Arrays.sort(arr1);
        String str3 = new String(arr);
        String str4 = new String(arr1);
        if(str3.equals(str4)){
            System.out.println("String are anagrams");
        }else{
            System.out.println("Strings are not anagrams");
        }
        return true;
    }
    public static void main(String[] args) {
        anagrams();

    }
}
