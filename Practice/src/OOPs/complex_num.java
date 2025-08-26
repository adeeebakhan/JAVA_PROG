package OOPs;

import java.util.Scanner;

public class complex_num {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter real and imaginary part of first complex number : ");
        int r1 = sc.nextInt();
        int i1 = sc.nextInt();
        Complex c1 = new Complex(r1,i1); // object c1


        System.out.println("Enter real and imaginary part of second complex number:");
        int r2 = sc.nextInt();
        int i2 = sc.nextInt();
        Complex c2 = new Complex(r2,i2);

       Complex sum = c1.add(c2);
       Complex dif = c1.diff(c2);
       Complex pro = c1.mul(c2);

        System.out.print("Sum: ");
        sum.display();

        System.out.print("Difference: ");
        dif.display();

        System.out.print("Product: ");
        pro.display();

    }
}
class Complex{ // CLASS
    int real;
    int imaginary;

    //constructor
    Complex(int r, int i){
        this.real = r;
        this.imaginary = i;
    }
    Complex add(Complex c){ //METHOD
        return new Complex(real + c.real, imaginary + c.imaginary);
    }
    Complex diff(Complex c){
        return new Complex(real - c.real, imaginary - c.imaginary);
    }
    Complex mul(Complex c){
        int r = real * c.real - imaginary * c.imaginary;
        int i = real * c.imaginary + imaginary * c.real;
        return new Complex(r,i);
    }
    void display(){
        System.out.println(real + " + " + imaginary + "i");
    }

}