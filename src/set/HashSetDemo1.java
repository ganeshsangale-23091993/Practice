package set;

import java.util.HashSet;

public class HashSetDemo1 {
    public static void main(String[] args) {
        HashSet hs = new HashSet();
        hs.add("ram");
        hs.add("vishal");
        hs.add(10);
        System.out.println(hs.clone());
        hs.add(null);
        hs.add("ram");
        System.out.println(hs.size());
        System.out.println(hs.isEmpty());
        System.out.println(hs);
    }
}
