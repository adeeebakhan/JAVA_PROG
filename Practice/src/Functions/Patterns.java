package Functions;
// Star pattern
/* public class functions.Patterns {
    public static void main (String[] args){
        for(int i=1; i<=4; i++){
            for(int y=1; y<=i; y++){
                System.out.print("*");
            }
            System.out.println();
        }

    }
} */
// Inverted Star pattern
/*public class functions.Patterns {
    public static void main (String[] args){
        for(int i=1; i<=4; i++){
            for(int j=1; j<=4-i+1; j++){
                System.out.print("*");
            }
            System.out.println();
        }

    }
}*/

//Half pyramid
/* public class functions.Patterns {
    public static void main (String[] args) {
        int num =1;
        for(int i=1; i<=4; i++){
            for(int j=1; j<=i; j++){
                System.out.print(j);
            }
            System.out.println();
        }
    }
}*/

//Character pattern

    /*public static void main (String[] args) {
        char ch = 'A';
        for(int i=1; i<=5; i++){
            for(int j=1; j<=i; j++){
                System.out.println(ch);
                ch++;
            }
        }
    } */


    // HOLLOW RECTANGLE
   /* public static void hollow_rect(int row, int col){
        for(int i = 1; i <= row; i++){
            for(int j = 1; j <= col; j++){
                if(i == 1 || i == row || j == 1 || j == col){
                    System.out.print("*");
                }
                else{
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }
    public static void main(String [] args){
        hollow_rect(7,10);
    } */

    // INVERTED HALF PYRAMID
    /* public static void half_pyramid(int n){
        // for rows
        for(int i=1; i<=n; i++){
            for(int j=1; j<=n-i; j++){
                System.out.print(" ");
            }
            for(int j=1; j<=i; j++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
    public static void main(String [] args){
        half_pyramid(7);
    } */

    // INVERTED HALF PYRAMID WITH NUMBER
    /* public static void inverted_pyramid_num(int n){
        for(int i=1; i<=n; i++){
            for(int j=1; j<=n-i+1; j++){
                System.out.print(j + " ");
            }
            System.out.println();
        }
    }
    public static void main(String[] args){
        inverted_pyramid_num(7);
    } */

    // FLOYD'S TRIANGLE
    /*public static void floyd_tri(int n){
        int count = 1;
        for(int i=1; i<=n; i++){
            for(int j=1; j<=i; j++){
                System.out.print(count+" ");
                count ++;
            }
            System.out.println();
        }
    }
    public static void main(String[] args){
        floyd_tri(5);
    }*/

    //0 1 TRIANGLE
   /* public static void zero_one_tri(int n){
        for(int i=1; i<=n; i++){
            for(int j=1; j<=i; j++){
                if((i+j) % 2 == 0){
                    System.out.print("1");
                }else {
                    System.out.print("0");
                }
            }
            System.out.println();
        }
    }
    public static void main(String[] args){
        zero_one_tri(5);
    } */

    // BUTTERFLY PATTERN
    public class Patterns {
    /*public static void butterfly(int n) {
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }
            for (int j = 1; j <= 2 * (n - i); j++) {
                System.out.print(" ");
            }
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
        for(int i=n; i>=1; i--){
            for(int j=1; j<=i; j++){
                System.out.print("*");
            }
            for(int j=1; j<=2*(n-i); j++){
                System.out.print(" ");
            }
            for(int j=1; j<=i; j++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
public static void main(String [] args){
    butterfly(6);
    } */

    // SOLID RHOMBUS
    /*public static void solid_rhombus(int n){
        for(int i=1; i<=n; i++){
            for(int j=1; j<=(n-i); j++){
                System.out.print(" ");
            }
            for(int j=1; j<=n; j++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
    public static void main(String[] args){
        solid_rhombus(7);
    } */

    // HOLLOW RHOMBUS
   /* public static void hollow_rhombus(int n){
        for(int i=1; i<=n; i++){
            for(int j=1; j<=(n-i); j++){
                System.out.print(" ");
            }
            for(int j=1; j<=n; j++){
                if(i==1 || i==n || j==1 || j==n){
                    System.out.print("*");
                }
                else{
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }
    public static void main(String[] args){
        hollow_rhombus(7);
    } */

    // DIAMOND PATTERN
    public static void diamond(int n){
        for(int i=1; i<=n; i++){
            for(int j=1; j<=(n-i); j++){
                System.out.print(" ");
            }
            for(int j=1; j<=(2*i)-1; j++){
                System.out.print("*");
            }
            System.out.println();
        }
        for(int i=n; i>=1; i--){
            for(int j=1; j<=(n-i); j++){
                System.out.print(" ");
            }
            for(int j=1; j<=(2*i)-1; j++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
    public static void main(String[] args){
        diamond(7);
    }
}





