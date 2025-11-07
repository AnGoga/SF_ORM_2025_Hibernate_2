package ru.mephi.hibernate_2.exception;

public class NotFoundException extends AppException {

    public NotFoundException(String message) {
        super(message, 404);
    }
}
