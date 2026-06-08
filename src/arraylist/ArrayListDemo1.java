package arraylist;

import java.util.ArrayList;
import java.util.Iterator;

public class ArrayListDemo1 {

    public static void main(String[] args) {
        ArrayList<Integer> al = new ArrayList<Integer>();
        al.add(10);
        al.add(20);
        al.add(30);
        al.add(40);

        ArrayList<Integer> al1 = new ArrayList<Integer>();
        al1.add(50);
        al1.add(60);
        al1.add(70);

        al.addAll(al1);
        System.out.println("Copied Arraylist is>>> " + al);

        Iterator<Integer> it = al.iterator();
        while (it.hasNext()) {
            System.out.println(it.next());
        }
    }
}
