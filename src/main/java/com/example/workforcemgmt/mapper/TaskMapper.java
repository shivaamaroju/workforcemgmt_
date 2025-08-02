package com.example.workforcemgmt.mapper;

import com.example.workforcemgmt.dto.CreateTaskRequest;
import com.example.workforcemgmt.dto.TaskDto;
import com.example.workforcemgmt.model.Staff;
import com.example.workforcemgmt.model.Task;
import org.mapstruct.*;

@Mapper(componentModel = "spring")
public interface TaskMapper {

    @Mapping(source = "assignedStaff.name", target = "assignedStaffName")
    TaskDto toDto(Task task);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "status", constant = "ACTIVE")
    @Mapping(target = "assignedStaff", expression = "java(staff)")
    @Mapping(target = "activityHistory", expression = "java(new java.util.ArrayList<>())")
    @Mapping(target = "comments", expression = "java(new java.util.ArrayList<>())")
    Task fromCreateRequest(CreateTaskRequest request, Staff staff);
}
