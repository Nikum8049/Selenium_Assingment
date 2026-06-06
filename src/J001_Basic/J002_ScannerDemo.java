package J001_Basic;

import java.util.Scanner;

public class J002_ScannerDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("enter value of a : ");
        int a = sc.nextInt();

        System.out.println("enter value of b : ");
        int b = sc.nextInt();

        System.out.println("enter name : ");
        String name = sc.next();

        System.out.println("enter Full Name :");
        sc.nextLine();
        String s=sc.nextLine();

        System.out.println(a+ " " +b+ " "+name+" " +s );
        //System.out.println(a+b);
        //System.out.println(name);
    }
}
