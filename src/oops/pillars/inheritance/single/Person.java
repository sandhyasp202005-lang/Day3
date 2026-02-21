package oops.pillars.inheritance.single;

public class Person {
    String name;

    Person(String name) {
        this.name = name;
    }
}
    class Student extends Person {
        int rollno;

        Student(int rollno, String name) {
            super(name);
            this.rollno = rollno;
        }

        void display() {
            System.out.println(rollno + " " + name);
        }


        static void main(String[] args) {
            Student s=new Student(101,"Rahul");
                    s.display();

        }
    }

