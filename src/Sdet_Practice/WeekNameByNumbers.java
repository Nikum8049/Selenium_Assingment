package Sdet_Practice;

import java.util.Scanner;

public class WeekNameByNumbers {
    public static void main(String[] args) {
        //Display Dayname By Weeknumbers sunday=1
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter  Week Number to find day name :" );
        int weeknumber=sc.nextInt();

        if(weeknumber==1)
        {
            System.out.println("Sunday");
        }
        else if (weeknumber==2)
        {
            System.out.println("Monday");
        }
        else if (weeknumber==3)
        {
            System.out.println("Tuesday");
        }
        else if (weeknumber==4)
        {
            System.out.println("Wednesday");
        }
        else if (weeknumber==5)
        {
            System.out.println("Thursday");
        }
        else if (weeknumber==6)
        {
            System.out.println("Friday");
        }
        else if (weeknumber==7)
        {
            System.out.println("Saturday");
        }
        else
        {
            System.out.println("Invalid Data");
        }
    }
}
