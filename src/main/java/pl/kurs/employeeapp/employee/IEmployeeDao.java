package pl.kurs.employeeapp.employee;

import java.util.Optional;

public interface IEmployeeDao {

    void insert(Employee employee);
    Employee update(Employee employee);
    Optional<Employee> select(int id);



}
