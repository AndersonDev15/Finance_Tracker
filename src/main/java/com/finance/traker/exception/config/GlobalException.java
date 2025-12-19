package com.finance.traker.exception.config;

import com.finance.traker.exception.*;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;

import java.util.List;
import java.util.stream.Collectors;

@RestControllerAdvice
public class GlobalException {

    //metodo reutilizable para la respuesta de la expecion
    private ResponseEntity<ErrorResponse> buildBusinessError(
            RuntimeException exception,
            HttpServletRequest request,
            HttpStatus status
    ){
        ValidationErrorResponse businessError = new ValidationErrorResponse(
                "BUSINESS_ERROR",
                "Error en la lógica de negocio",
                List.of(exception.getMessage())
        );
        ErrorResponse response = new ErrorResponse(
                status.value(),
                status.getReasonPhrase(),
                exception.getMessage(),
                request.getRequestURI(),
                List.of(businessError)
        );
        return ResponseEntity.status(status).body(response);
    }

    //--Errores pernalizados--
    //duplicidad
    @ExceptionHandler(DuplicateResourceException.class)
    public ResponseEntity<ErrorResponse> handleDuplicate(
            DuplicateResourceException exception,
            HttpServletRequest request
    ){
        return buildBusinessError(exception,request,HttpStatus.BAD_REQUEST);

    }
    //Accion no permitida
    @ExceptionHandler(UnauthorizedActionException.class)
    public ResponseEntity<ErrorResponse> handleUnauthorized(
            UnauthorizedActionException exception,
            HttpServletRequest request
    ) {
        return buildBusinessError(exception,request,HttpStatus.FORBIDDEN);
    }

    //recurso no encontrado
    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleNotFound(
            ResourceNotFoundException  exception,
            HttpServletRequest  request
    ){
        return buildBusinessError(exception,request, HttpStatus.NOT_FOUND);
    }

    //presupuesto excedido
    @ExceptionHandler(BudgetExceededException.class)
    public ResponseEntity<ErrorResponse> handleBudgetExceeded(
            BudgetExceededException exception,
            HttpServletRequest request
    ){
        return buildBusinessError(exception,request,HttpStatus.BAD_REQUEST);
    }

    //Operaciones ilegales
    @ExceptionHandler(IllegalOperationException.class)
    public ResponseEntity<ErrorResponse> handleIlegal(
            IllegalOperationException exception,
            HttpServletRequest request
    ){
        return buildBusinessError(exception,request,HttpStatus.FORBIDDEN);
    }


    //saldo insuficiente
    @ExceptionHandler(InsufficientBalanceException.class)
    public ResponseEntity<ErrorResponse> handleBalance(
            InsufficientBalanceException exception,
            HttpServletRequest request
    ){
        return buildBusinessError(exception,request,HttpStatus.BAD_REQUEST);

    }

    //Tranferencia entre la misma cuenta
    @ExceptionHandler(SameAccountTransferException.class)
    public ResponseEntity<ErrorResponse> handleSameAccountTransfer(
            SameAccountTransferException exception,
            HttpServletRequest request
    ){
        return buildBusinessError(exception,request,HttpStatus.BAD_REQUEST);
    }
    //expecion para los errores de validacion
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponse> handleValidationErrors(
            MethodArgumentNotValidException ex,
            HttpServletRequest request) {

        // Extraer los mensajes de error por campo
        List<String> details = ex.getBindingResult()
                .getFieldErrors()
                .stream()
                .map(error -> error.getField() + ": " + error.getDefaultMessage())
                .collect(Collectors.toList());

        // Crea el bloque interno de validación
        ValidationErrorResponse validationError = new ValidationErrorResponse(
                "VALIDATION_ERROR",
                "Los datos de entrada son inválidos",
                details
        );

        // Crea la respuesta general de error
        ErrorResponse response = new ErrorResponse(
                HttpStatus.BAD_REQUEST.value(),
                "BAD_REQUEST",
                "Error de validación",
                request.getRequestURI(),
                List.of(validationError)
        );

        return ResponseEntity.badRequest().body(response);
    }

    //error por cualquier otra expecion

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handleGeneral(Exception exception, WebRequest request){
        ErrorResponse error = new ErrorResponse(
                HttpStatus.INTERNAL_SERVER_ERROR.value(),
                "Internal Server Error",
                exception.getMessage(),
                request.getDescription(false),
                null
        );
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(error);
    }

}
