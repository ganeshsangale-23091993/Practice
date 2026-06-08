package set;

import java.util.LinkedHashSet;

public class LinkedHashSetDemo1 {
    public static void main(String[] args) {
        LinkedHashSet lh = new LinkedHashSet();
        lh.add("ram");
        lh.add("ganesh");
        lh.add(null);
        lh.add(true);
        lh.add(10);
        lh.add("ram");
        System.out.println(lh);

        for (Object i : lh) {
            System.out.println(i);
        }
        System.out.println(lh.clone());
        System.out.println(lh.reversed());
        System.out.println(lh.size());
        System.out.println(lh.isEmpty());
    }
}
