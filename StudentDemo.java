public class StudentDemo {
    public static void main(String[] args) {
        Student s1 = new Student();
        s1.name = "Pragati";
        s1.rollNumber = 1;
        s1.branch = "CS";

        Student s2 = new Student();
        s2.name = "Prerana";
        s2.rollNumber = 2;
        s2.branch = "IT";

        s1.display();
        s2.display();
    }
}

class Student {
    String name ;
    int rollNumber;
    String branch;

    void display() {
        System.out.println("Name: " + name);
        System.out.println("Roll Number: " + rollNumber);
        System.out.println("Branch: " + branch);
        System.out.println();
    }
}

        

