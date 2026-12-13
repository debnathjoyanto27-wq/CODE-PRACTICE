package service;

import model.Employee;
import java.util.ArrayList;

public class PayrollService {
    private ArrayList<Employee> employees = new ArrayList<>();

    public boolean addEmployee(Employee emp) {
        for (Employee e : employees) {
            if (e.getId() == emp.getId()) {
                return false; // ID already exists
            }
        }
        employees.add(emp);
        return true;
    }

    public ArrayList<Employee> getAllEmployees() {
        return employees;
    }

    public boolean deleteEmployee(int id) {
        for (int i = 0; i < employees.size(); i++) {
            if (employees.get(i).getId() == id) {
                employees.remove(i);
                return true;
            }
        }
        return false;
    }

    public Employee searchEmployee(int id) {
        for (Employee e : employees) {
            if (e.getId() == id) return e;
        }
        return null;
    }
    
    // মোট বেতন হিসাব
    public double getTotalPayroll() {
        double total = 0;
        for (Employee e : employees) {
            total += e.getNetSalary();
        }
        return total;
    }
}