package J006_StringMethodClass;

public class I003_StringBufferAndBuilder {
    public static void main(String[] args) {

        //syncronised
        double startTime = System.currentTimeMillis();
        StringBuffer sb = new StringBuffer("Hello");
        for (int i=1; i<10;i++)
        {
            sb.append("Java");
        }
        //System.out.println(sb);
        double endTime = System.currentTimeMillis();

        //asyncronised

        double startTime1 = System.currentTimeMillis();
        StringBuffer sb1 = new StringBuffer("Helloo");
        for(int i=1;i<=10000;i++)
        {
            sb1.append("Javaaa");
        }
        double endTime1 = System.currentTimeMillis();
        System.out.println(sb1);
        System.out.println("time taken by buffer :" + (endTime-startTime));
        System.out.println("Time Taken By Builder :"+ (endTime1-startTime1));
        System.out.println(System.currentTimeMillis()); // display today time date
    }
}
