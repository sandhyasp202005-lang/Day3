package oops.copyObjects;

public class Employee {
    int id;
    String name;

    public Employee(int id, String name) {
        this.id = id;
        this.name = name;
    }
        void display(){
            System.out.println(id+ " " + name);
        }
        static Employee copy(Employee e){
            return new Employee(e.id,e.name);
        }
         static void main(String[] args){
            Employee e1=new Employee(101,"Amit");
            Employee e2=Employee.copy(e1);
            e2.display();
        }
        //Doesn't matter where u add.this executes before the main class
        static{
        System.out.println("Start of Execution!");
            System.out.println("Db loading");
            System.out.println("Internet protocol loading");
        }
    }

