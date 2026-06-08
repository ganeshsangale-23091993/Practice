package arraylist;

import java.util.ArrayList;

public class ArrayListDemo9 {

    public static void main(String[] args) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(50);
        arrayList.add(100);
        arrayList.add("Ganesh");
        System.out.println(arrayList);

        for (Object o : arrayList) {
            System.out.println(o);
        }
    }
}
