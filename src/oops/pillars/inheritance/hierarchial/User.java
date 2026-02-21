package oops.pillars.inheritance.hierarchial;

public class User {
    void role(){
        System.out.println("Generic user");
    }
}
class Admin extends User{
    @Override
    void role(){
        System.out.println("Adimn user");
    }
}
class Guest extends User{
    @Override
    void role(){
        System.out.println("Guest user");
    }
}
class Demo{
    static void main(String[] args) {
        User u1=new User();
        User u2=new Admin();
        User u3=new Guest();
        u1.role();
        u2.role();
        u3.role();

    }
}
