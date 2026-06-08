package linkedlist;

import java.util.Iterator;
import java.util.LinkedList;

public class LinkedListDemo2 {
    public static void main(String[] args) {

        LinkedList ll = new LinkedList();
        ll.add(50);
        ll.add("Ganesh");
        ll.add(10);
        ll.add(null);
        ll.addFirst("Pune");
        ll.add(2,"Software");
        System.out.println(ll);
    }
}
