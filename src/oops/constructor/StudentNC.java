package oops.constructor;

public class StudentNC {
    int USN;
    String name;
    int marks;
    void evaluateMarks(){
        if(marks>=40){
            System.out.println(name + " has PASSED");
        }else{
            System.out.println(name + " has FAILED");
        }
    }

    static void main(String[] args) {
        StudentNC s1=new StudentNC();
        s1.name="Vikrant";
        s1.USN=101;
        s1.marks=56;
        StudentNC s2=new StudentNC();
        s2.name="Vikas";
        s2.USN=102;
        s2.marks=35;
        s1.evaluateMarks();
        s2.evaluateMarks();

    }
}


