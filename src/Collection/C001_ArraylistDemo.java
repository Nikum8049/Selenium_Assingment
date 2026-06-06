package Collection;

import java.util.ArrayList;
import java.util.Iterator;

public class C001_ArraylistDemo {
    public static void main(String[] args) {

        //default size:10
        //new size = oldsize *3/2+1=16
        ArrayList<String> al = new ArrayList<String>();
        al.add("Java");
        al.add("php");
        al.add("android");
        al.add("ios");
        al.add("Java");

//        al.add(1,"node"); //add new data on postiton 1 and rest forward
//        al.set(1,"node"); //Replace data with php to node
//        al.remove(4);
//        System.out.println(al.get(1)); // print position 1 value
//        System.out.println(al.size()); // print length of array

//        for(String s: al)
//        {
//            System.out.println(s);
//        }

        Iterator<String> itr = al.iterator();
        while(itr.hasNext())
        {
            System.out.println(itr.next());
        }

     }
}
