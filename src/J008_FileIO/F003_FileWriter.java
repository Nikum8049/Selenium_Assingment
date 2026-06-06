package J008_FileIO;

import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class F003_FileWriter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter File Name : ");
        String name = sc.next();
        System.out.println("Enter Email : ");
        String email = sc.next();

        FileWriter fos=null;
        try {
            fos=new FileWriter("E:\\"+name+".text");
            fos.write(email);
            System.out.println("Done.......");

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        finally {
            try {
                fos.close();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }


    }
}
