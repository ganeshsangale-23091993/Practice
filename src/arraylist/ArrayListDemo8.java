package arraylist;

import java.util.ArrayList;

public class ArrayListDemo8 {
    public ArrayList getEmployeeData() {
        ArrayList arr = new ArrayList();
        arr.add(10);
        arr.add(20);
        arr.add(30);
        arr.add("Ganesh");
        return arr;
    }

    public static void main(String[] args) {
        ArrayListDemo8 a = new ArrayListDemo8();
        ArrayList list = a.getEmployeeData();
        System.out.println(list);

        for (Object i : list) {
            System.out.println(i);
        }
    }
}
