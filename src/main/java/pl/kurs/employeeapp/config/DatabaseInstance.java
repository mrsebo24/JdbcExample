package pl.kurs.employeeapp.config;

import org.apache.commons.dbcp2.BasicDataSource;

import javax.sql.DataSource;

public interface DatabaseInstance {


    static DataSource create(){
        BasicDataSource dataSource = new BasicDataSource();
        dataSource.setUrl("jdbc:mysql://localhost:3306/employee_app?useSSL=false&serverTimezone=CET");
        dataSource.setUsername("root");
        dataSource.setPassword("root");
        dataSource.setMinIdle(5);
        dataSource.setMaxIdle(100);
        return dataSource;
    }
}
