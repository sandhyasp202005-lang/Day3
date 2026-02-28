package strings;


public class BufferBuilderPerformance {
    static void main(String[] args) {
        long startTime=System.currentTimeMillis();
        StringBuffer buffer=new StringBuffer("Java");
        for(int i=1;i<100;i++){
            buffer.append("DSA");
        }
    System.out.println("Buffer Time:"+(System.currentTimeMillis()-startTime)+"ms");
    StringBuilder builder=new StringBuilder("Java");
        for(int i=1;i<100;i++){
        builder.append("DSA");
    }
        System.out.println("Builder time:"+(System.currentTimeMillis()-startTime)+"ms");
}
}