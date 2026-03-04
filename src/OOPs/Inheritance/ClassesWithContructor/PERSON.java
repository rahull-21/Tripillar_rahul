package OOPs.Inheritance.ClassesWithContructor;

public class PERSON {
    String FirstName;
    String LastName;

    PERSON(String FirstName, String LastName){
        this.FirstName = FirstName;
        this.LastName = LastName;
    }
}

class Student extends PERSON {
    int usn;

    Student(String FirstName, String LastName, int usn){
        super(FirstName, LastName);
        this.usn = usn;
    }

    public Student(String FirstName, String LastName) {
        super(FirstName, LastName);
    }
}

class Driver {
    public static void main(String[] args) {
        Student s1 = new Student("Rahul", "Gowda");
        System.out.println("Student s1");
    }
}