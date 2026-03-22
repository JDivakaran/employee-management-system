package com.ems.employeeManagementSystem.exception;

public class ApiErrorResponse {
    private int status;
    private String message;
    private long timeStamp;

    public ApiErrorResponse() {}

    public ApiErrorResponse(int status, String message, long timeStamp) {
        this.status = status;
        this.message = message;
        this.timeStamp = timeStamp;
    }

    public int getStatus() {
        return status;
    }

    public String getMessage() {
        return message;
    }

    public long getTimeStamp() {
        return timeStamp;
    }
}
