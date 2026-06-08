package set;

import java.util.HashSet;

public class HashSetDemo2 {
    public static void main(String[] args) {
        HashSet hs = new HashSet();
        hs.add(10);
        hs.add(20);
        hs.add(30);
        System.out.println(hs);
        for (Object i : hs) {
            System.out.println(i);
        }
        System.out.println(hs.add(10));
    }
}
