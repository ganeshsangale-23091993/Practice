package vector;

import java.util.Vector;

public class VectorDemo3 {
    public static void main(String[] args) {
        Vector v = new Vector();
        for (int i=1;i<=10;i++) {
            v.addElement(i);
        }
        System.out.println(v);
        for (Object p: v) {
            System.out.println(p);
        }
    }
}
