package set;

import java.util.HashSet;
import java.util.Iterator;

public class HashSetDemo4 {
    public static void main(String[] args) {
        HashSet<String> hs = new HashSet<String>();
        hs.add("10");
        hs.add("20");
        hs.add("30");
        hs.add(null);
        System.out.println(hs);
//        Iterator<String> itr = hs.iterator();
//        while (itr.hasNext()) {
//            System.out.println(itr.next());

            for (String i:hs) {
                System.out.println(i);
            }
        }
    }
