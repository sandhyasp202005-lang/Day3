package oops.pillars.polymorphism.overriding;

public class Animal {
    void eat(){
        System.out.println("normal food");
    }
    void sound(){
        System.out.println("normal sound");
    }
}
class Dog extends Animal{
    @Override
    void sound(){
        System.out.println("Dog barks");
    }
}
class Puppy extends Dog{
    @Override
    void eat(){
        super.eat();
        System.out.println("drinks milk");
    }
}
class Animals{
    static void main(String[] args) {
        Animal animal=new Animal();
        animal.eat();
        animal.sound();
    }
}