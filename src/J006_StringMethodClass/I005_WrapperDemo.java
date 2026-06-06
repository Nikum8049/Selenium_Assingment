package J006_StringMethodClass;

public class I005_WrapperDemo {
    public static void main(String[] args) {
        int a =10;
        //Boxing
        Integer b = new Integer(a);
        //Auto Boxing
        Integer c=a;

        Integer k = 50;
        //UnBOxing
        int l =k.intValue();
        //Auto Unboxing
        int m=k;

        int ch = 5665659;
        Integer ch1 = ch;
        int length = ch1.toString().length();
        System.out.println(length);
    }
}
