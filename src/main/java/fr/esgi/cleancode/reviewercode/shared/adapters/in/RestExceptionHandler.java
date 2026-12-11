package fr.esgi.cleancode.reviewercode.shared.adapters.in;

import fr.esgi.cleancode.reviewercode.shared.domain.DomainConflictException;
import fr.esgi.cleancode.reviewercode.shared.domain.DomainNotFoundException;
import fr.esgi.cleancode.reviewercode.shared.domain.DomainValidationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class RestExceptionHandler {

    @ExceptionHandler(DomainValidationException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ErrorResponse onInvalidData(DomainValidationException exception) {
        return new ErrorResponse(exception.getMessage());
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ErrorResponse onUnreadableBody() {
        return new ErrorResponse("Malformed request body");
    }

    @ExceptionHandler(DomainNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public ErrorResponse onNotFound(DomainNotFoundException exception) {
        return new ErrorResponse(exception.getMessage());
    }

    @ExceptionHandler(DomainConflictException.class)
    @ResponseStatus(HttpStatus.CONFLICT)
    public ErrorResponse onConflict(DomainConflictException exception) {
        return new ErrorResponse(exception.getMessage());
    }
}
