package arraylist;

import java.util.ArrayList;
import java.util.Collection;

public class CollectionDemo {

    public static void main(String[] args) {

        Collection<String> c = new ArrayList<>();
        c.add("Ganesh");
        c.add("Rohit");
        c.add("Aadhya");
        c.add("Ganesh");
        System.out.println(c);
        System.out.println("Size: " + c.size());
        System.out.println(c.isEmpty());
        System.out.println(c.removeAll(c));
        System.out.println(c);
        System.out.println("Size: " + c.size());
        System.out.println(c.getClass());
    }
}
