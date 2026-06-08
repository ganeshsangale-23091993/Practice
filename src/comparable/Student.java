package comparable;

public class Student implements Comparable<Student> {
    int id;
    String name;
    int salary;

    public Student(int id, String name, int salary) {
        this.id=id;
        this.name=name;
        this.salary=salary;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getSalary() {
        return salary;
    }

    public void setSalary(int salary) {
        this.salary = salary;
    }

    @Override
    public int compareTo(Student employee) {
        if (salary == employee.salary)
            return 0;
        else if (salary> employee.salary)
            return 1;
        else return -1;
    }
    public String toString() {
        return "Employee [ID: " + id +", Name: " + name + " Salary: " + salary + "]";
    }
}
