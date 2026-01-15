package com.example.reservas.infraestructura.entrada.rest;

import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

import java.net.URI;

@RestControllerAdvice
class GlobalExceptionHandler extends ResponseEntityExceptionHandler {

    @ExceptionHandler(IllegalStateException.class)
    ProblemDetail handleIllegalStateException(IllegalStateException e) {
        ProblemDetail problemDetail = ProblemDetail.forStatusAndDetail(HttpStatus.CONFLICT, e.getMessage());
        problemDetail.setTitle("Conflicto de Reserva");
        problemDetail.setType(URI.create("https://example.com/errores/conflicto-reserva"));
        return problemDetail;
    }

    @ExceptionHandler(org.springframework.dao.DataAccessResourceFailureException.class)
    ProblemDetail handleDatabaseConnectionError(org.springframework.dao.DataAccessResourceFailureException e) {
        ProblemDetail problemDetail = ProblemDetail.forStatusAndDetail(HttpStatus.SERVICE_UNAVAILABLE,
                "El servicio de base de datos no está disponible. Por favor intente más tarde.");
        problemDetail.setTitle("Error de Conexión con Base de Datos");
        problemDetail.setType(URI.create("https://example.com/errores/conexion-db"));
        return problemDetail;
    }
}
