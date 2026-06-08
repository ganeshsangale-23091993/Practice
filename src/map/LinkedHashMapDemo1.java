package map;

import java.util.LinkedHashMap;

public class LinkedHashMapDemo1 {
    public static void main(String[] args) {
        LinkedHashMap lhm = new LinkedHashMap();
        lhm.put(1,"Ganesh");
        lhm.put(2,"Shweta");
        lhm.put(3,"Aadhya");
        lhm.put(4,"Sakhubai");
        lhm.put(4,"Vrunda");
        lhm.put(null,null);
        System.out.println(lhm);
    }
}
