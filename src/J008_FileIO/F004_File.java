package J008_FileIO;

import java.io.File;
import java.io.IOException;

public class F004_File
{
    public static void main(String[] args)
    {
        File file =new File("E:\\abc.text");

            //file.mkdir();

        System.out.println(file.isFile());
       // System.out.println(file.isDirectory());

        if(file.exists())
        {
            System.out.println("File is Already Exist... ");
            file.delete();
        }
        else
        {
            System.out.println("File is not exists...");
            try {
                file.createNewFile();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
    }
}
