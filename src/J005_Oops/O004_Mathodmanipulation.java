package J005_Oops;

class method{
    //1 no argument
//    public void display()
//    {
//        System.out.println("Display Running....");
//    }

    //2 with 1 argument
//    public void  message(String name)
//    {
//        System.out.println("Name is " +  name);
//    }

    //3 without return with multiple agrument
//    public void add(int a, int b)
//    {
//        int sum=a+b;
//        System.out.println("Additon of two value is " + sum );
//        System.out.println("Addition is :" (a+b));
//    }

    //4 return type with 1 argument
//    public int square(int a)
//    {
//        int sq= a*a;
//        return sq;
//
//    }

    //5 return without argument

//    public String data()
//    {
//        return "Hello";
//    }

    //6 method with array

//    public void arrayAdd(int a[])
//    {
//        int sum=0;
//        for(int i=0;i<a.length;i++)
//        {
//            sum = sum +a[i];
//        }
//        System.out.println("sum : " + sum);
//
//    }

   // 7 reverse array with argument

//    public  int[] revArray(int a[])
//    {
//        int b[]= new int[a.length];
//        int count=0;
//        for(int i=a.length-1; i>=0;i--)
//        {
//            b[count]=a[i];
//            count++;
//
//        }
//        return b;
//    }

// 8 variable argument

    public void all(int...a)
    {
        for(int i=0;i<a.length;i++)
        {
            System.out.println(a[i]);
        }
    }

  }




//method using calc.... + - / *, scanner thi user number , choice user thi + - */ ,

public class O004_Mathodmanipulation {
    public static void main(String[] args) {

        method d1 =new method();
//        d1.display();
//        d1.message("Salman");
//        d1.message("Aamir");
//        d1.add(10,20);
//      int sq= d1.square(50);
//        System.out.println(sq);
//        System.out.println(d1.square(60));
//        String r = d1.data();
//        System.out.println(r);
//        int r =d1.square(20);
//        d1.add(20,r);
//

//        int a[] ={11,22,33,44,55};
//        int b[]= {5,15,25,35,45};
//        d1.arrayAdd(a);
//        d1.arrayAdd(b);

//        int r[]=d1.revArray(b); //change value by just insert a or b array data
//        System.out.println(Arrays.toString(r));


       d1.all(10,20,30,40,60,70);
    }
}
