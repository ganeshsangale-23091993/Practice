package Comparator;

import java.util.Comparator;

public class SalaryComparator implements Comparator<Student> {
    @Override
    public int compare(Student st1,Student st2) {
        if (st1.salary == st2.salary)
            return 0;
        else if (st1.salary>st2.salary)
        return 1;
        else
            return -1;
    }
}
