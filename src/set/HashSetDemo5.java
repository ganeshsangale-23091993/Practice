package set;

import java.util.HashSet;
import java.util.Iterator;

public class HashSetDemo5 {
    public static void main(String[] args) {
        HashSet hs = new HashSet();
        hs.add(10);
        hs.add(20);
        hs.add(30);
        hs.add("Ganesh");
        hs.add("Pune");

//        Iterator itr = hs.iterator();
//        while (itr.hasNext()) {
//            System.out.println(itr.next());
//        }
        for (Object o : hs) {
            System.out.println(o);
        }
    }
}
