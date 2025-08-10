package com.example.demo.entity;

public class ServiceResponse<T> {

    private boolean success;
    private String message;
    private T data;

    // Constructors
    public ServiceResponse() {}

    public ServiceResponse(boolean success, String message, T data) {
        this.success = success;
        this.message = message;
        this.data = data;
    }

    // Static helper methods
    public static <T> ServiceResponse<T> success(T data, String message) {
        return new ServiceResponse<>(true, message, data);
    }

    public static <T> ServiceResponse<T> failure(String message) {
        return new ServiceResponse<>(false, message, null);
    }

    // Getters & Setters
    public boolean isSuccess() {
        return success;
    }

    public void setSuccess(boolean success) {
        this.success = success;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public T getData() {
        return data;
    }

    public void setData(T data) {
        this.data = data;
    }
}