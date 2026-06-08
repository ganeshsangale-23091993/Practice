package comparable;

import java.util.ArrayList;
import java.util.Collections;

public class Test {
    public static void main(String[] args) {
        ArrayList<Student> e = new ArrayList<Student>();
        e.add(new Student(101,"Ganesh",95000));
        e.add(new Student(102,"Vishal",95000));
        e.add(new Student(103,"Mayur",75000));

        Collections.sort(e);

        for (Student emp : e) {
            System.out.println("ID: " + emp.getId() + " Name: " + emp.getName() + " Salary: " + emp.getSalary());
        }
    }
}
