package com.library.controller.dto;

/**
 * DTO genérico para respuestas de la API.
 * 
 * @author Sistema de Biblioteca
 * @version 1.0
 */
public class ApiResponse<T> {

    private boolean success;
    private String message;
    private T data;

    public ApiResponse() {
    }

    public ApiResponse(boolean success, String message, T data) {
        this.success = success;
        this.message = message;
        this.data = data;
    }

    /**
     * Constructor para respuestas exitosas con datos.
     * 
     * @param message Mensaje de éxito
     * @param data Datos de respuesta
     */
    public ApiResponse(String message, T data) {
        this.success = true;
        this.message = message;
        this.data = data;
    }

    /**
     * Constructor para respuestas de error.
     * 
     * @param message Mensaje de error
     */
    public ApiResponse(String message) {
        this.success = false;
        this.message = message;
        this.data = null;
    }

    /**
     * Crea una respuesta exitosa.
     * 
     * @param message Mensaje de éxito
     * @param data Datos de respuesta
     * @param <T> Tipo de datos
     * @return ApiResponse exitosa
     */
    public static <T> ApiResponse<T> success(String message, T data) {
        return new ApiResponse<>(message, data);
    }

    /**
     * Crea una respuesta de error.
     * 
     * @param message Mensaje de error
     * @param <T> Tipo de datos
     * @return ApiResponse de error
     */
    public static <T> ApiResponse<T> error(String message) {
        return new ApiResponse<>(message);
    }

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
