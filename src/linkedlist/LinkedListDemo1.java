package linkedlist;

import java.util.LinkedList;

public class LinkedListDemo1 {

    public static void main(String[] args) {

        LinkedList<String> cities = new LinkedList<String>();
        cities.add("Mumbai");
        cities.add("Pune");
        cities.add("Nashik");

        cities.addFirst("Nagpur");
        cities.addLast("Solapur");
        System.out.println(cities);
        System.out.println(cities.getFirst());
        System.out.println(cities.getLast());
        cities.removeFirst();
        System.out.println(cities);
        System.out.println(cities.reversed());
        System.out.println(cities.size());
        System.out.println(cities.get(2));
    }
}
