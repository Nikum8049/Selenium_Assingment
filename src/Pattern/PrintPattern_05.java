package Pattern;

import java.util.Scanner;

public class PrintPattern_05 {
    public static void main(String[] args) {
        /* w.a.p. to print pattern
                    *
                  * * *
                * * * * *
                  * * *
                    *
         */
/*
        int row, i, j, space = 1;
        System.out.print("Enter the number of rows you want to print: ");
        Scanner sc= new Scanner(System.in);
        row = sc.nextInt();
        space = row - 1;
        for (j = 1; j<= row; j++)
        {
            for (i = 1; i<= space; i++)
            {
                System.out.print(" ");
            }
            space--;
            for (i = 1; i <= 2 * j - 1; i++)
            {
                System.out.print("*");
            }
            System.out.println("");
        }
        space = 1;
        for (j = 1; j<= row - 1; j++)
        {
            for (i = 1; i<= space; i++)
            {
                System.out.print(" ");
            }
            space++;
            for (i = 1; i<= 2 * (row - j) - 1; i++)
            {
                System.out.print("*");
            }
            System.out.println("");
        }*/
       // int lines=5;

        int lines = 10;
        int startCount = 1;
        int spaceCount = lines-1;
        for(int j=1;j<=lines;j++)
        {
            for(int k=1;k<=spaceCount;k++)
            {
                System.out.print(" ");
            }

            for(int i=1;i<=startCount;i++)
            {
                System.out.print("*");
            }
            System.out.println();
            startCount+=2;
            spaceCount--;
        }


    }
}
