package Iterator;

import java.util.Enumeration;
import java.util.Hashtable;

public class Enumeration_ex {
    public static void main(String[] args) {
        Hashtable<Integer,String>sdata=new Hashtable<>();
        sdata.put(1,"Prasad");
        sdata.put(2,"bhagi");
        sdata.put(3,"raj");
        sdata.put(4,"rohit");

        System.out.println(sdata);

        Enumeration<Integer>em=sdata.keys();
        System.out.println("Enumeration");

        while (em.hasMoreElements()){
            int data= em.nextElement();
            System.out.println("roll no :"+data + " Name :"+sdata.get(data));
        }
    }
}
