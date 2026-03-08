package com.taskflow.exception;

/*
 * ╔══════════════════════════════════════════════════════════════════════════════╗
 * ║                    RESOURCE NOT FOUND EXCEPTION                               ║
 * ╠══════════════════════════════════════════════════════════════════════════════╣
 * ║ CONCEPT: Custom Exceptions                                                    ║
 * ║                                                                               ║
 * ║ Why custom exceptions?                                                        ║
 * ║ - More descriptive than generic exceptions                                    ║
 * ║ - Can carry additional data (resource name, ID)                               ║
 * ║ - Easy to handle specifically in GlobalExceptionHandler                       ║
 * ║ - Maps to specific HTTP status codes                                          ║
 * ║                                                                               ║
 * ║ RuntimeException vs Exception:                                                ║
 * ║ - RuntimeException: Unchecked, no need to declare in throws                   ║
 * ║ - Exception: Checked, must be declared or caught                              ║
 * ║ - Spring prefers RuntimeException for cleaner code                            ║
 * ║                                                                               ║
 * ╠══════════════════════════════════════════════════════════════════════════════╣
 * ║ CONCEPT: @ResponseStatus                                                      ║
 * ║                                                                               ║
 * ║ @ResponseStatus(HttpStatus.NOT_FOUND)                                         ║
 * ║ - When this exception is thrown, Spring returns 404 status                    ║
 * ║ - Alternative: Handle in @ControllerAdvice (more flexible)                    ║
 * ║                                                                               ║
 * ╠══════════════════════════════════════════════════════════════════════════════╣
 * ║ IMPLEMENTATION NEEDED:                                                        ║
 * ║                                                                               ║
 * ║ @ResponseStatus(HttpStatus.NOT_FOUND)                                         ║
 * ║ public class ResourceNotFoundException extends RuntimeException {             ║
 * ║                                                                               ║
 * ║     private String resourceName;  // e.g., "Task"                             ║
 * ║     private String fieldName;     // e.g., "id"                               ║
 * ║     private Object fieldValue;    // e.g., 123                                ║
 * ║                                                                               ║
 * ║     public ResourceNotFoundException(String resourceName,                     ║
 * ║                                      String fieldName,                        ║
 * ║                                      Object fieldValue) {                     ║
 * ║         super(String.format("%s not found with %s: '%s'",                     ║
 * ║                 resourceName, fieldName, fieldValue));                        ║
 * ║         this.resourceName = resourceName;                                     ║
 * ║         this.fieldName = fieldName;                                           ║
 * ║         this.fieldValue = fieldValue;                                         ║
 * ║     }                                                                         ║
 * ║ }                                                                             ║
 * ║                                                                               ║
 * ║ Usage: throw new ResourceNotFoundException("Task", "id", taskId);             ║
 * ║ Message: "Task not found with id: '123'"                                      ║
 * ╚══════════════════════════════════════════════════════════════════════════════╝
 */

// TODO: Implement
