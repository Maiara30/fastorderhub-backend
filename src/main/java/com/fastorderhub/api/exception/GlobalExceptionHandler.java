package com.fastorderhub.api.exception;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.ConstraintViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.authorization.AuthorizationDeniedException;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.UUID;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ApiException.class)
    public ResponseEntity<ApiErrorResponse> handleApi(ApiException ex, HttpServletRequest request) {
        return build(ex.getStatus(), ex.getError(), ex.getMessage(), ex.getDetails(), request);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiErrorResponse> handleValidation(MethodArgumentNotValidException ex, HttpServletRequest request) {
        List<ApiFieldError> details = ex.getBindingResult().getFieldErrors().stream()
                .map(this::mapFieldError)
                .toList();

        return build(
                HttpStatus.UNPROCESSABLE_ENTITY,
                "VALIDACAO_INVALIDA",
                "Um ou mais campos são inválidos.",
                details,
                request
        );
    }

    @ExceptionHandler(ConstraintViolationException.class)
    public ResponseEntity<ApiErrorResponse> handleConstraint(ConstraintViolationException ex, HttpServletRequest request) {
        return build(
                HttpStatus.BAD_REQUEST,
                "REQUISICAO_INVALIDA",
                ex.getMessage(),
                List.of(),
                request
        );
    }

    @ExceptionHandler(AccessDeniedException.class)
    public ResponseEntity<ApiErrorResponse> handleAccessDenied(AccessDeniedException ex, HttpServletRequest request) {
        return buildForbidden(request);
    }

    @ExceptionHandler(AuthorizationDeniedException.class)
    public ResponseEntity<ApiErrorResponse> handleAuthorizationDenied(AuthorizationDeniedException ex, HttpServletRequest request) {
        return buildForbidden(request);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiErrorResponse> handleGeneric(Exception ex, HttpServletRequest request) {
        ex.printStackTrace();

        ApiErrorResponse body = new ApiErrorResponse(
                "ERRO_INTERNO",
                "Ocorreu um erro interno no servidor.",
                List.of(),
                OffsetDateTime.now(),
                request.getRequestURI(),
                UUID.randomUUID().toString()
        );

        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(body);
    }

    private ResponseEntity<ApiErrorResponse> buildForbidden(HttpServletRequest request) {
        return build(
                HttpStatus.FORBIDDEN,
                "ACESSO_NEGADO",
                "Você não possui permissão para executar esta ação.",
                List.of(),
                request
        );
    }

    private ApiFieldError mapFieldError(FieldError error) {
        return new ApiFieldError(error.getField(), error.getDefaultMessage());
    }

    private ResponseEntity<ApiErrorResponse> build(
            HttpStatus status,
            String error,
            String message,
            List<ApiFieldError> details,
            HttpServletRequest request) {

        ApiErrorResponse body = new ApiErrorResponse(
                error,
                message,
                details,
                OffsetDateTime.now(),
                request.getRequestURI(),
                UUID.randomUUID().toString()
        );

        return ResponseEntity.status(status).body(body);
    }
}