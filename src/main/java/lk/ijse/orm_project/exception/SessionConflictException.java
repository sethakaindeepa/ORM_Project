package lk.ijse.orm_project.exception;

public class SessionConflictException extends Exception {

    public SessionConflictException(String message) {
        super(message);
    }
}