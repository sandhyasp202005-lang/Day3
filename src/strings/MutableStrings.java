package strings;

public class MutableStrings {
    static void main(String[] args) {
        String s="SNPSU";
        s+="ISE";
        System.out.println("String:"+s);
        //Mutable-Thread safe
        StringBuffer buffer=new StringBuffer("SNPSU");
        buffer.append("ISE");
        System.out.println(buffer);
        //Mutable-Not thread safe
        StringBuilder builder=new StringBuilder("SNPSU");
        builder.append("ISE");
        System.out.println(builder);
    }
}
