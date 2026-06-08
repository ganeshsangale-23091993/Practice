package set;

import java.util.TreeSet;

public class TreeSetDemo1 {
    public static void main(String[] args) {
        TreeSet ts = new TreeSet();
        ts.add("Ganesh");
        ts.add("Vikram");
        ts.add("Prakash");
        ts.add("rakesh");
        ts.add("Pratap");
        System.out.println(ts);

        for (Object i:ts) {
            System.out.println(i);
        }
    }
}
