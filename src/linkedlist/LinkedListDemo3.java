package linkedlist;

import java.util.LinkedList;

public class LinkedListDemo3 {
    public static void main(String[] args) {
        LinkedList<Integer> ll = new LinkedList<Integer>();
        ll.add(10);
        ll.add(20);
        ll.add(30);
        ll.add(40);
        ll.add(50);
        ll.add(60);
        ll.addFirst(05);
        ll.addLast(70);
        System.out.println(ll);
        int a = ll.get(3);
        System.out.println(a);

        for (Integer i : ll) {
            System.out.println(i);
        }
    }
}
