package oops.pillars.inheritance.multilevel;

public class SimpleCalculator {
    void add(int a,int b){
        System.out.println(a+b);
    }
}
class AdvancedCalculator extends SimpleCalculator{
    void subtract(int a,int b){
        System.out.println(a-b);
    }
}
class SuperAdvancedCalculator extends AdvancedCalculator{
    void square(int x){
        System.out.println("x*x");
    }
    void product(int x,int y){
        System.out.println("x*y");

    }
}
class MultiLevelDemo{
static void main(String[] args) {
    System.out.println("1");
    SimpleCalculator c1=new SimpleCalculator();
    c1.add(1,2);
    System.out.println("2");
    AdvancedCalculator c2=new AdvancedCalculator();
    c2.add(1,2);
    c2.subtract(10,4);
    System.out.println("3");
    SuperAdvancedCalculator c3=new SuperAdvancedCalculator();
    c3.add(2,5);
    c3.subtract(12,2);
    c3.square(2);
    c3.product(3,4);
}


}
