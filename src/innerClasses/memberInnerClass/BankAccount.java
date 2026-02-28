package innerClasses.memberInnerClass;

public class BankAccount {
    private double balance=10000;
    class Transaction{
        void withdraw(double amount){
            if(amount<=balance){
                balance-=amount;
                System.out.println("Withdrawn:"+amount);
            }else{
                System.out.println("Insufficient Funds");
            }
        }
    }

    static void main(String[] args) {
        BankAccount account=new BankAccount();
        //Outer.Inner in_object=out_object.new Inner();
        BankAccount.Transaction tx=account.new Transaction();
        tx.withdraw(3000);
        tx.withdraw(2000);
        System.out.println(account.balance);
    }
}
/*
ℹ️Points to remember
⭐transaction belongs to specific amount
⭐Direct access to private variable balance
⭐Clean encapsulation⭐⭐⭐
 */