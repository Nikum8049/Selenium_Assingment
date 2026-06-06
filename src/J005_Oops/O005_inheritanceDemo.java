package J005_Oops;

class Sport
{
    int average=70;
    String color="red";

    public void toWrite()
    {
        System.out.println("Average of Sport Bike is " + average + " color is " + color);
    }
}


class Mountain extends Sport
{

    public void toDisplay()
    {
        color="Yellow";
        System.out.println("Average of Mountain Bike is " + average + " color is " + color);
    }
}

class Racing extends Sport{


    public void toDisplay()
    {
        color = "Green";
        System.out.println("Average of Racing Bike is " + average + " color is " + color);
    }
}

// sport montatin racing bike, average


public class O005_inheritanceDemo {
    public static void main(String[] args) {

        Sport s1 = new Sport();
        s1.toWrite();

        Mountain m1 =  new Mountain();
        m1.toDisplay();

        Racing r1 = new Racing();
        r1.toDisplay();

    }
}
