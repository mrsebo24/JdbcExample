package pl.kurs.employeeapp.app;

import pl.kurs.employeeapp.config.DatabaseInstance;
import pl.kurs.employeeapp.employee.JdbcEmployeeDao;
import pl.kurs.employeeapp.employee.Employee;
import pl.kurs.employeeapp.employee.Position;
import pl.kurs.employeeapp.services.BasicEmployeeService;


public class Runner {
    public static void main(String[] args){

        JdbcEmployeeDao jdbcEmployeeDao = new JdbcEmployeeDao(DatabaseInstance.create());
        BasicEmployeeService basicEmployeeService = new BasicEmployeeService(jdbcEmployeeDao);

        Employee seba = new Employee("seba", "w", Position.INTERN, 1000.0, false);
//
//
//        Employee michal = new Employee("michal", "s", Position.SENIOR_DEV, 10000.0, false);
//        basicEmployeeService.hire(michal, michal.getSalary());

        //-------------------------------

//        basicEmployeeService.changeSalary(michal, 0);
//        basicEmployeeService.changeSalary(michal, 1253456346);

//        basicEmployeeService.promote(michal);
//        basicEmployeeService.promote(michal);

//        basicEmployeeService.fire(michal);

        System.out.println(basicEmployeeService.findById(1));
    }




}
