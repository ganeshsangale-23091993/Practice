package map;

import java.util.HashMap;

public class HashMapDemo1 {
    public static void main(String[] args) {
        HashMap hm = new HashMap();
        hm.put(10,"Ganesh");
        hm.put(20,"Rahul");
        hm.put(30,"Shweta");
        hm.put(null,null);
        System.out.println(hm);
        System.out.println(hm.size());
        System.out.println(hm.values());
        System.out.println(hm.keySet());
    }
}
