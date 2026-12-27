package pl.wsb.itlend.inventory.web;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;
import pl.wsb.itlend.inventory.application.DuplicateSerialNumberException;
import pl.wsb.itlend.inventory.application.EquipmentLoanedException;
import pl.wsb.itlend.inventory.application.EquipmentNotFoundException;
import pl.wsb.itlend.inventory.application.LocationNotFoundException;

@RestControllerAdvice
public class ApiErrors {

    @ExceptionHandler({EquipmentNotFoundException.class, LocationNotFoundException.class})
    public ProblemDetail notFound(RuntimeException e) {
        return ProblemDetail.forStatusAndDetail(HttpStatus.NOT_FOUND, e.getMessage());
    }

    @ExceptionHandler({DuplicateSerialNumberException.class, EquipmentLoanedException.class})
    public ProblemDetail conflict(RuntimeException e) {
        return ProblemDetail.forStatusAndDetail(HttpStatus.CONFLICT, e.getMessage());
    }

    // sprzęt z historią wypożyczeń (np. id 2) blokuje klucz obcy
    @ExceptionHandler(DataIntegrityViolationException.class)
    public ProblemDetail integrity(DataIntegrityViolationException e) {
        return ProblemDetail.forStatusAndDetail(HttpStatus.CONFLICT, "Operacja narusza powiązane dane");
    }

    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public ProblemDetail badParameter(MethodArgumentTypeMismatchException e) {
        return ProblemDetail.forStatusAndDetail(HttpStatus.BAD_REQUEST, "Zły parametr: " + e.getName());
    }
}
