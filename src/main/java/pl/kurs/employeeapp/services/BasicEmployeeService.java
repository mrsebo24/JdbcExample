package pl.kurs.employeeapp.services;

import pl.kurs.employeeapp.employee.IEmployeeDao;
import pl.kurs.employeeapp.exceptions.EmployeeModificationException;
import pl.kurs.employeeapp.exceptions.EmployeeNullException;
import pl.kurs.employeeapp.exceptions.IdAlreadyAssignException;
import pl.kurs.employeeapp.exceptions.IdNullExceptionException;
import pl.kurs.employeeapp.employee.Employee;
import pl.kurs.employeeapp.employee.Position;

import java.util.Optional;

public class BasicEmployeeService implements IEmployeeService{

    private final IEmployeeDao employeeDao;

    public BasicEmployeeService(IEmployeeDao employeeDao) {
        this.employeeDao = employeeDao;
    }

    @Override
    public void hire(Employee employee, double salary) {
        hireValidate(employee, salary);
        employee.setSalary(salary);
        employeeDao.insert(employee);
    }

    @Override
    public Employee fire(Employee employee) {
        basicValidate(employee);
        employee.setFired(true);
        return employeeDao.update(employee);
    }

    @Override
    public Employee promote(Employee employee) {
        basicValidate(employee);
        if((employee.getPosition().ordinal() + 1) >= Position.values().length){
            throw new EmployeeModificationException("Pracownik ma już najwyższe stanowisko!");
        }
        employee.setPosition(Position.values()[employee.getPosition().ordinal() + 1]);
        return employeeDao.update(employee);
    }

    @Override
    public Employee changeSalary(Employee employee, double newSalary) {
        basicValidate(employee);
        if (newSalary < 0) {
            throw new EmployeeModificationException("Pensja nie może być wartością ujemną!");
        }
        employee.setSalary(newSalary);
        return employeeDao.update(employee);
    }

    @Override
    public Optional<Employee> findById(int id) {
        return employeeDao.select(id);
    }

    private void basicValidate(Employee employee){
        if(employee == null) {
            throw new EmployeeNullException("Nie wskazano pracownika!");
        }
        if(employee.getId() == null){
            throw new IdNullExceptionException("Pracownik bez id!");
        }
        if (employee.isFired()) {
            throw new EmployeeModificationException("Pracownik już został zwolniony wcześniej!");
        }
    }

    private void hireValidate(Employee employee, double salary) {
        if(employee == null) {
            throw new EmployeeNullException("Nie wskazano pracownika!");
        }
        if (salary < 0) {
            throw new EmployeeModificationException("Pensja nie może być wartością ujemną!");
        }
        if(employee.getId() != null){
            throw new IdAlreadyAssignException("Pracownik został juz dodany do bazy danych!");
        }
    }
}
