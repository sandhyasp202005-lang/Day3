package innerClasses.memberInnerClass;

public class Outer {
    private int x=10;
    class Inner{
        void display(){
            System.out.println("The value of x is "+ x);
        }
    }

    static void main(String[] args) {
        Outer out=new Outer();
        Outer.Inner in=out.new Inner();
        in.display();
    }
}
