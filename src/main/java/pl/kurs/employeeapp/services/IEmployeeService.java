package pl.kurs.employeeapp.services;

import pl.kurs.employeeapp.employee.Employee;

import java.util.Optional;

public interface IEmployeeService {

    void hire(Employee employee, double salary);
    Employee fire(Employee employee);
    Employee changeSalary(Employee employee, double newSalary);
    Employee promote(Employee employee);
    Optional<Employee> findById(int id);

}
