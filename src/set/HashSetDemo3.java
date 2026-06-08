package set;

import java.util.HashSet;

public class HashSetDemo3 {
    public static void main(String[] args) {
        HashSet<Integer> hs = new HashSet<Integer>();
        hs.add(10);
        hs.add(20);
        hs.add(30);
        System.out.println(hs);
        for (Object i : hs) {
            System.out.println(i);
        }
    }
}
