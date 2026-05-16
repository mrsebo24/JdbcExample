package pl.kurs.employeeapp.employee;

import org.h2.tools.RunScript;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import pl.kurs.employeeapp.config.TestDataSource;

import javax.sql.DataSource;
import java.io.InputStreamReader;
import java.sql.SQLException;
import java.util.Objects;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

class JdbcEmployeeDaoTest {

    private JdbcEmployeeDao jdbcEmployeeDaoTest;
    private Employee employeeTest;

    @BeforeEach
    void setUp(){
        employeeTest = new Employee("seba", "w", Position.INTERN, 0, false);
        DataSource dataSource = TestDataSource.getDataSource();
        jdbcEmployeeDaoTest = new JdbcEmployeeDao(dataSource);
        try {
            RunScript.execute(dataSource.getConnection(),
                    new InputStreamReader(
                            Objects.requireNonNull(getClass().getClassLoader().getResourceAsStream("init_test_db.sql"))
                    )
            );
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Nested
    class Insert{

        @Test
        void shouldAddEmployeeToDb(){
            jdbcEmployeeDaoTest.insert(employeeTest);
            assertEquals(2, employeeTest.getId());
        }
    }

    @Nested
    class Update{

        @Test
        void shouldUpdateEmployee(){
            jdbcEmployeeDaoTest.insert(employeeTest);
            employeeTest.setFirstName("changeName");
            jdbcEmployeeDaoTest.update(employeeTest);
            assertEquals("changeName", employeeTest.getFirstName());
        }
    }

    @Nested
    class Select{
        @Test
        void shouldReturnPresentOptional(){
            Optional<Employee> result = jdbcEmployeeDaoTest.select(1);
            assertEquals(1, result.orElseThrow().getId());
        }
        @Test
        void shouldReturnEmptyOptional(){
            Optional<Employee> result = jdbcEmployeeDaoTest.select(10);
            assertEquals(Optional.empty(), result);
        }
    }
}