package set;

import java.util.HashSet;

public class HashSetDemo7 {
    public static void main(String[] args) {
        HashSet hs = new HashSet();
        hs.add(3);
        hs.add("Ram");
        hs.add("Pune");
        hs.add(3);
        hs.add("Pune");
        System.out.println(hs);
    }
}
