package map;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;

public class HashMapDemo6 {
    public static void main(String[] args) {
        HashMap<Integer,String> employeeDB = new HashMap<Integer,String>();
        employeeDB.put(1,"Ganesh Sangale");
        employeeDB.put(2,"Rahul Amale");
        employeeDB.put(3,"Sadanand Deshpande");
        System.out.println(employeeDB);

        Set<Integer> s = employeeDB.keySet();
        Iterator<Integer> itr = s.iterator();
        while (itr.hasNext()) {
            Integer key = itr.next();
            System.out.println("Key: " + key);
            System.out.println("Value: " + employeeDB.get(key));
        }
    }
}
