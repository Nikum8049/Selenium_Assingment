package J005_Oops;

/*Final*/ class X
{
    /*Final*/ public void disp()
    {

    }
}
class Y extends X
{
    @Override
    public void disp() {
        super.disp();
    }
}


public class O0013_Final {
    public static void main(String[] args) {
        final int a= 10;
        //a =20;
        System.out.println(a);
    }
}
