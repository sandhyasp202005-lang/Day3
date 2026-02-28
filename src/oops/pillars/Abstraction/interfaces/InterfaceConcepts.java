package oops.pillars.Abstraction.interfaces;

interface InterfaceConcepts {
    void display();
}
class A{
}
class B{
    static void main(String[] args) {
        A a=new A();
        B b=new B();
        //Old Java Code-Boring code:Boilerplate code
        InterfaceConcepts obj=new InterfaceConcepts() {
            @Override
            public void display(){
                System.out.println("Hello");
            }
            };
        //java 8 or 1.8 Lambda Expressions(Scala)
        InterfaceConcepts obj1=()-> System.out.println("Hello");

    }
}