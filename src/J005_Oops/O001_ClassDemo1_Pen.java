package J005_Oops;

class Pen
{
    //data member
    String color = "Red";
    String company = "Cello";
    static int price = 10;

    //Function Member
    void toWrite()
    {
        System.out.println(color + " " + company + " " + price );
    }

    public static void display()
    {
        System.out.println("Display Calling.....");
    }
}

public class O001_ClassDemo1_Pen {
    public static void main(String[] args) {

       // Pen.price=80;

        Pen p2 = new Pen();
        p2.toWrite();


        Pen p1 = new Pen();
        p1.toWrite();

        Pen p3 = new Pen();
        p3.toWrite();

        Pen.display();

    }
}
