package J007_ExceptionTryCatchDemo;

import java.util.Scanner;

class InvalidAgeException extends Exception
{

}

class Validation
{
    public void check(int age) throws InvalidAgeException
    {
        if(age>18)
        {
            System.out.println("You are Eligible Voting...");
        }
        else
        {
            throw new InvalidAgeException();
        }
    }
}


public class AgeExceptiondemo {
    public static void main(String[] args) {

        Scanner sc=new Scanner(System.in);
        System.out.println("Please Enter Your Age : ");
        int age= sc.nextInt();

        Validation v= new Validation();
        try {
            v.check(age);
        } catch (InvalidAgeException e) {
            throw new RuntimeException(e);
        }
    }
}
