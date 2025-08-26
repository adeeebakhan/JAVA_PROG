package OOPs;

public class Constructors {
    public static void main(String[] args) {
        Stu stu1 = new Stu();
        Stu stu2 = new Stu("Adeeba");

        // COPY CONSTRUCTOR
        stu1.name = "adeeba";
        stu1.roll = 456;
        stu1.password = "abcd";
        stu1.marks[0] = 100;
        stu1.marks[1] = 90;
        stu1.marks[2] = 80;

        Stu s3 = new Stu(stu1); // copy
        s3.password = "xyz";
        stu1.marks[2] = 100;

        for(int i=0; i<3; i++){
            System.out.println(s3.marks[i]);
        }
    }
}
class Stu{
    String name;
    int roll;
    String password;
    int marks[];

    // shallow copy constructor
    /*Stu(Stu stu1){
        marks = new int[3];
        this.name = stu1.name;
        this.roll = stu1.roll;
        this.marks = stu1.marks;
    }*/

    //DEEP copy constructor
    Stu(Stu stu1){
        marks = new int[3];
        this.name = stu1.name;
        this.roll = stu1.roll;
        for(int i=0; i<marks.length; i++){
            this.marks[i] = stu1.marks[i];
        }
    }
    //NON - PARAMETERIZED
    Stu(){
        marks = new int[3];
        System.out.println("Constructor is called...");
    }

    // PARAMETERIZED
    Stu(String name){
        marks = new int[3];
        this.name = name;
    }

}
