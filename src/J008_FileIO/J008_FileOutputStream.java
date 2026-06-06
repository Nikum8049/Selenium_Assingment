package J008_FileIO;


import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

public class J008_FileOutputStream {
    public static void main(String[] args) {

        try {

            FileOutputStream fos= new FileOutputStream("E:\\test.txt");

            String str = "Sun Rises in east......";


            byte b[] = str.getBytes();
            fos.write(b);
            System.out.println("done.....");

        }

        catch (FileNotFoundException e)
        {
            e.printStackTrace();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }


    }
}
