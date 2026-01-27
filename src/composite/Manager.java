package composite;

import java.util.ArrayList;
import java.util.List;

class Manager implements Employee {

    private String name;
    private String department;
    private List<Employee> subordinates = new ArrayList<>();

    public Manager(String name, String department) {
        this.name = name;
        this.department = department;
    }

    public void addEmployee(Employee employee) {
        subordinates.add(employee);
    }

    public void removeEmployee(Employee employee) {
        subordinates.remove(employee);
    }

    @Override
    public void showDetails() {
        System.out.println("Manager: " + name + "  Department: " + department);
        for (Employee emp : subordinates) {
            emp.showDetails();
        }
    }
}

