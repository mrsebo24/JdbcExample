package pl.kurs.employeeapp.exceptions;

public class IdAlreadyAssignException extends RuntimeException{
    public IdAlreadyAssignException(String message) {
        super(message);
    }
}
