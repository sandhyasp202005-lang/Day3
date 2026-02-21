package oops.constructor;
//without Constuctor
public class Student {
    //instance variables
    int USN;
    String name;
    int marks;
    //Static is not for object-it directly belongs to the class
    static String college="SCE";    //use for common parameters college is same for all
   //Constuctor
    Student(String name,int USN,int marks){
        this.name=name;         //this current class
        this.USN=USN;           //super parent class
        this.marks=marks;

    }
    //Method
    void evaluateMarks(){
        if(marks>=40){
            System.out.println(name + " has PASSED");
        }else{
            System.out.println(name + " has FAILED");
        }
    }
    void studentDetails() {
        System.out.println(" Name " + this.name);
        System.out.println(" USN " + this.USN);
        System.out.println(" Marks " + this.marks);
        System.out.println(" College " + college);

    }
  public static void main(String[] args){
        Student s1=new Student("Viba",101,56);
//        s1.name="Vikrant";
//        s1.USN=101;
//        s1.marks=56;
        Student s2=new Student("Ved",102,35);
//        s2.name="Vikas";
//        s2.USN=102;
//        s2.marks=35;
        s1.evaluateMarks();
        s2.evaluateMarks();
        s1.studentDetails();
        s2.studentDetails();

    }
}
