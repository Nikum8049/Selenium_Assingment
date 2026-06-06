package J009_Thread;
import static java.lang.Thread.sleep;

class Demo
{

}
class Th1 extends Demo implements Runnable
{
    @Override
    public void run()
    {
        for(int i=1;i<=10;i++)
        {
            try {
                sleep(2000);
            } catch (InterruptedException e)
            {
                throw new RuntimeException(e);
            }
            System.out.println("T1 : " + i);
        }
    }
}

class Th2 implements Runnable
{
    @Override
    public void run()
    {
            for (int i=1;i<=10;i++)
            {
                try {
                    sleep(2000);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
                System.out.println("T2 : "+ i);
            }
    }
}
public class T002_ThreadDemoRunnable {
    public static void main(String[] args) {

        T1 t1 = new T1();
        T2 t2 = new T2();

        Thread th1 = new Thread(t1);
        Thread th2 = new Thread(t2);

        th1.start();
        th2.start();
    }
}
