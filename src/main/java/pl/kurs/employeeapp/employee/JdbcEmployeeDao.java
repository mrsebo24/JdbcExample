package pl.kurs.employeeapp.employee;

import pl.kurs.employeeapp.employee.Employee;
import pl.kurs.employeeapp.employee.IEmployeeDao;
import pl.kurs.employeeapp.employee.Position;
import pl.kurs.employeeapp.exceptions.IdAlreadyAssignException;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Optional;

public class JdbcEmployeeDao implements IEmployeeDao {

    private final DataSource dataSource;

    public JdbcEmployeeDao(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    @Override
    public void insert(Employee employee) {
        String sql = "INSERT INTO employee(first_name, last_name, position, salary, is_fired) values(?,?,?,?,?)";
        try(

                Connection connection = dataSource.getConnection();
                PreparedStatement preparedStatement = connection.prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS)
        ){
            preparedStatement.setString(1, employee.getFirstName());
            preparedStatement.setString(2, employee.getLastName());
            preparedStatement.setString(3, employee.getPosition().toString());
            preparedStatement.setDouble(4, employee.getSalary());
            preparedStatement.setInt(5, employee.isFired() ? 1 : 0);
            preparedStatement.executeUpdate();

            ResultSet generatedKeys = preparedStatement.getGeneratedKeys();
            if(generatedKeys.next()){
                employee.setId(generatedKeys.getLong(1));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Database insert failed", e);
        }

    }

    @Override
    public Employee update(Employee employee) {
        try (
                Connection connection = dataSource.getConnection();
                PreparedStatement preparedStatement = connection.prepareStatement(
                        "UPDATE employee SET first_name = ?, last_name = ?, position = ?, salary = ?, is_fired = ? WHERE id = ?")
                ){
            preparedStatement.setString(1, employee.getFirstName());
            preparedStatement.setString(2, employee.getLastName());
            preparedStatement.setString(3, employee.getPosition().toString());
            preparedStatement.setDouble(4, employee.getSalary());
            preparedStatement.setInt(5, employee.isFired() ? 1 : 0);
            preparedStatement.setLong(6, employee.getId());
            preparedStatement.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Database insert failed", e);
        }
        return employee;
    }

    @Override
    public Optional<Employee> select(int id) {
        try (
                Connection connection = dataSource.getConnection();
                PreparedStatement preparedStatement = connection.prepareStatement("SELECT * FROM employee WHERE id = ?")
                ){
            preparedStatement.setInt(1, id);
            try (
                    ResultSet resultSet = preparedStatement.executeQuery()
                    ){
                if(resultSet.next()){
                    Employee result = new Employee(
                            resultSet.getString(2),
                            resultSet.getString(3),
                            Position.valueOf(resultSet.getString(4)),
                            resultSet.getDouble(5),
                            resultSet.getBoolean(6)
                    );
                    result.setId(resultSet.getLong(1));
                    return Optional.of(result);
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Database insert failed", e);
        }
        return Optional.empty();
    }
}
