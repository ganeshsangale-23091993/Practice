package vector;

import java.util.Vector;

public class VectorDemo4 {
    public static void main(String[] args) {
        Vector v = new Vector<>(10, 30);
        System.out.println(v.capacity());
        for (int i=1;i<=10;i++) {
            v.addElement(i);
            System.out.println(i);
        }
        System.out.println(v.capacity());
        v.addElement(30);
        System.out.println(v.capacity());
    }
}
