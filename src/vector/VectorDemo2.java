package vector;

import java.util.Vector;

public class VectorDemo2 {
    public static void main(String[] args) {
        Vector<String> v = new Vector<String>();
        v.add("Ganesh");
        v.add("Rahul");
        v.add("Rohit");
        v.add("Pune");
        System.out.println(v);
        while (v.contains("Pune")) {
            v.remove("Pune");
        }
        System.out.println(v);
        System.out.println(v.size());
        System.out.println(v.capacity());
        System.out.println(v.get(2));
        System.out.println(v.reversed());
    }
}
