package Opps;

import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Scanner;

public class filedemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Please Enter File Name :");
        String fileName= sc.next();
        System.out.println("Please Enter Email :");
        String email= sc.next();
        FileOutputStream fos=null;
        try {

            fos = new FileOutputStream("E:\\" +fileName  + " .txt");
            byte g[] = email.getBytes();
            fos.write(g);
            System.out.println("done.....");
        }

        catch (IOException e)
        {
            e.printStackTrace();
        }
        finally {

            try {
                fos.close();
            }
            catch (IOException e)
            {
                throw new RuntimeException(e);
            }
        }



    }
}
