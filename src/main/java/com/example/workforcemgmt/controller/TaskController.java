package com.example.workforcemgmt.controller;

import com.example.workforcemgmt.dto.CreateTaskRequest;
import com.example.workforcemgmt.dto.TaskDto;
import com.example.workforcemgmt.model.enums.Priority;
import com.example.workforcemgmt.service.TaskService;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/tasks")
@RequiredArgsConstructor
public class TaskController {

    private final TaskService taskService;

    @PostMapping
    public ResponseEntity<TaskDto> createTask(@RequestBody CreateTaskRequest request) {
        return ResponseEntity.ok(taskService.createTask(request));
    }

    @GetMapping("/staff/{staffId}")
    public ResponseEntity<List<TaskDto>> getTasksByStaffAndDate(
            @PathVariable Long staffId,
            @RequestParam("from") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate from,
            @RequestParam("to") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate to
    ) {
        return ResponseEntity.ok(taskService.getTasksByDateAndStaff(staffId, from, to));
    }

    @PutMapping("/{taskId}/reassign/{newStaffId}")
    public ResponseEntity<TaskDto> reassignTask(
            @PathVariable Long taskId,
            @PathVariable Long newStaffId
    ) {
        return ResponseEntity.ok(taskService.reassignTask(taskId, newStaffId));
    }

    @PatchMapping("/{taskId}/priority")
    public ResponseEntity<TaskDto> updatePriority(
            @PathVariable Long taskId,
            @RequestParam Priority priority
    ) {
        return ResponseEntity.ok(taskService.changePriority(taskId, priority));
    }

    @GetMapping("/priority/{priority}")
    public ResponseEntity<List<TaskDto>> getTasksByPriority(
            @PathVariable Priority priority
    ) {
        return ResponseEntity.ok(taskService.getTasksByPriority(priority));
    }

    @PostMapping("/{taskId}/comments")
    public ResponseEntity<TaskDto> addComment(
            @PathVariable Long taskId,
            @RequestBody String comment
    ) {
        return ResponseEntity.ok(taskService.addComment(taskId, comment));
    }

    @GetMapping("/{taskId}")
    public ResponseEntity<TaskDto> getTaskById(
            @PathVariable Long taskId
    ) {
        return ResponseEntity.ok(taskService.getTaskById(taskId));
    }
}
