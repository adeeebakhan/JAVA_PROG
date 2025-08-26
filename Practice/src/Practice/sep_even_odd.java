package Practice;

public class sep_even_odd {
    public static void main(String[] args) {
        int a[] = {2, 3, 7, 3, 0, 8, 9};
        System.out.print("even num: ");
        for (int i = 0; i < a.length; i++) {
            if (a[i] % 2 == 0) {
                System.out.print(a[i] + " ");
            }
        }
        System.out.println();
        System.out.print("odd num: " );
        for (int i = 0; i < a.length; i++) {
            if (a[i] % 2 != 0) {
                System.out.print(a[i] + " ");
            }
        }
    }
}
