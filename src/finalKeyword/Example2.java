package finalKeyword;

public class Example2 {
    //If we don't initialize a final variable,
    //where is it initialized?=constructor
    final int x;
    //If we don't initialize a static final variable,
    //where is it initialized?=static block
    static final int y;
    Example2(){
        x=200;
    }

    static void main(String[] args) {
//Object is Mandatory for IIb output
    }
    static{
        y=10;
        System.out.println("Start");
        System.out.println("DB-Start");
        System.out.println("Internet-Start");
        System.out.println("Load Files");
    }
    {
        System.out.println("IIB-1");
    }
}
