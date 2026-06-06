package J005_Oops;
class Student12
{
    int id;
    String name;
    String clg;

    Student12()
    {
        System.out.println("Construc Calling......");
    }
    Student12(int a)
    {
        System.out.println(a);
    }
    Student12(int id, String name, String clg)
    {
        this.id =id;
        this.name=name;
        this.clg= clg;
    }
    public void display()
    {
        System.out.println(id + " " + name + " " + clg);
    }
}
public class O002_CunstructDemo {
    public static void main(String[] args) {
        Student12 student3 = new Student12(10,"Srikant","jk");
        student3.display();

        Student12 s2 = new Student12(45,"Sam","PL");
        s2.display();
    }
}
