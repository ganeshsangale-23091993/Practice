package map;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

public class HashMapDemo4 {
    public static void main(String[] args) {
        Map<String,String> m = new HashMap<String,String>();
        m.put("Ganesh","Sangale");
        m.put("Rahul","Pandey");
        m.put("Sarthak","Patil");
        m.put("Shweta","Avhad");
        m.put("Rajveer","Handore");
        System.out.println(m);
        Iterator<Map.Entry<String,String>> itr = m.entrySet().iterator();
        while (itr.hasNext()) {
            Map.Entry<String,String> entry = itr.next();
            System.out.println("Key: " + entry.getKey() + " Value: " +entry.getValue());
        }
    }
}
