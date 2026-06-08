package map;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class HashMapDemo2 {
    public static void main(String[] args) {
        HashMap<Integer,String> hm = new HashMap<Integer,String>();
        hm.put(1,"Shweta");
        hm.put(2,"Aadhya");
        hm.put(3,"Vrunda");
        hm.put(4,"Akash");
        hm.put(5,"Kiran");
        System.out.println(hm);
        Set<Integer> s = hm.keySet();
        for (int i : s) {
            System.out.println("Key: " + i);
            System.out.println("Value: " + hm.get(i));
        }
    }
}
