package map;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;

public class HashMapDemo3 {
    public static void main(String[] args) {
        HashMap<Integer,String> hm = new HashMap<Integer,String>();
        hm.put(1,"Ganesh");
        hm.put(2,"Ravikishan");
        hm.put(3,"Vikram");
        hm.put(4,"Soham");
        hm.put(5,"Yogesh");

        Set<Integer> s = hm.keySet();
        Iterator<Integer> itr = s.iterator();
        while (itr.hasNext()) {
            int i = itr.next();
            System.out.println("Key: " + i);
            System.out.println("Value: " + hm.get(i));
        }
    }
}
