package com.dms.core.common.advice;

import java.time.Instant;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.dms.core.common.exception.EntityAlreadyExistException;
import com.dms.core.common.exception.EntityNotFoundException;
import com.dms.core.common.model.api.response.ApiErrorResponse;

@RestControllerAdvice
public class GlobalExceptionHandler {

    // @ExceptionHandler({CustomException.class})
    // @ResponseStatus(HttpStatus.BAD_REQUEST)
    // public SomeDto handlerException(CustomException exception) {
    // return someDto(with message, status code etc)
    // }

    /*
     * @ExceptionHandler(MethodArgumentNotValidException.class)
     * public ResponseEntity<Map<String, String>>
     * handleValidationExceptions(MethodArgumentNotValidException ex) {
     * Map<String, String> errors = new HashMap<>();
     * ex.getBindingResult().getFieldErrors().forEach(error ->
     * errors.put(error.getField(), error.getDefaultMessage())
     * );
     * return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errors);
     * }
     */

    // @ExceptionHandler(Exception.class)
    // public ResponseEntity<String> handleGenericException(Exception ex) {

    // ex.printStackTrace();

    // return ResponseEntity
    // .status(HttpStatus.INTERNAL_SERVER_ERROR)
    // .body(ex.getClass().getName() + ": " + ex.getMessage());
    // }

    @ExceptionHandler(Exception.class)
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    public ApiErrorResponse unhandledExceptionHandler(Exception ex) {
        ApiErrorResponse response = new ApiErrorResponse(
                false,
                Instant.now(),
                HttpStatus.INTERNAL_SERVER_ERROR.value(),
                ex.getClass().getSimpleName(),
                "COMMON_ERROR",
                ex.getMessage(),
                "",
                null);
        return response;
    }

    @ExceptionHandler({ EntityAlreadyExistException.class })
    @ResponseStatus(HttpStatus.CONFLICT)
    public ApiErrorResponse entityAlreadyExistExceptionHandler(RuntimeException ex) {
        ApiErrorResponse response = new ApiErrorResponse(
                false,
                Instant.now(),
                HttpStatus.CONFLICT.value(),
                EntityAlreadyExistException.class.getSimpleName(),
                "VALIDATION_ERROR",
                ex.getMessage(),
                "",
                null);
        return response;
    }

    @ExceptionHandler({ EntityNotFoundException.class })
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public ApiErrorResponse entityNotFoundExceptionHandler(RuntimeException ex) {
        ApiErrorResponse response = new ApiErrorResponse(
                false,
                Instant.now(),
                HttpStatus.NOT_FOUND.value(),
                EntityNotFoundException.class.getSimpleName(),
                "",
                ex.getMessage(),
                "",
                null);
        return response;
    }
}
