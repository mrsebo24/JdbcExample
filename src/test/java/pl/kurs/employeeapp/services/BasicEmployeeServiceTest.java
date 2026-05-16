package pl.kurs.employeeapp.services;

import org.assertj.core.api.SoftAssertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.MockitoAnnotations;
import org.springframework.test.util.ReflectionTestUtils;
import pl.kurs.employeeapp.employee.Employee;
import pl.kurs.employeeapp.employee.IEmployeeDao;
import pl.kurs.employeeapp.employee.Position;
import pl.kurs.employeeapp.exceptions.EmployeeModificationException;
import pl.kurs.employeeapp.exceptions.EmployeeNullException;
import pl.kurs.employeeapp.exceptions.IdAlreadyAssignException;
import pl.kurs.employeeapp.exceptions.IdNullExceptionException;
import java.util.Optional;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;

public class BasicEmployeeServiceTest {

    @InjectMocks
    private BasicEmployeeService basicEmployeeServiceTest;
    @Mock
    private IEmployeeDao iEmployeeDao;
    private SoftAssertions sa;
    private Employee employeeWithId;
    private Employee employeeWithNullId;
    private Employee promotedEmployee;

    @BeforeEach
    void setUp(){
        MockitoAnnotations.openMocks(this);
        basicEmployeeServiceTest = new BasicEmployeeService(iEmployeeDao);
        sa = new SoftAssertions();
        employeeWithId = new Employee("seba", "w", Position.INTERN, 0, false);
        ReflectionTestUtils.setField(employeeWithId, "id", 1L);
        employeeWithNullId = new Employee("seba", "w", Position.INTERN, 0, false);
        promotedEmployee = new Employee("seba", "w", Position.JUNIOR_DEV, 0, false);
        ReflectionTestUtils.setField(promotedEmployee, "id", 1L);
    }

    @Nested
    class ChangeSalary{
        @Test
        void shouldChangeSalary(){
            Employee employeeMock = new Employee("seba", "w", Position.INTERN, 100, false);
            ReflectionTestUtils.setField(employeeWithId, "id", 1L);
            Mockito.when(iEmployeeDao.update(employeeWithId)).thenReturn(employeeMock);
            Employee employeeResult = basicEmployeeServiceTest.changeSalary(employeeWithId, 100);
            assertEquals(100, employeeResult.getSalary());
        }

        @Test
        void shouldThrowExceptionsWIthNegativeSalary(){
            assertInstanceAndMessage(assertThrows(EmployeeModificationException.class, () -> basicEmployeeServiceTest.changeSalary(employeeWithId, -10)), "Pensja nie może być wartością ujemną!");
        }

        @Test
        void shouldThrowsExceptionWithNullEmployee(){
            assertInstanceAndMessage(assertThrows(IdNullExceptionException.class, () -> basicEmployeeServiceTest.changeSalary(employeeWithNullId, 0)), "Pracownik bez id!");
        }

        @Test
        void shouldThrowExceptionWithFiredEmployee(){
            employeeWithId.setFired(true);
            assertInstanceAndMessage(assertThrows(EmployeeModificationException.class, () -> basicEmployeeServiceTest.changeSalary(employeeWithId, 0)), "Pracownik już został zwolniony wcześniej!");
        }
    }

    @Nested
    class FindById{

        @Test
        void shouldReturnOptionalWIthEmployee(){
            Mockito.when(iEmployeeDao.select(1)).thenReturn(Optional.of(employeeWithId));
            Optional<Employee> byId = basicEmployeeServiceTest.findById(1);
            assertEquals(1, byId.orElseThrow().getId());
        }

        @Test
        void shouldReturnEmptyOptional(){
            Mockito.when(iEmployeeDao.select(2)).thenReturn(Optional.empty());
            Optional<Employee> byId = basicEmployeeServiceTest.findById(2);
            assertEquals(Optional.empty(), byId);
        }
    }

    @Nested
    class Promote{
        @Test
        void shouldNotAddNullEmployeeAndThrowException(){
            assertInstanceAndMessage(assertThrows(EmployeeNullException.class, () -> basicEmployeeServiceTest.hire(null, 0)), "Nie wskazano pracownika!");
        }
        @Test
        void shouldNotFireEmployeeWithNoAssignIdAndThrowException(){
            assertInstanceAndMessage(assertThrows(IdNullExceptionException.class, () -> basicEmployeeServiceTest.promote(employeeWithNullId)), "Pracownik bez id!");
        }
        @Test
        void shouldThrowExceptionWithFiredEmployee(){
            employeeWithId.setFired(true);
            assertInstanceAndMessage(assertThrows(EmployeeModificationException.class, () -> basicEmployeeServiceTest.promote(employeeWithId)), "Pracownik już został zwolniony wcześniej!");
        }
        @Test
        void shouldNotPromoteAndThrowException(){
            employeeWithId.setPosition(Position.LEAD_DEV);
            assertInstanceAndMessage(assertThrows(EmployeeModificationException.class, () -> basicEmployeeServiceTest.promote(employeeWithId)), "Pracownik ma już najwyższe stanowisko!");
        }
        @Test
        void shouldPromoteEmployee(){
            Mockito.when(iEmployeeDao.update(employeeWithId)).thenReturn(promotedEmployee);
            Employee promotedEmployee = basicEmployeeServiceTest.promote(employeeWithId);
            assertEquals(Position.JUNIOR_DEV, promotedEmployee.getPosition());
        }
    }

    @Nested
    class Fire{
        @Test
        void shouldNotAddNullEmployeeAndThrowException(){
            assertInstanceAndMessage(assertThrows(EmployeeNullException.class, () -> basicEmployeeServiceTest.hire(null, 0)), "Nie wskazano pracownika!");
        }
        @Test
        void shouldNotFireEmployeeWithNoAssignId(){
            assertInstanceAndMessage(assertThrows(IdNullExceptionException.class, () -> basicEmployeeServiceTest.fire(employeeWithNullId)), "Pracownik bez id!");
        }
        @Test
        void shouldThrowExceptionWithFiredEmployee(){
            employeeWithId.setFired(true);
            assertInstanceAndMessage(assertThrows(EmployeeModificationException.class, () -> basicEmployeeServiceTest.fire(employeeWithId)), "Pracownik już został zwolniony wcześniej!");
        }
        @Test
        void shouldFireEmployee(){
            basicEmployeeServiceTest.fire(employeeWithId);
            assertTrue(employeeWithId.isFired());
        }
    }

    @Nested
    class Hire{
        @Test
        void shouldNotAddNullEmployeeAndThrowException(){
            assertInstanceAndMessage(assertThrows(EmployeeNullException.class, () -> basicEmployeeServiceTest.hire(null, 0)), "Nie wskazano pracownika!");
        }
        @Test
        void shouldNotAddEmployeeWithNegativeSalaryAndThrowException(){
            assertInstanceAndMessage(assertThrows(EmployeeModificationException.class, () -> basicEmployeeServiceTest.hire(employeeWithId, -1)), "Pensja nie może być wartością ujemną!");
        }
        @Test
        void shouldNotAddEmployeeWithAssignIdAndThrowException(){
            ReflectionTestUtils.setField(employeeWithId, "id", 1L);
            assertInstanceAndMessage(assertThrows(IdAlreadyAssignException.class, () -> basicEmployeeServiceTest.hire(employeeWithId, 0)), "Pracownik został juz dodany do bazy danych!");
        }
        @Test
        void shouldAddAndAssignId(){
            Mockito.doAnswer(x -> {
                ReflectionTestUtils.setField(employeeWithNullId, "id", 1L);
                return null;
            }).when(iEmployeeDao).insert(any(Employee.class));

            basicEmployeeServiceTest.hire(employeeWithNullId, 10);
            assertEquals(1L, employeeWithId.getId());
        }
    }

    private void assertInstanceAndMessage(Throwable exception, String message) {
        sa.assertThat(exception).isInstanceOf(exception.getClass());
        sa.assertThat(exception).hasMessage(message);
        sa.assertAll();
    }

}
