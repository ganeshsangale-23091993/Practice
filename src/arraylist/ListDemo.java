package arraylist;

import java.util.ArrayList;
import java.util.List;

public class ListDemo {

    public static void main(String[] args) {

        List<String> l = new ArrayList<>();
        l.add("Shweta");
        l.add("Pankaj");
        l.add("Vijay");
        l.add("Babasaheb");
        System.out.println(l);
        System.out.println(l.reversed());
        System.out.println(l.isEmpty());
        System.out.println(l.size());
        System.out.println(l.get(1));
        System.out.println(l.getFirst());
        System.out.println(l.getLast());
        System.out.println(l.getClass());
    }
}
