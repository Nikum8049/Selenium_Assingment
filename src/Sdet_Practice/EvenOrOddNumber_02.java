package Sdet_Practice;

import java.util.Scanner;

public class EvenOrOddNumber_02 {
    public static void main(String[] args) {
        //Check Whether the number is even or odd

        Scanner sc=new Scanner(System.in);
        System.out.println("Please Enter the number to check whether it's Even or Odd :");
        int a=sc.nextInt();
        //int a=15;
        if(a%2==0)
        {
            System.out.println("The Givem number is even :" +a);
        }
        else
        {
            System.out.println("The Given number is Not Even :" +a);
        }
    }
}
