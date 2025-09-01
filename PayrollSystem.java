import java.util.*;

class PayrollSystem implements Manageable {
    private List<Employee> employeeList;

    public PayrollSystem() {
        employeeList = new ArrayList<>();
    }

    @Override
    public void addEmployee(Employee employee) {
        employeeList.add(employee);
        System.out.println(employee.getName() + " added successfully!");
    }

    @Override
    public void removeEmployee(int id) {
        Employee employeeToRemove = null;
        for (Employee employee : employeeList) {
            if (employee.getId() == id) {
                employeeToRemove = employee;
                break;
            }
        }
        if (employeeToRemove != null) {
            employeeList.remove(employeeToRemove);
            System.out.println("Employee ID " + id + " removed successfully!");
        } else {
            System.out.println("Employee ID " + id + " not found.");
        }
    }

    @Override
    public void displayEmployees() {
        if (employeeList.isEmpty()) {
            System.out.println("No employees in the system.");
        } else {
            for (Employee employee : employeeList) {
                System.out.println(employee);
            }
        }
    }

    @Override
    public void calculateTotalPayroll() {
        double total = 0;
        for (Employee e : employeeList) {
            total += e.calculateSalary();
        }
        System.out.println("Total Payroll Expense = " + total);
    }
}
