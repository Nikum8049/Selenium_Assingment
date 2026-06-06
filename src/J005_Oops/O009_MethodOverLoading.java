package J005_Oops;
class Sample {
    public void add1(int a, int b) {
        int r = a + b;
        System.out.println("Addition of a + b is  :" + r);
    }

    // change data variable so its work
    public void add1(int a, int b, int c) {
        int r = a + b + c;
        System.out.println("Additon of a+b+c is  : " + r);
    }

//change data type so it's work, same data type with same value dont work

    public void add1(int a, double b) {
        double r = a + b;
        System.out.println(" additon is " + r);
    }
}

public class O009_MethodOverLoading
{
    public static void main(String[] args)
    {
       Sample s = new Sample();
       s.add1(40,500);
       s.add1(40,50,60);
      s.add1(50,60);

    }
}
