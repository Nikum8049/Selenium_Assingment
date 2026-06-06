
package J005_Oops;
class Student{
    //data memeber
    int stuid= 1;
    String stdname= "Nikunj";
    String clgname="Scet";

    public void display()
    {
        System.out.println( stuid + " "+stdname + " " +clgname );
    }
        }

public class

O001_ClassDemoStudent_01 {
    public static void main(String[] args) {
        Student s1 = new Student();
        s1.display(); ;
    }
}