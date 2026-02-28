package oops.pillars.Abstraction.interfaces;

public interface Animals{
    /*
    Interfaces methods are completely abstract and cannot have a body
     */
    void run();
    void sound();
}
class Dog implements Animals{
    @Override
    public void sound(){
        System.out.println("Dogs Bark");
    }
    @Override
    public void run(){
        System.out.println("Dogs run fast");
    }
}
class Cat implements Animals{
    @Override
    public void sound(){
        System.out.println("Cat meows");
    }
    @Override
    public void run(){
        System.out.println("Cats run fast");
    }
}
class Demo{
    static void main(String[] args) {
        Cat cat=new Cat();
        Dog dog=new Dog();
        cat.run();
        cat.sound();
        dog.run();
        dog.sound();
    }
}