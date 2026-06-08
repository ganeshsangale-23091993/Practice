package map;

import java.util.HashMap;

public class HashMapDemo8 {
    public static void main(String[] args) {
        HashMap<Employee,String> hm = new HashMap<Employee,String>();
        Employee e = new Employee();
        hm.put(e, e.getSalary());
        hm.put(e, e.getName());
        System.out.println(hm.get(e));
        System.out.println(e.getName());
        System.out.println(e.getSalary());
        System.out.println(e.getId());
    }
}
