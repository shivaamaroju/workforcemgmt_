package com.example.workforcemgmt.model;

import com.example.workforcemgmt.model.enums.Priority;
import com.example.workforcemgmt.model.enums.TaskStatus;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Task {
    private Long id;
    private String title;
    private LocalDate startDate;
    private LocalDate dueDate;
    private TaskStatus status;
    private Priority priority;
    private Staff assignedStaff;

    private List<String> activityHistory = new ArrayList<>();
    private List<String> comments = new ArrayList<>();
}
