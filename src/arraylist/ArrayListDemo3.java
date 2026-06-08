package arraylist;

import java.util.ArrayList;

public class ArrayListDemo3 {
    public static void main(String[] args) {
        ArrayList<String> str = new ArrayList<String>();
        str.add("Ganesh");
        str.add("Aadhya");
        str.add("Shweta");
//        System.out.println(str);

        for (String i : str) {
            System.out.println("Sangale "+i);
        }
    }
}
