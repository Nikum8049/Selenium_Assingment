package J005_Oops;
class Employee
{
    int eid;
    String ename;
    double esalary;
    String email;

    Employee(int eid, String ename, double esalary, String email)
    {
        this.eid=eid;
        this.ename=ename;
        this.esalary=esalary;
        this.email=email;
    }

    public void display()
    {
        System.out.println(eid + " "+ename + " " + esalary + " " + email );
    }
}


public class O003_Emp {

    public static void main(String[] args) {

        Employee e1= new Employee(31, "Sharukh", 15000, "shar@gmail.com");
        e1.display();

        Employee e3= new Employee(5, "ram", 41000, "ram@gmail.com");
        e3.display();

        Employee e4= new Employee(3, "shyam", 50000, "shyam@gmail.com");
        e4.display();

        Employee e5= new Employee(11, "Sita", 24000, "sita@gmail.com");
        e5.display();

        Employee e6= new Employee(10, "tejas", 11000, "tejas@gmail.com");
        e6.display();
    }
}
