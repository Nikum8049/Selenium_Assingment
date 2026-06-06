package J006_StringMethodClass;

class Sample
{
    public void display()
    {

    }
//    @Override
//    public String toString();
//    {
//        return "tops";
//    }
}

class Demo extends Sample
{

}

public class I006_ObjectDemo {
    public static void main(String[] args) {

        Sample s = new Sample();
        System.out.println(s);

        Demo d = new Demo();
        System.out.println(d);
    }

}
