package Functions;

import java.util.Scanner;

public class averageNum {
//    public static void main(String[] args){
//        Scanner sc = new Scanner(System.in);
//        System.out.println("Enter a: ");
//        double a = sc.nextDouble();
//        System.out.println("Enter b: ");
//        double b = sc.nextDouble();
//        System.out.println("Enter c: ");
//        double c = sc.nextDouble();
//
//        System.out.println(avgNum(a,b,c));
//    }
//    public static double avgNum(double a, double b, double c){
//        return (a+b+c)/3;
//    }


    // EVEN ODD
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Number : ");
        int Number = sc.nextInt();

        if(isEven(Number)){
            System.out.println("Even");
        }else{
            System.out.println("Odd");
        }
    }
    public static boolean isEven(int Number){
        if(Number%2 == 0){
            return true;
        }
        else {
            return false;
        }

    }

}
