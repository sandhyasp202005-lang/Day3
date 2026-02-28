package oops.pillars.inheritance.multiple;

interface browser1{
    void browser1();
}
interface browser2{
   void browser2();
}
interface browser3{
    void browser3();
}
class Browsers implements browser1,browser2,browser3 {
    @Override
    public void browser1() {
        System.out.println("Google Chrome");
    }
    @Override
    public void browser2() {
        System.out.println("Safari");
    }
    @Override
    public void browser3() {
        System.out.println("Mozilla Firefox");
    }
}
class Demo{
    static void main(String[] args) {
        Browsers browsers=new Browsers();
        browsers.browser1();
        browsers.browser2();
        browsers.browser3();
    }
}