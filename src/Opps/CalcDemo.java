package Opps;

import java.util.Scanner;

class Calculator {
    //For Addition
    public void add(int a, int b)
    {
        int sum = 0;
        sum = a + b;
        System.out.println(" Addition Of a + b is " +  sum);
    }

    //For Subtraction
    public void sub(int a,int b)
    {
        int sub=0;
        sub=a-b;
        System.out.println(" Subtraction of a - b is " + sub);
    }

    //For Multiplication
    public void Mul(int a,int b)
    {
        int mul=0;
        mul=a*b;
        System.out.println(" Multiplication of a * b is " + mul);
    }

    //For Division
    public void Div(float a, float b)
    {
        float div=0;
        div=a/b;
        System.out.println(" Division of a / b is  "+ div);
    }


}



public class CalcDemo {
    public static void main(String[] args) {

        System.out.println("Please Enter your choice which do you want to perform on a and b");
        System.out.println(" 1: for Addition,  2: for Subtraction, 3: for Multiplication, 4: for Division ");
        Scanner sc1= new Scanner(System.in);
        int choice= sc1.nextInt();
        if(choice==1)
        {
            System.out.println(" Choice 1 for Addition");
        } else if (choice==2)
        {
            System.out.println(" Choice 2 for Subtraction");
        }
        else if (choice==3)
        {
            System.out.println(" Choice 3 for Multiplication");
        }
        else if (choice==4)
        {
            System.out.println(" Choice 4 for Division");
        }
        else
        {
            System.out.println(" Invalid Data");
        }


        System.out.println("Please Enter two Numbers for Operation a and b");
        Scanner sc= new Scanner(System.in);
        System.out.println("Pleas enter Number a :");
        int a = sc.nextInt();
        System.out.println("Value of a is " + a);

        System.out.println("Pleas enter Number b :");
        int b = sc.nextInt();
        System.out.println("Value of a is " + b);

        Calculator c1= new Calculator();

        switch (choice)
        {

            case 1:
                c1.add(a,b);
            break;
            case 2:
                c1.sub(a,b);
            break;
            case 3:
                c1.Mul(a,b);
            break;
            case 4:
                c1.Div(a,b);
            break;
            default:
                System.out.println( " Invalid Input ");

        }



//        System.out.println("Please Enter two Numbers for Operation a and b");
//        Scanner sc= new Scanner(System.in);
//        System.out.println("Pleas enter Number a :");
//        int a = sc.nextInt();
//        System.out.println("Value of a is " + a);
//
//        System.out.println("Pleas enter Number b :");
//        int b = sc.nextInt();
//        System.out.println("Value of a is " + b);

      //  Calculator c1= new Calculator();
//        c1.add(a,b);
//        c1.sub(a,b);
//        c1.Mul(a,b);
//        c1.Div(a,b);

    }
}
