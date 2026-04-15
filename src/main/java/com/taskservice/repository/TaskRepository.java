package com.taskservice.repository;

import com.taskservice.taskModel.Task;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository

public interface TaskRepository extends MongoRepository<Task,String> {

    List<Task> findByassignedUserId(String userId);

    void deleteById(String id);

    Task getTaskById(String id);
}
