package map;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Set;

public class LinkedHashMapDemo2 {
    public static void main(String[] args) {
        LinkedHashMap<Integer,String> lhm = new LinkedHashMap<Integer,String>();
        lhm.put(1,"Shweta");
        lhm.put(2,"Sakhubai");
        lhm.put(3,"Vrunda");
        lhm.put(4,"Aadhya");
        lhm.put(5,"Ganesh");
        System.out.println(lhm);
        Set<Integer> s = lhm.keySet();
        Iterator<Integer> itr = s.iterator();
        while (itr.hasNext()) {
            int i = itr.next();
            System.out.println("Key: " + i);
            System.out.println("Value: " + lhm.get(i));
        }
    }
}
