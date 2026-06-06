package Sdet_Practice;

import java.util.Scanner;

public class FindLargestNumber {
    public static void main(String[] args) {
        //Find The Largest Number
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter The Number to find which number is largest :");

        System.out.println("Enter Number a :");
        int a= sc.nextInt();
        System.out.println("Enter Number b :");
        int b= sc.nextInt();
        System.out.println("Enter Number c :");
        int c= sc.nextInt();
        if(a>b && a>c)
        {
            System.out.println("The Number a is Largest Number " +a);
        }
        else if (b>a && b>c)
        {
            System.out.println("The Number b is Largest Number " +b);
        }
        else if (c>a && c>b)
        {
            System.out.println("The Number c is Largest Number " +c);
        }

    }
}
