package map;

import java.util.HashMap;

public class HashMapDemo9 {
    public static void main(String[] args) {
        HashMap hm = new HashMap();
        hm.put("Ganesh",1);
        hm.put("Vaibhav",2);
        hm.put("Nitin",3);
        hm.put("Gaurav",4);
        hm.put("Kaveri",5);
        System.out.println(hm);
        System.out.println(hm == hm);
        System.out.println(hm.equals(hm));
    }
}