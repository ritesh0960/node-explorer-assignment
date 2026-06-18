package com.iacuity.transaction.exceptions;

import com.iacuity.transaction.dtos.ErrorResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(NodeNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleNodeNotFound(
            NodeNotFoundException ex) {

        return ResponseEntity.status(404)
                .body(new ErrorResponse(
                        "NODE_NOT_FOUND",
                        ex.getMessage()));
    }

    @ExceptionHandler(CycleDetectedException.class)
    public ResponseEntity<ErrorResponse> handleCycle(
            CycleDetectedException ex) {

        return ResponseEntity.badRequest()
                .body(new ErrorResponse(
                        "CYCLE_DETECTED",
                        ex.getMessage()));
    }

    @ExceptionHandler(InvalidDepthException.class)
    public ResponseEntity<ErrorResponse> handleDepth(
            InvalidDepthException ex) {

        return ResponseEntity.badRequest()
                .body(new ErrorResponse(
                        "INVALID_DEPTH",
                        ex.getMessage()));
    }
}
