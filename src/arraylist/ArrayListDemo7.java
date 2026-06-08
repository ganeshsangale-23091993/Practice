package arraylist;

import java.util.ArrayList;
import java.util.Iterator;

public class ArrayListDemo7 {
    public static void main(String[] args) {
        ArrayList<Employee> al = new ArrayList<Employee>();
        al.add(new Employee(20,"Ganesh","Civil",25000));
        al.add(new Employee(30,"Rahul","IT",50000));
        al.add(new Employee(35,"Akshay","Mechanical",75000));

        Iterator<Employee> itr = al.iterator();
        while (itr.hasNext()) {
            System.out.println("arraylist.Employee List>> " + itr.next());

//            for (arraylist.Employee e1 : al) {
//                System.out.println("Data is>>> " + e1);
            }
        }
    }
