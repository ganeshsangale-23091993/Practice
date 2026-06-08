package vector;

import java.util.Vector;

public class VectorDemo1 {
    public static void main(String[] args) {
        Vector v = new Vector();
        System.out.println(v.capacity());
        for (int i=0; i<=10; i++) {
            v.addElement(i);
        }
        System.out.println(v.capacity());
        v.addElement("J");
        System.out.println(v.capacity());
        System.out.println(v);
        Vector v1 = new Vector(20);
        System.out.println(v1.capacity());
        v1 = new Vector(30);
        System.out.println(v1.capacity());
        v1 = new Vector(50);
        System.out.println(v1.capacity());
    }
}
