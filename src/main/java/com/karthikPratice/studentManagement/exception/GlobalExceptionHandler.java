package com.karthikPratice.studentManagement.exception;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.web.csrf.CsrfException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.karthikPratice.studentManagement.dto.Response.APIErrorResponse;
import com.karthikPratice.studentManagement.dto.Response.ErrorDetails;
import com.karthikPratice.studentManagement.dto.Response.FieldErrorDetail;

@RestControllerAdvice
// @ControllerAdvice
public class GlobalExceptionHandler {

    private static final Logger log = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    // @ExceptionHandler(CsrfException.class)
    // public String csrfExceptionHandler(CsrfException ex, RedirectAttributes
    // redirectAttributes) {
    // log.warn("CSRF validation falied", ex.getMessage());
    // redirectAttributes.addFlashAttribute("message", "Session expired, please log
    // in again.");
    // return "redirect:/login";
    // }

    // @ExceptionHandler(Exception.class)
    // @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    // public String genericExceptionHandler(Exception ex) {
    // log.error("Something went wrong", ex);
    // return "500";
    // }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<APIErrorResponse> handleValidationException(MethodArgumentNotValidException ex) {

        List<FieldErrorDetail> details = ex.getBindingResult()
                .getFieldErrors()
                .stream()
                .map(error -> new FieldErrorDetail(
                        error.getField(),
                        error.getDefaultMessage()))
                .toList();

        ErrorDetails errorDetails = new ErrorDetails(
                "VALIDATION_FAILED",
                "One or more input fields are invalid.",
                details);

        APIErrorResponse response = new APIErrorResponse(
                "error",
                HttpStatus.BAD_REQUEST.value(),
                errorDetails);

        return ResponseEntity.badRequest().body(response);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<APIErrorResponse> handleGenericException(Exception ex) {
        log.error("Something went wrong", ex);

        ErrorDetails errorDetails = new ErrorDetails(
                "INTERNAL_SERVER_ERROR",
                "Something went wrong. Please try again later.",
                List.of());

        APIErrorResponse response = new APIErrorResponse(
                "error",
                HttpStatus.INTERNAL_SERVER_ERROR.value(),
                errorDetails);

        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
    }
}
