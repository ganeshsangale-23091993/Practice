package arraylist;

import java.util.ArrayList;

public class ArrayListDemo {

    public static void main(String[] args) {

        ArrayList list = new ArrayList();
        list.add("100");
        list.add(101);
        list.add("Nimish");
        list.add(true);
        list.add(null);
        System.out.println(list);
        System.out.println(list.isEmpty());
        System.out.println(list.reversed());
        System.out.println(list.getFirst());
        System.out.println(list.getLast());
        System.out.println(list.get(2));
        System.out.println(list.getClass());
        list.addLast("Baba");
        System.out.println(list);
        list.trimToSize();
        System.out.println(list);
        list.removeAll(list);
        System.out.println(list);
    }
}
