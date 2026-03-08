package com.taskflow.entity;

/*
 * ╔══════════════════════════════════════════════════════════════════════════════╗
 * ║                           TASK STATUS ENUM                                    ║
 * ╠══════════════════════════════════════════════════════════════════════════════╣
 * ║ Represents the lifecycle states of a task.                                    ║
 * ║                                                                               ║
 * ║ IMPLEMENTATION NEEDED:                                                        ║
 * ║                                                                               ║
 * ║ Create enum values:                                                           ║
 * ║ - PENDING     (Task created but not started)                                  ║
 * ║ - IN_PROGRESS (Task is being worked on)                                       ║
 * ║ - COMPLETED   (Task is finished)                                              ║
 * ║ - CANCELLED   (Task was cancelled)                                            ║
 * ╚══════════════════════════════════════════════════════════════════════════════╝
 */

public enum TaskStatus {
    PENDING,
    IN_PROGRESS,
    COMPLETED,
    CANCELLED
}
