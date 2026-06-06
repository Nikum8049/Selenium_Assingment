package J005_Oops;

class P
{
    public void print()
    {
        System.out.println(" Printing.... class p");
    }
}

class Q extends P
{
    @Override
    public void print() {
        System.out.println(" Printing.... class q");;
    }
}
public class O010_Overriding {
    public static void main(String[] args){

        Q q = new Q();
        q.print();
    } 

}
