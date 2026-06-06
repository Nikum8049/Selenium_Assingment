package J007_ExceptionTryCatchDemo;

class Demo
{
    public void disp() throws ClassNotFoundException
    {
        Class.forName("Practice.Armstrong");
    }
}
public class E002_ComplieTimeExceptionDemo {
    public static void main(String[] args) {

        Demo d = new Demo();
        try
        {
            d.disp();
        }
        catch (ClassNotFoundException e)
        {
            e.printStackTrace();
        }


    }
}
