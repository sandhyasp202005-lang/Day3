package strings;

public class StringUseCase {
    static void main(String[] args) {
        String message="Order Confirmed";
        message=message+"-ID:101";
        System.out.println(message);
        //message=message+"-ID:102"
        //System.out.println(message)
    }
}
/*String is immutable
Stored in SCP(String Constant Pool)
Every modification creates a new Object->Heap memory
Good for read only data*/