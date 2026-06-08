package set;

import java.util.Iterator;
import java.util.LinkedHashSet;

public class LinkedHashsetDemo3 {
    public static void main(String[] args) {
        LinkedHashSet lhs = new LinkedHashSet<>();
        lhs.add(10);
        lhs.add(20);
        lhs.add(30);
        lhs.add("Pune");
        lhs.add("Ganesh");
        lhs.add("Ganesh");//not allowed because duplicates are not allowed.
        System.out.println(lhs);

        Iterator itr = lhs.iterator();
        while (itr.hasNext()) {
            System.out.println(itr.next());
        }
    }
}
