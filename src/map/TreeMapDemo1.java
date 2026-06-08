package map;

import java.util.TreeMap;

public class TreeMapDemo1 {
    public static void main(String[] args) {
        TreeMap tm = new TreeMap();
        tm.put(1,"Ganesh");
        tm.put(2,"Hemant");
        tm.put(3,"Rupali");
        tm.put(4,null);
        System.out.println(tm);
        System.out.println(tm.descendingMap());
        System.out.println(tm.reversed());
        System.out.println(tm.keySet());
        System.out.println(tm.values());
        System.out.println(tm.keySet().size());
    }
}
