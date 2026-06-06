package Sdet_Practice;

import java.util.Scanner;

public class SwitchCaseWeekNameByNumbers {
    public static void main(String[] args) {
        //Display WeekName By week number using swtichcase sunday=1
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter  Week Number to find day name :" );
        int weeknumber=sc.nextInt();
        switch(weeknumber) {
            case 1:
                System.out.println("Sunday");
                break;
            case 2:
                System.out.println("Monday");
                break;
            case 3:
                System.out.println("Tuesday");
                break;
            case 4:
                System.out.println("Wednesday");
                break;
            case 5:
                System.out.println("Thursday");
                break;
            case 6:
                System.out.println("Friday");
                break;
            case 7:
                System.out.println("Saturday");
                break;
            default:
                System.out.println("Invalid Data");

        }


    }
}
