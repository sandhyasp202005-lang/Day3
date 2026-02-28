package oops.pillars.inheritance.ManualOverride;

public interface Cat {
    default void sound(){
        System.out.println("Meow");
    }
}
interface Dog{
    default void sound(){
        System.out.println("Woof");
    }
}
class Cog implements Cat,Dog{
    public void sound(){
        //System.out.println("Some sound");
        //Cat.super.sound();

        Cat.super.sound();
        Dog.super.sound();
    }
}
class Demo{
    static void main(String[] args) {
        Cog cog=new Cog();
        cog.sound();
        cog.sound();
    }
}