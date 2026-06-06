package Sdet_Practice;

import java.util.Scanner;

public class NumberIsPositiveNegativeZero {
    public static void main(String[] args) {
        //Check Whether Given Number is positive negative or Zero

        Scanner sc= new Scanner(System.in);
        System.out.println("Enter Number To Check it's Positive or Negative or Zero :");
        int num= sc.nextInt();
        if(num>0)
        {
            System.out.println("The Given Number is Postive :" + num);
        }
        else if (num<0)
        {
            System.out.println("The Given Number is Negative :" + num);
        }
        else
        {
            System.out.println("The Given Number is Zero :" + num);
        }
    }
};
