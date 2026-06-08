package set;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

public class LinkedHashsetDemo4 {
    public static void main(String[] args) {
        ArrayList ar = new ArrayList();
        ar.add(50);
        ar.add(75);
        ar.add(100);
        ar.add(75);// while adding in hashset duplicate 75 are not allowed and it will show once only.
        System.out.println(ar);

        HashSet hs = new HashSet(ar);
        System.out.println(hs);

        Iterator itr = hs.iterator();
        while (itr.hasNext()) {
            System.out.println(itr.next());
        }
    }
}
