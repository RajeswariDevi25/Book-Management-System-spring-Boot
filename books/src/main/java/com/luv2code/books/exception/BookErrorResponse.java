package com.luv2code.books.exception;

/*
 * Copyright (c) 2025 Rajeswari Devi Guthula
 * All rights reserved.
 *
 * This file is part of the SimpleWebApp project.
 */
public class BookErrorResponse {
    private int status;
     private String message;
     private long timeStamp;

    public BookErrorResponse(int status, String message, long timeStamp) {
        this.status = status;
        this.message = message;
        this.timeStamp = timeStamp;
    }

    public int getStatus() {
        return status;
    }

    public void setStatus(int status) {
        this.status = status;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public long getTimeStamp() {
        return timeStamp;
    }

    public void setTimeStamp(long timeStamp) {
        this.timeStamp = timeStamp;
    }
}
