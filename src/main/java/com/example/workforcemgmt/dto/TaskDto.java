package com.example.workforcemgmt.dto;

import com.example.workforcemgmt.model.enums.Priority;
import com.example.workforcemgmt.model.enums.TaskStatus;
import lombok.Data;

import java.time.LocalDate;
import java.util.List;

@Data
public class TaskDto {
    private Long id;
    private String title;
    private LocalDate startDate;
    private LocalDate dueDate;
    private TaskStatus status;
    private Priority priority;
    private String assignedStaffName;
    private List<String> activityHistory;
    private List<String> comments;
}
