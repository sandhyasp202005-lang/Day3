package oops;

public class thisKW {
    //this keyword refers to current clas variables

    String i;  //instance variable
    void change(String i){
        this.i=i;   //remove ambiguity
    }
    void display(){
        System.out.println("The value of i is:"+i);
    }

    static void main(String[] args) {
     thisKW d=new thisKW();
     d.change("ISE");
     d.display();

    }
}
