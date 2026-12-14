class Person {
    String name;

    Person(String name) {
        this.name = name;
    }

    void display() {
        System.out.println("Name: " + name);
    }
}

class Employee extends Person {
    int employeeId;

    Employee(String name, int employeeId) {
        super(name);
        this.employeeId = employeeId;
    }

    void display(int employeeId) {
        System.out.println("Employee ID: " + employeeId);
    }
}

class Manager extends Employee {
    String department;

    Manager(String name, int employeeId, String department) {
        super(name, employeeId);
        this.department = department;
    }

    @Override
    void display() {
        super.display();
        super.display(employeeId);
        System.out.println("Department: " + department);
    }
}

public class Problem3 {
    public static void main(String[] args) {
        Manager m1 = new Manager("Rahul", 101, "IT");
        m1.display();
    }
}