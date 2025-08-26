package Practice;

public class str_reverse {
    public static void main(String[] args) {
        String str = "All cows eat grass";
        String c[] = str.split(" ");
        String str1 = "";
        for(int i=0; i<c.length; i++){
            StringBuilder sb = new StringBuilder(c[i]);
            str1 = str1 + sb.reverse() + " ";
        }
        System.out.println(str1.trim());
    }
}
