package com.example.demo.Service;

import com.example.demo.entity.Employee;
import com.example.demo.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EmployeeService {

    @Autowired
    private EmployeeRepository repo;
    private Employee employee ;

    public List<Employee> getAll() {
        try {
            System.out.println("Finding all employees");
            return repo.findAll();
        }
        catch (Exception e) {
            System.out.println("No employees");
            e.printStackTrace();
            return null;
        }
    }

    public Employee getEmployeeByID(Long id) {
        try {
            System.out.println("Finding employee by id+[" + id + "]");
            Optional<Employee> employee = repo.findById(id);
            return employee.get();
        }
        catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public Employee createEmployee(Employee employee) {
        try {
            System.out.println("Creating New employee");
            Employee newEmployee =new Employee();
            newEmployee.setEmail(employee.getEmail());
            newEmployee.setAge(employee.getAge());
            newEmployee.setFirstName(employee.getFirstName());
            newEmployee.setLastName(employee.getLastName());
            return repo.save(newEmployee);
        }
        catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public Employee updateEmployee(Employee employee, Long id) {
        try {
            System.out.println("updateEmployee: " + id);
            Employee oldEmployee = repo.findById(id).get();
            if (employee.getEmail() != null) {
                oldEmployee.setEmail(employee.getEmail());
            }
            if (employee.getFirstName() != null) {
                oldEmployee.setFirstName(employee.getFirstName());
            }
            if (employee.getLastName() != null) {
                oldEmployee.setLastName(employee.getLastName());
            }
            if (employee.getAge() != 0) {
                oldEmployee.setAge(employee.getAge());
            }
            repo.save(oldEmployee);
            return oldEmployee;
        }
        catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public void deleteEmployee(Long id) {
        try {
            System.out.println("Deleting employee by id [" + id + "]");
            Optional<Employee> employee = repo.findById(id);
            employee.ifPresent(repo::delete);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
