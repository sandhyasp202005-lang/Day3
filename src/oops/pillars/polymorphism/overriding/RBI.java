package oops.pillars.polymorphism.overriding;

public class RBI {
    double rateOfInterest(){
        return 6.5;
    }
}
class ICICI extends RBI{
    @Override
    double rateOfInterest(){
        return 7.2;
    }
}
class HDFC extends RBI{
    @Override
    double rateOfInterest(){
        return 6.2;
    }

}
class Demo{
    static void main(String[] args) {
        RBI b1=new RBI();
        ICICI b2=new ICICI();
        HDFC b3=new HDFC();
        System.out.println("RBI:"+b1.rateOfInterest()+"%");
        System.out.println("ICICI:"+b2.rateOfInterest()+"%");
        System.out.println(("HDFC:"+b3.rateOfInterest()+"%"));

    }
}