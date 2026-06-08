package arraylist;

import java.util.ArrayList;

public class ArrayListDemo6 {

    public static void main(String[] args) {

        ArrayList<Integer> al1 = new ArrayList<Integer>();
        al1.add(10);
        al1.add(20);
        al1.add(30);

        ArrayList<Integer> al2 = new ArrayList<Integer>();

        al2.add(40);
        al2.add(50);
        al2.add(60);

        ArrayList<Integer> al3 = new ArrayList<Integer>();
        al3.addAll(al1);
        al3.addAll(al2);
        System.out.println("Merged list element is>> " + al3);

        for (int i : al3) {
            System.out.println(i);
        }
    }
}
