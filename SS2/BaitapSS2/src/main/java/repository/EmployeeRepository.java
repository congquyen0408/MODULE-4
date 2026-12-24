package repository;

import model.Employee;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class EmployeeRepository {
    private final List<Employee> employeeList = new ArrayList<>();

    public EmployeeRepository() {
        employeeList.add(new Employee(1L, "Nguyễn Văn A", "a.nguyen@company.com", "IT"));
        employeeList.add(new Employee(2L, "Trần Thị B", "b.tran@company.com", "HR"));
    }

    public List<Employee> findAll() {
        return employeeList;
    }

    public Employee findById(Long id) {
        for (int i = 0; i < employeeList.size(); i++) {
            Employee emp = employeeList.get(i);
            if (emp.getId().equals(id)) {
                return emp;
            }
        }
        return null;
    }

    public Employee save(Employee employee) {
        employeeList.add(employee);
        return employee;
    }

    public Employee update(Long id, Employee updatedEmployee) {
        for (int i = 0; i < employeeList.size(); i++) {
            Employee emp = employeeList.get(i);
            if (emp.getId().equals(id)) {
                emp.setFullName(updatedEmployee.getFullName());
                emp.setEmail(updatedEmployee.getEmail());
                emp.setDepartment(updatedEmployee.getDepartment());
                return emp;
            }
        }
        return null;
    }

    public boolean deleteById(Long id) {
        for (int i = 0; i < employeeList.size(); i++) {
            if (employeeList.get(i).getId().equals(id)) {
                employeeList.remove(i);
                return true;
            }
        }
        return false;
    }
}