package pl.kurs.employeeapp.config;

import org.apache.commons.dbcp2.BasicDataSource;

import org.h2.jdbcx.JdbcDataSource;

import javax.sql.DataSource;

public class TestDataSource {

    public static DataSource getDataSource(){
        JdbcDataSource basicDataSource = new JdbcDataSource();
        basicDataSource.setUrl("jdbc:h2:mem:test;DB_CLOSE_DELAY=-1");
        basicDataSource.setUser("test");
        basicDataSource.setPassword("");
        return basicDataSource;
    }
}
