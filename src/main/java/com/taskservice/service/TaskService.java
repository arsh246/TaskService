package com.taskservice.service;

import com.taskservice.enums.TaskStatus;
import com.taskservice.taskModel.Task;

import java.util.List;

public interface TaskService {
    Task create(Task task, String requestRole) throws Exception;

    Task getTaskById(String id) throws Exception;

    List<Task> getAllTasks(TaskStatus taskStatus, String sortByDeadline, String sortByCreatedAt);

    Task updateTask(String id, Task updatedTask, String userId) throws Exception;

    void deleteTask(String id) throws Exception;

    Task assignedToUser(String userId, String id) throws Exception;

    List<Task> assignedUsersTask(String userId, TaskStatus taskStatus, String sortByDeadline, String sortByCreatedAt);

    Task completeTask(String taskId) throws Exception;
}