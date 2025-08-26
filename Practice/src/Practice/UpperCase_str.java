package Practice;

public class UpperCase_str {
    public static void main(String[] args) {
        String str = "BangAlore";
        int count=0;
        for(int i=0; i<str.length(); i++){
            char ch = str.charAt(i);
            if(Character.isUpperCase(ch)){
                count++;
            }
        }
        System.out.println("uppercase "  + count);
    }
}
