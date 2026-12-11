package com.buildwithposh;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.*;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@RestControllerAdvice
public class ApiErrors {
  public record ErrorBody(String code, String message) {}

  @ExceptionHandler(ResponseStatusException.class)
  ResponseEntity<ErrorBody> expected(ResponseStatusException ex) {
    return ResponseEntity.status(ex.getStatusCode())
        .body(
            new ErrorBody(
                ex.getStatusCode().value() == 404 ? "NOT_FOUND" : "CONFLICT", ex.getReason()));
  }

  @ExceptionHandler({MethodArgumentNotValidException.class, HttpMessageNotReadableException.class})
  ResponseEntity<ErrorBody> invalid(Exception ex) {
    return ResponseEntity.badRequest()
        .body(new ErrorBody("INVALID_REQUEST", "Check the request fields and JSON types"));
  }

  @ExceptionHandler(DataIntegrityViolationException.class)
  ResponseEntity<ErrorBody> duplicate(DataIntegrityViolationException ex) {
    return ResponseEntity.status(409)
        .body(new ErrorBody("CONFLICT", "Application name already exists"));
  }
}
