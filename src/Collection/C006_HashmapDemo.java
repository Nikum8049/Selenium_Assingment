package Collection;

import javax.swing.text.html.HTMLDocument;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;

public class C006_HashmapDemo {
    public static void main(String[] args) {

       //accesding .mate treemap, duplicat mat hasmap use kari sako cho

        HashMap<Integer, String> map = new HashMap<Integer,String>();
        map.put(10,"Java");
        map.put(20,"Php");
        map.put(30,"Android");
        map.put(10,"node"); // 10 postion par data replace karse only with node to java key same

        //System.out.println(map.get(30)); // return 30 value -Android
        System.out.println(map); // return whole value, without proper desing

        Set s = map.entrySet();

        Iterator itr = s.iterator();
        //with proper desing
        while(itr.hasNext())
        {
            System.out.println(itr.next());
        }


    }
}
