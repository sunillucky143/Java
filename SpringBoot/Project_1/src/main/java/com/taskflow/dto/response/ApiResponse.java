package com.taskflow.dto.response;

/*
 * ╔══════════════════════════════════════════════════════════════════════════════╗
 * ║                     API RESPONSE DTO (Generic)                                ║
 * ╠══════════════════════════════════════════════════════════════════════════════╣
 * ║ CONCEPT: Generic Wrapper Response                                             ║
 * ║                                                                               ║
 * ║ A consistent response format for all API endpoints:                           ║
 * ║                                                                               ║
 * ║ SUCCESS:                                                                      ║
 * ║ {                                                                             ║
 * ║   "success": true,                                                            ║
 * ║   "message": "Task created successfully",                                     ║
 * ║   "data": { ... actual data ... }                                             ║
 * ║ }                                                                             ║
 * ║                                                                               ║
 * ║ ERROR:                                                                        ║
 * ║ {                                                                             ║
 * ║   "success": false,                                                           ║
 * ║   "message": "Task not found",                                                ║
 * ║   "data": null                                                                ║
 * ║ }                                                                             ║
 * ║                                                                               ║
 * ╠══════════════════════════════════════════════════════════════════════════════╣
 * ║ CONCEPT: Java Generics                                                        ║
 * ║                                                                               ║
 * ║ Using <T> makes this class reusable for any data type:                        ║
 * ║ ApiResponse<TaskResponse> - wraps a task                                      ║
 * ║ ApiResponse<List<TaskResponse>> - wraps a list of tasks                       ║
 * ║ ApiResponse<Void> - no data, just message                                     ║
 * ║                                                                               ║
 * ╠══════════════════════════════════════════════════════════════════════════════╣
 * ║ IMPLEMENTATION NEEDED:                                                        ║
 * ║                                                                               ║
 * ║ public class ApiResponse<T> {                                                 ║
 * ║     private boolean success;                                                  ║
 * ║     private String message;                                                   ║
 * ║     private T data;                                                           ║
 * ║                                                                               ║
 * ║     // Static factory methods for convenience:                                ║
 * ║     public static <T> ApiResponse<T> success(String message, T data)          ║
 * ║     public static <T> ApiResponse<T> success(T data)                          ║
 * ║     public static <T> ApiResponse<T> error(String message)                    ║
 * ║ }                                                                             ║
 * ║                                                                               ║
 * ║ Use Lombok: @Data, @Builder, @AllArgsConstructor, @NoArgsConstructor          ║
 * ╚══════════════════════════════════════════════════════════════════════════════╝
 */

// TODO: Implement

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder

public class ApiResponse<T> {

    private boolean success;

    private String message;

    private T data;

    // Static factory methods for convenience
    public static <T> ApiResponse<T> success(String message, T data) {
        return ApiResponse.<T>builder()
                .success(true)
                .message(message)
                .data(data)
                .build();
    }

    public static <T> ApiResponse<T> success(T data) {
        return ApiResponse.<T>builder()
                .success(true)
                .message("Success")
                .data(data)
                .build();
    }

    public static <T> ApiResponse<T> error(String message) {
        return ApiResponse.<T>builder()
                .success(false)
                .message(message)
                .data(null)
                .build();
    }
}
