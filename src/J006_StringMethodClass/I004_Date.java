package J006_StringMethodClass;

import java.sql.SQLOutput;
import java.util.Date;
import java.util.Random;

public class I004_Date {
    public static void main(String[] args) {
        Date date = new Date();
        System.out.println(date);

        System.out.println(date.getDate());
        System.out.println(date.getDay());
        System.out.println(date.getHours());
        System.out.println(date.getMinutes());
        System.out.println(date.getSeconds());

        Random r = new Random();
        System.out.println(r.nextInt(100,999));

        System.out.println(Math.PI);
        System.out.println(Math.sqrt(25));
        System.out.println(Math.pow(3,3));
        System.out.println(Math.ceil(102.25));
        System.out.println(Math.floor(102.25));
        System.out.println(Math.round(10.70));
    }
}
