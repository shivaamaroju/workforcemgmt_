package com.example.workforcemgmt.dto;

import com.example.workforcemgmt.model.enums.Priority;
import lombok.Data;

import java.time.LocalDate;

@Data
public class CreateTaskRequest {
    private String title;
    private LocalDate startDate;
    private LocalDate dueDate;
    private Long staffId;
    private Priority priority;
}
