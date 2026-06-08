package Comparator;

import java.util.ArrayList;
import java.util.Collections;

public class Test {
    public static void main(String[] args) {
        ArrayList<Student> e = new ArrayList<Student>();
        e.add(new Student(1,"Ganesh",50000));
        e.add(new Student(2,"Rakesh",40000));
        e.add(new Student(3,"Akshay",90000));
        e.add(new Student(4,"Harish",75000));
        e.add(new Student(5,"Aashish",60000));

        Collections.sort(e,new NameComparator());
        Collections.sort(e,new SalaryComparator());

        for (Student emp : e) {
            System.out.println("ID: " + emp.getId() + " Name: " + emp.getName() + " Salary: " + emp.getSalary());
        }
    }
}
