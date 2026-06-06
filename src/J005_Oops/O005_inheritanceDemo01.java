package J005_Oops;

class A
{
    int id = 10;
    public void display()
    {
        System.out.println(" running display");
    }
}

class B extends A {
    int id = 50;

    public void show()
    {
        int id =100;
        System.out.println(" id : " + id); // current void show()  mathi  badha karta pela data fetch kare pachi
        System.out.println(" id : " + this.id); //class scope ma access karva mate
        System.out.println(" id : " + super.id); // base /parent class mathi aceess / data leva mate
        System.out.println(" Running Show  ");
    }
}




public class O005_inheritanceDemo01 {
    public static void main(String[] args) {

        B b = new B();
        b.show();
        b.display();
    }
}
