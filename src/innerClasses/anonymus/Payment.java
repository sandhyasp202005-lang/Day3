package innerClasses.anonymus;

public interface Payment {
    void pay();
}
class PaymentDemo{
    static void main(String[] args) {
        //Boilerplate code
        Payment p=new Payment(){
            public void pay(){
                System.out.println("Payment done using credit card");
            }
        };
        p.pay();
        //SCALA-Java 8 (Streams,Annotations,Lambdas,Reflection)
        Payment p1=() -> System.out.println("Cash Payment");
        p1.pay();
    }
}

/*
ℹ️Points to remember
⭐One-time implementation
⭐No need to create separate classes
⭐It is used in events & callback functions
 */
