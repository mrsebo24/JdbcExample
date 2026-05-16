package pl.kurs.employeeapp.employee;

import java.util.Objects;
import java.util.UUID;

////imię, nazwisko, stanowisko(enum(stażysta, junior dev, mid dev, senior dev, lead dev )), pensja, zwolniony(boolean)
public class Employee {
    private Long id;

    private String firstName;
    private String lastName;
    private Position position;
    private double salary;
    private boolean isFired;
    private UUID uuid = UUID.randomUUID();


    public Employee(String firstName, String lastName, Position position, double salary, boolean isFired) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.position = position;
        this.salary = salary;
        this.isFired = isFired;
    }

    Employee(Long id, String firstName, String lastName, Position position, double salary, boolean isFired) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.position = position;
        this.salary = salary;
        this.isFired = isFired;
    }

    public Long getId() {
        return id;
    }

    protected void setId(Long id) {
        this.id = id;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public Position getPosition() {
        return position;
    }

    public void setPosition(Position position) {
        this.position = position;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public boolean isFired() {
        return isFired;
    }

    public void setFired(boolean fired) {
        isFired = fired;
    }

    public UUID getUuid() {
        return uuid;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Employee employee = (Employee) o;
        if(id != null && employee.id != null) {
            return Objects.equals(id, employee.id);
        }
        return Objects.equals(uuid, employee.uuid);
    }

    @Override
    public int hashCode() {
        if(id != null) {
            return Objects.hash(id);
        }
        return Objects.hash(uuid);
    }

    @Override
    public String toString() {
        return "Employee{" +
                "id=" + id +
                ", firstName='" + firstName + '\'' +
                ", lastName='" + lastName + '\'' +
                ", position=" + position +
                ", salary=" + salary +
                ", isFired=" + isFired +
                '}';
    }
}
