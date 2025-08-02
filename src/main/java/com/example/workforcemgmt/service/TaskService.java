package com.example.workforcemgmt.service;

import com.example.workforcemgmt.dto.CreateTaskRequest;
import com.example.workforcemgmt.dto.TaskDto;
import com.example.workforcemgmt.mapper.TaskMapper;
import com.example.workforcemgmt.model.Staff;
import com.example.workforcemgmt.model.Task;
import com.example.workforcemgmt.model.enums.Priority;
import com.example.workforcemgmt.model.enums.TaskStatus;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.*;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class TaskService {

    private final TaskMapper taskMapper;

    private final Map<Long, Task> taskStore = new HashMap<>();
    private final Map<Long, Staff> staffStore = new HashMap<>();
    private final AtomicLong taskIdGenerator = new AtomicLong(1);

    @PostConstruct
    public void init() {
        // Sample staff
        staffStore.put(1L, new Staff(1L, "Alice"));
        staffStore.put(2L, new Staff(2L, "Bob"));
    }

    public TaskDto createTask(CreateTaskRequest request) {
        Staff staff = staffStore.get(request.getStaffId());
        if (staff == null) {
            throw new IllegalArgumentException("Staff not found");
        }

        Task task = taskMapper.fromCreateRequest(request, staff);
        task.setId(taskIdGenerator.getAndIncrement());
        task.getActivityHistory().add("Task created and assigned to " + staff.getName());
        taskStore.put(task.getId(), task);

        return taskMapper.toDto(task);
    }

    public List<TaskDto> getTasksByDateAndStaff(Long staffId, LocalDate from, LocalDate to) {
        return taskStore.values().stream()
                .filter(task -> task.getAssignedStaff().getId().equals(staffId))
                .filter(task -> task.getStatus() != TaskStatus.CANCELLED)
                .filter(task ->
                        // Tasks that start within range
                        (!task.getStartDate().isBefore(from) && !task.getStartDate().isAfter(to)) ||
                                // OR tasks that started before range but still ACTIVE
                                (task.getStartDate().isBefore(from) && task.getStatus() == TaskStatus.ACTIVE)
                )
                .map(taskMapper::toDto)
                .collect(Collectors.toList());
    }

    public TaskDto reassignTask(Long taskId, Long newStaffId) {
        Task original = taskStore.get(taskId);
        if (original == null) throw new IllegalArgumentException("Task not found");

        Staff newStaff = staffStore.get(newStaffId);
        if (newStaff == null) throw new IllegalArgumentException("Staff not found");

        // Cancel the original task
        original.setStatus(TaskStatus.CANCELLED);
        original.getActivityHistory().add("Task reassigned to " + newStaff.getName());

        // Create new task
        Task newTask = new Task(
                taskIdGenerator.getAndIncrement(),
                original.getTitle(),
                original.getStartDate(),
                original.getDueDate(),
                TaskStatus.ACTIVE,
                original.getPriority(),
                newStaff,
                new ArrayList<>(List.of("Task reassigned from " + original.getAssignedStaff().getName())),
                new ArrayList<>()
        );

        taskStore.put(newTask.getId(), newTask);
        return taskMapper.toDto(newTask);
    }

    public TaskDto changePriority(Long taskId, Priority priority) {
        Task task = taskStore.get(taskId);
        if (task == null) throw new IllegalArgumentException("Task not found");

        task.setPriority(priority);
        task.getActivityHistory().add("Priority changed to " + priority.name());
        return taskMapper.toDto(task);
    }

    public List<TaskDto> getTasksByPriority(Priority priority) {
        return taskStore.values().stream()
                .filter(task -> task.getPriority() == priority)
                .map(taskMapper::toDto)
                .collect(Collectors.toList());
    }

    public TaskDto addComment(Long taskId, String comment) {
        Task task = taskStore.get(taskId);
        if (task == null) throw new IllegalArgumentException("Task not found");

        task.getComments().add(comment);
        task.getActivityHistory().add("Comment added: " + comment);
        return taskMapper.toDto(task);
    }

    public TaskDto getTaskById(Long taskId) {
        Task task = taskStore.get(taskId);
        if (task == null) throw new IllegalArgumentException("Task not found");
        return taskMapper.toDto(task);
    }
}
