package J008_FileIO;

import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Scanner;

public class F001_FileOutputStreamdemo {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);

        System.out.println("Please Enter Your File name: ");
        String name = sc.nextLine();

        System.out.println("Please Enter Your Email id: ");
        String email= sc.nextLine();

        FileOutputStream fos=null;

        try {

            fos = new FileOutputStream("E:\\" + name + " .txt");
            //String str = "Sun Rises in east......";
                byte b[] = email.getBytes();
                fos.write(b);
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

