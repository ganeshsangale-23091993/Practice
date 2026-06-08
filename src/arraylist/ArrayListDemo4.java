package arraylist;

import java.util.ArrayList;

public class ArrayListDemo4 {
    public static void main(String[] args) {
        ArrayList al = new ArrayList();
        al.add(10);
        al.add("Ganesh");
        al.add(true);
        al.add(null);
        al.add(4,75);
        System.out.println(al.size());
        System.out.println(al);
        System.out.println(al.contains(75));
        System.out.println(al.contains(80));
    }
}
