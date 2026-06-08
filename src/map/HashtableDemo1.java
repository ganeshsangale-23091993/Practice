package map;

import java.util.Hashtable;

public class HashtableDemo1 {
    public static void main(String[] args) {
        Hashtable ht = new Hashtable();
        ht.put(1,"Mayank");
        ht.put(2,"Krushna");
        ht.put(3,"Radha");
        System.out.println(ht);
        System.out.println(ht.values());

        for (Object key : ht.keySet()) {
            System.out.println(key);
        }

        for (Object value : ht.values()) {
            System.out.println(value);
        }

        for (Object obj : ht.entrySet()) {
            System.out.println(obj);
        }
    }
}
