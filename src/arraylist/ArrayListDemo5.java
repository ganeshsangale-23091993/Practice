package arraylist;

import java.util.ArrayList;
import java.util.Collections;

public class ArrayListDemo5 {
    public static void main(String[] args) {

        ArrayList<String> al = new ArrayList<String>();
        al.add("Shubham");
        al.add("Rohit");
        al.add("Prajwal");
        al.add("Vikram");
        al.add("Sarthak");
        al.add("Saurabh");
        al.add("Yogesh");
        al.add("Aakash");
        al.add("Akshay");
        al.add("Zheeshan");

        System.out.println(al);

        Collections.sort(al);

        System.out.println(al);

        System.out.println(al.reversed());

        for (String i : al) {
            System.out.println(i);
        }
    }
}
