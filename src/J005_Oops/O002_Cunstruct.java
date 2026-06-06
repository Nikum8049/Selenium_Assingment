package J005_Oops;


class Student1
{
    int id;
    String stdname;
    String clgname;

Student1()
{
    System.out.println("Default constructor Calling.. :");
}

Student1(int a) // Single Parameter
{
    System.out.println("Parameterise Constructor Calling.. : " + a);
}


//Student1(int id,String stdname, String clgname)
//{
//    this.id=id;
//    this.stdname=stdname;
//    this.clgname=clgname;
//
//}
   Student1(int a, String b, String c) //Multiple Parameter
    {
        id=a;
        stdname=b;
        clgname=c;
    }

    public void display()
    {
       // System.out.println();
        //System.out.println(id);
        //System.out.println(id + " "+ stdname + " " + clgname );
    }
}

public class O002_Cunstruct {
    public static void main(String[] args) {


        Student1 s1 = new Student1();
        s1.display();

        Student1 s2= new Student1(45);
        s2.display();

       /* Student1 s3= new Student1(15, "Amitabh", " Maliba Campus");
        s3.display();*/


    }
}
