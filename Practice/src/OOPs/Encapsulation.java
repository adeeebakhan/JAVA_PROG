package OOPs;

public class Encapsulation {
    public static void main(String[] args) {
        Student student1 = new Student();

        // Setting values using public setter methods
        student1.setName("Alice");
        student1.setAge(20);

        // Accessing values using public getter methods
        System.out.println("Student Name: " + student1.getName());
        System.out.println("Student Age: " + student1.getAge());

        // Attempting to set an invalid age (demonstrates validation)
        student1.setAge(-5);
        System.out.println("Student Age after invalid attempt: " + student1.getAge()); // Age remains 20
    }
}
class Student {
    // Private instance variables (data hiding)
    private String name;
    private int age;

    // Public getter method for name
    public String getName() {
        return name;
    }

    // Public setter method for name
    public void setName(String name) {
        this.name = name;
    }

    // Public getter method for age
    public int getAge() {
        return age;
    }

    // Public setter method for age with validation
    public void setAge(int age) {
        // Validation to ensure age is positive
        if (age > 0) {
            this.age = age;
        } else {
            System.out.println("Error: Age must be a positive value.");
        }
    }
}