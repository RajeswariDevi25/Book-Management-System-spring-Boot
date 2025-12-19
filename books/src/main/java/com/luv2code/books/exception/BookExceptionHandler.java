package com.luv2code.books.exception;

/*
 * Copyright (c) 2025 Rajeswari Devi Guthula
 * All rights reserved.
 *
 * This file is part of the SimpleWebApp project.
 */

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class BookExceptionHandler {
    @ExceptionHandler
    public ResponseEntity<BookErrorResponse> handleException(BookNotFoundException exc){

        BookErrorResponse bookErrorResponse = new BookErrorResponse(
                HttpStatus.NOT_FOUND.value(),
                exc.getMessage(),
                System.currentTimeMillis()
        );
        return new ResponseEntity<>(bookErrorResponse,HttpStatus.NOT_FOUND);

    }
    @ExceptionHandler
    public ResponseEntity<BookErrorResponse> handleException(Exception exc){

        BookErrorResponse bookErrorResponse = new BookErrorResponse(
                HttpStatus.BAD_REQUEST.value(),
                "Invalid request",
                System.currentTimeMillis()
        );
        return new ResponseEntity<>(bookErrorResponse,HttpStatus.BAD_REQUEST);

    }


}
