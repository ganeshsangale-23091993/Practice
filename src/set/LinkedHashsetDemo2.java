package set;

import java.util.LinkedHashSet;

public class LinkedHashsetDemo2 {
    public static void main(String[] args) {
        LinkedHashSet<Integer> lhs = new LinkedHashSet<Integer>();
        lhs.add(10);
        lhs.add(20);
        lhs.add(30);
        System.out.println(lhs);

        for (int i : lhs) {
            System.out.println(i);
        }
    }
}
