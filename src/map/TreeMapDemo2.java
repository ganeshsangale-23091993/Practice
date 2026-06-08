package map;

import java.util.Set;
import java.util.TreeMap;

public class TreeMapDemo2 {
    public static void main(String[] args) {
        TreeMap<String,String> tm = new TreeMap<String,String>();
        tm.put("1","Ganesh");
        tm.put("2","Aadhya");
        tm.put("3","Vrunda");
        Set<String> s = tm.keySet();
        for (String i : s) {
            System.out.println("Key: " + i);
            System.out.println("Value: " +tm.get(i));
        }
    }
}
