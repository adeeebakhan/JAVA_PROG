package OOPs;

public class Static_Keyword {
    public static void main(String[] args) {
        Student1 s1 = new Student1();
        s1.schoolName = "JMV";

        Student1 s2 = new Student1();
        System.out.println(s2.schoolName);

        Student1 s3 = new Student1();
        s3.schoolName = "ABC"; // school name will change in all


    }
}
class Student1{
    String name;
    int roll;

    static String schoolName;

    void setName(String name){
        this.name = name;
    }
    String getName(){
        return this.name;
    }
}
