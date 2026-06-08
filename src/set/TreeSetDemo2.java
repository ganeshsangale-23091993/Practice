package set;

import java.util.TreeSet;

public class TreeSetDemo2 {
    public static void main(String[] args) {
        TreeSet tr= new TreeSet();
        tr.add("Ganesh");
        tr.add("Pune");
//        tr.add(10); // Treeset will not allowed heterogenous object.
//        tr.add(20);
        System.out.println(tr);

        TreeSet tr1 = new TreeSet(); // we can write different data type structure by creating new objects.
        tr1.add(10);
        tr1.add(20);
        tr1.add(20);
        System.out.println(tr1);
    }
}
