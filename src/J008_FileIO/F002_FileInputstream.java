package J008_FileIO;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Scanner;

public class F002_FileInputstream {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("Please Enter Your Name : ");
        String name = sc.next();

            try{

                FileInputStream fis = new FileInputStream("E:\\"+name+".txt");
                int i = fis.read();

                while (i != -1)
                {

                    char c = (char) i;
                    System.out.print(c);
                    i = fis.read();
                }
            }


        catch (IOException e)
        {
            e.printStackTrace();
        }


    }
}